# Keep Room entities and DAOs
-keep class * extends androidx.room.RoomDatabase { *; }
-keep @androidx.room.Entity class * { *; }
-dontwarn androidx.room.paging.**

# Keep BroadcastReceiver, Service, and Activity components
-keep public class com.copycode.otp.system.SmsOtpReceiver { *; }
-keep public class com.copycode.otp.system.OtpNotificationListenerService { *; }
-keep public class com.copycode.otp.system.ClipboardCopyActivity { *; }
-keep public class com.copycode.otp.system.OtpActionReceiver { *; }
