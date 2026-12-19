package github.pandaandroidkit.flashlight

import android.app.Activity
import android.os.Bundle

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Toggle torch immediately when launched from launcher icon
        FlashlightManager.toggleTorch(this)

        // Finish immediately (no UI displayed)
        finish()
    }
}
