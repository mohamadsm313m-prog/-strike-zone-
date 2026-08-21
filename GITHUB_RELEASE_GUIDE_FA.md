# انتشار و آپدیت Strike Zone Android

Repository:

`https://github.com/mohamadsm313m-prog/-strike-zone-`

Updater API:

`https://api.github.com/repos/mohamadsm313m-prog/-strike-zone-/releases/latest`

## فایل‌های سورس Repository

در ریشه Repository آپلود کنید:

- `AndroidManifest.xml`
- `src/`
- `res/`
- `build-apk.sh`
- `build-windows.bat`
- `README_FA.txt`
- `.gitignore`
- `GITHUB_RELEASE_GUIDE_FA.md`

هرگز آپلود نکنید:

- `signing.keystore`
- هر فایل `*.keystore` یا `*.jks`
- `build/`
- `release/`
- رمز Signing Key

## Release نسخه 16.0

- Tag: `v16.0.0`
- Title: `Strike Zone Mobile v16.0.0`
- Release label: `Latest`
- Asset الزامی: `StrikeZone.apk`
- Asset پیشنهادی: `SHA256SUMS.txt`

Updater ابتدا دقیقاً دنبال `StrikeZone.apk` می‌گردد و در نبود آن اولین Asset با پسوند APK را انتخاب می‌کند.

## هر نسخه آینده

1. Version Code را افزایش دهید.
2. Version Name را افزایش دهید؛ مثلاً `16.0.1` یا `16.1`.
3. APK را با همان `signing.keystore` نسخه 16 امضا کنید.
4. نام Asset را `StrikeZone.apk` بگذارید.
5. GitHub Release جدید را به‌عنوان Latest منتشر کنید.
6. Pre-release را برای نسخه پایدار انتخاب نکنید.

## رفتار آپدیت

- برنامه هنگام ورود فوراً `/releases/latest` را بررسی می‌کند.
- JobScheduler تقریباً هر 15 دقیقه، در زمان مناسب سیستم و با وجود شبکه بررسی می‌کند.
- اگر نسخه جدید باشد Notification نمایش داده می‌شود.
- با بازکردن برنامه، Dialog شامل اطلاعات نسخه، حجم و تغییرات باز می‌شود.
- کاربر می‌تواند `دانلود` یا `بعداً` را انتخاب کند.
- نصب نهایی APK همیشه نیازمند تأیید Android است.
