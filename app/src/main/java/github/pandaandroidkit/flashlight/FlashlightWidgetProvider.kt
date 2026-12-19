package github.pandaandroidkit.flashlight

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews

class FlashlightWidgetProvider : AppWidgetProvider() {

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        super.onUpdate(context, appWidgetManager, appWidgetIds)
        FlashlightManager.registerCallback(context)
        updateWidgets(context, appWidgetManager, appWidgetIds, FlashlightManager.isTorchOn)
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        if (intent.action == ACTION_TOGGLE_FLASHLIGHT) {
            val newState = FlashlightManager.toggleTorch(context)
            updateAllWidgets(context, newState)
        }
    }

    companion object {
        const val ACTION_TOGGLE_FLASHLIGHT = "github.pandaandroidkit.flashlight.ACTION_TOGGLE_FLASHLIGHT"

        fun updateAllWidgets(context: Context, isOn: Boolean) {
            val appWidgetManager = AppWidgetManager.getInstance(context) ?: return
            val componentName = ComponentName(context, FlashlightWidgetProvider::class.java)
            val appWidgetIds = appWidgetManager.getAppWidgetIds(componentName)
            if (appWidgetIds != null && appWidgetIds.isNotEmpty()) {
                updateWidgets(context, appWidgetManager, appWidgetIds, isOn)
            }
        }

        private fun updateWidgets(
            context: Context,
            appWidgetManager: AppWidgetManager,
            appWidgetIds: IntArray,
            isOn: Boolean
        ) {
            val views = RemoteViews(context.packageName, R.layout.widget_flashlight)

            // Localized texts
            views.setTextViewText(R.id.widget_title, context.getString(R.string.widget_label))
            val statusText = if (isOn) {
                context.getString(R.string.flashlight_state_on)
            } else {
                context.getString(R.string.flashlight_state_off)
            }
            views.setTextViewText(R.id.widget_status, statusText)

            // Drawables for state
            val iconRes = if (isOn) R.drawable.ic_flashlight_on else R.drawable.ic_flashlight_off
            val bgRes = if (isOn) R.drawable.widget_bg_on else R.drawable.widget_bg_off

            views.setImageViewResource(R.id.widget_icon, iconRes)
            views.setInt(R.id.widget_container, "setBackgroundResource", bgRes)

            // Click pending intent
            val intent = Intent(context, FlashlightWidgetProvider::class.java).apply {
                action = ACTION_TOGGLE_FLASHLIGHT
            }
            val pendingIntent = PendingIntent.getBroadcast(
                context,
                0,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            views.setOnClickPendingIntent(R.id.widget_container, pendingIntent)

            for (appWidgetId in appWidgetIds) {
                appWidgetManager.updateAppWidget(appWidgetId, views)
            }
        }
    }
}
