package github.pandaandroidkit.flashlight

import android.app.Activity
import android.os.Bundle
import android.widget.Toast

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Toggle torch immediately when launched from launcher icon
        val newState = FlashlightManager.toggleTorch(this)

        val message = if (newState) {
            getString(R.string.flashlight_state_on)
        } else {
            getString(R.string.flashlight_state_off)
        }
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()

        // Finish immediately (no UI displayed)
        finish()
    }
}
