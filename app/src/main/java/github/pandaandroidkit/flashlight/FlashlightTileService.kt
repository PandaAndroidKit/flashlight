package github.pandaandroidkit.flashlight

import android.content.ComponentName
import android.content.Context
import android.graphics.drawable.Icon
import android.os.Build
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import android.util.Log

class FlashlightTileService : TileService() {

    override fun onStartListening() {
        super.onStartListening()
        FlashlightManager.registerCallback(this)
        updateTileState(FlashlightManager.isTorchOn)
    }

    override fun onClick() {
        super.onClick()
        if (isLocked) {
            unlockAndRun {
                val newState = FlashlightManager.toggleTorch(this)
                updateTileState(newState)
            }
        } else {
            val newState = FlashlightManager.toggleTorch(this)
            updateTileState(newState)
        }
    }

    private fun updateTileState(isOn: Boolean) {
        val tile = qsTile ?: return
        tile.state = if (isOn) Tile.STATE_ACTIVE else Tile.STATE_INACTIVE
        tile.label = getString(R.string.tile_label)

        val iconRes = if (isOn) R.drawable.ic_flashlight_on else R.drawable.ic_flashlight_off
        tile.icon = Icon.createWithResource(this, iconRes)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            tile.subtitle = null
        }
        tile.updateTile()
    }

    companion object {
        private const val TAG = "FlashlightTileService"

        fun requestUpdate(context: Context) {
            try {
                requestListeningState(
                    context,
                    ComponentName(context, FlashlightTileService::class.java)
                )
            } catch (e: Exception) {
                Log.e(TAG, "Failed to request tile update", e)
            }
        }
    }
}
