# کپی کد (Copy Code) — 100% Offline Android OTP App

اپلیکیشن اندروید «کپی کد» با Kotlin و Jetpack Compose (کاملاً راست‌به‌چپ RTL) و **بدون هیچ مجوز اینترنت (`INTERNET`)** ساخته شده است.

## مشخصات فنی
- **زبان:** Kotlin (بدون فایل‌های اضافی Java)
- **شناسه برنامه (`applicationId` / `namespace`):** `com.copycode.otp`
- **نسخه SDK:** `minSdk = 24` | `compileSdk = 35` | `targetSdk = 35`
- **معماری:** MVVM تمیز (`domain/otp`, `data/local`, `data/repository`, `data/settings`, `system`, `ui/screens`, `ui/components`, `ui/theme`)
- **دیتابیس محلی:** Room + KSP (نگهداری حداکثر ۲۰ کد اخیر با پاک‌سازی خودکار)
- **تنظیمات و عیب‌یابی:** Jetpack DataStore Preferences
- **امنیت:** بدون دسترسی `INTERNET` در `AndroidManifest.xml`؛ استفاده از `EXTRA_IS_SENSITIVE = true` در اندروید ۱۳+.

## افزودن فونت Estedad (اختیاری)
برنامه برای جلوگیری از خطای بیلد، در نبود فایل‌های فونت به‌صورت امن به `FontFamily.Default` برمی‌گردد. برای فعال‌سازی فونت **استعداد**:
- فایل `estedad_regular.ttf` (و در صورت نیاز سایر وزن‌ها) را داخل `app/src/main/res/font/` قرار دهید.

## نکات مهم اندروید ۱۰+ و شیائومی (MIUI / HyperOS)
- در اندروید ۱۰ به بعد، خواندن کلیپ‌بورد در پس‌زمینه توسط سیستم‌عامل مسدود است؛ بنابراین زمان‌بندی پاک‌سازی خودکار (`AlarmManager`) نمی‌تواند قبل از پاک‌سازی، محتوای فعلی کلیپ‌بورد را بررسی کند.
- برای دریافت بدون توقف در گوشی‌های شیائومی/پوکو: Autostart را روشن کنید، Battery Saver را روی `No restrictions` بگذارید و در `Other permissions` مقدار `Service SMS` را روی `Always allow` قرار دهید.
- اگر APK را دستی (Sideload) در اندروید ۱۳ نصب کرده‌اید، ابتدا در صفحه `App Info` گزینه `Allow restricted settings` را فعال کنید تا بتوانید `Notification Listener` را روشن کنید.

## اجرا در Android Studio
پروژه را در Android Studio (Ladybug یا جدیدتر) باز کنید، اجازه دهید Gradle Sync انجام شود و سپس دستورات زیر را اجرا کنید:
```bash
./gradlew testDebugUnitTest assembleDebug
```
