package github.pandaandroidkit.flashlight

import android.content.Context
import android.hardware.camera2.CameraAccessException
import android.hardware.camera2.CameraCharacteristics
import android.hardware.camera2.CameraManager
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.widget.Toast

object FlashlightManager {

    private const val TAG = "FlashlightManager"

    var isTorchOn: Boolean = false
        private set

    var isTorchAvailable: Boolean = true
        private set

    private var cameraId: String? = null
    private var isCallbackRegistered = false
    private var legacyCamera: android.hardware.Camera? = null

    private fun getCameraId(cameraManager: CameraManager): String? {
        if (cameraId != null) return cameraId
        try {
            for (id in cameraManager.cameraIdList) {
                val characteristics = cameraManager.getCameraCharacteristics(id)
                val hasFlash = characteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE) == true
                val facing = characteristics.get(CameraCharacteristics.LENS_FACING)
                if (hasFlash && facing == CameraCharacteristics.LENS_FACING_BACK) {
                    cameraId = id
                    return id
                }
            }
            // Fallback: any camera with flash
            for (id in cameraManager.cameraIdList) {
                val characteristics = cameraManager.getCameraCharacteristics(id)
                if (characteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE) == true) {
                    cameraId = id
                    return id
                }
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error obtaining camera ID", e)
        }
        return null
    }

    private fun showInUseToast(context: Context) {
        Handler(Looper.getMainLooper()).post {
            Toast.makeText(context, R.string.flashlight_in_use, Toast.LENGTH_SHORT).show()
        }
    }

    fun registerCallback(context: Context) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.M) return
        if (isCallbackRegistered) return
        val appContext = context.applicationContext
        val cameraManager = appContext.getSystemService(Context.CAMERA_SERVICE) as? CameraManager ?: return
        val id = getCameraId(cameraManager) ?: return

        try {
            cameraManager.registerTorchCallback(object : CameraManager.TorchCallback() {
                override fun onTorchModeUnavailable(camId: String) {
                    if (camId == id) {
                        isTorchAvailable = false
                        isTorchOn = false
                        notifyStateChanged(appContext, false)
                    }
                }

                override fun onTorchModeChanged(camId: String, enabled: Boolean) {
                    if (camId == id) {
                        isTorchAvailable = true
                        isTorchOn = enabled
                        notifyStateChanged(appContext, enabled)
                    }
                }
            }, Handler(Looper.getMainLooper()))
            isCallbackRegistered = true
        } catch (e: Exception) {
            Log.e(TAG, "Error registering torch callback", e)
        }
    }

    private fun toggleTorchLegacy(context: Context, enabled: Boolean): Boolean {
        try {
            if (enabled) {
                if (legacyCamera == null) {
                    legacyCamera = android.hardware.Camera.open()
                }
                val params = legacyCamera?.parameters
                val supportedFlashModes = params?.supportedFlashModes
                if (supportedFlashModes != null && supportedFlashModes.contains(android.hardware.Camera.Parameters.FLASH_MODE_TORCH)) {
                    params.flashMode = android.hardware.Camera.Parameters.FLASH_MODE_TORCH
                    legacyCamera?.parameters = params
                    legacyCamera?.startPreview()
                    isTorchOn = true
                } else {
                    showInUseToast(context)
                    isTorchOn = false
                }
            } else {
                if (legacyCamera != null) {
                    val params = legacyCamera?.parameters
                    params?.flashMode = android.hardware.Camera.Parameters.FLASH_MODE_OFF
                    legacyCamera?.parameters = params
                    legacyCamera?.stopPreview()
                    legacyCamera?.release()
                    legacyCamera = null
                }
                isTorchOn = false
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error in legacy camera flashlight", e)
            showInUseToast(context)
            isTorchOn = false
        }
        return isTorchOn
    }

    fun toggleTorch(context: Context): Boolean {
        val appContext = context.applicationContext
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            val cameraManager = appContext.getSystemService(Context.CAMERA_SERVICE) as? CameraManager ?: return isTorchOn
            val id = getCameraId(cameraManager) ?: return isTorchOn

            registerCallback(appContext)

            if (!isTorchAvailable) {
                showInUseToast(appContext)
                return isTorchOn
            }

            val targetState = !isTorchOn
            try {
                cameraManager.setTorchMode(id, targetState)
                isTorchOn = targetState
                notifyStateChanged(appContext, targetState)
            } catch (e: CameraAccessException) {
                Log.e(TAG, "Error setting torch mode: camera in use or unavailable", e)
                showInUseToast(appContext)
            } catch (e: Exception) {
                Log.e(TAG, "Error setting torch mode", e)
                showInUseToast(appContext)
            }
        } else {
            val targetState = !isTorchOn
            toggleTorchLegacy(appContext, targetState)
            notifyStateChanged(appContext, isTorchOn)
        }
        return isTorchOn
    }

    fun setTorchMode(context: Context, enabled: Boolean) {
        val appContext = context.applicationContext
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            val cameraManager = appContext.getSystemService(Context.CAMERA_SERVICE) as? CameraManager ?: return
            val id = getCameraId(cameraManager) ?: return

            registerCallback(appContext)

            if (!isTorchAvailable && enabled) {
                showInUseToast(appContext)
                return
            }

            try {
                cameraManager.setTorchMode(id, enabled)
                isTorchOn = enabled
                notifyStateChanged(appContext, enabled)
            } catch (e: CameraAccessException) {
                Log.e(TAG, "Error setting torch mode to $enabled", e)
                showInUseToast(appContext)
            } catch (e: Exception) {
                Log.e(TAG, "Error setting torch mode to $enabled", e)
                showInUseToast(appContext)
            }
        } else {
            toggleTorchLegacy(appContext, enabled)
            notifyStateChanged(appContext, isTorchOn)
        }
    }

    fun notifyStateChanged(context: Context, enabled: Boolean) {
        FlashlightTileService.requestUpdate(context)
        FlashlightWidgetProvider.updateAllWidgets(context, enabled)
    }
}
