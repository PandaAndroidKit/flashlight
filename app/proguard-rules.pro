# ProGuard / R8 rules for Panda Flashlight
-keep class github.pandaandroidkit.flashlight.** { *; }
-keep class * extends android.app.Service { *; }
-keep class * extends android.content.BroadcastReceiver { *; }
-keep class * extends android.app.Activity { *; }
