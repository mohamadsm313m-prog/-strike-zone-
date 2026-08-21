Strike Zone Mobile v16.0 — Native Android

ارتقای گرافیکی
- مدل دوبعدی اسلحه از HUD حذف شده است.
- دو دست، ساعد و دستکش سه‌بعدی داخل OpenGL ES رندر می‌شوند.
- هر پنج اسلحه مدل سه‌بعدی متفاوت دارد.
- Pistol، SMG، Rifle، Shotgun و Sniper دارای بدنه، خشاب، قنداق و لوله متفاوت هستند.
- Shotgun دو لوله سه‌بعدی دارد.
- Sniper لوله بلند و Scope حلقه‌ای توخالی دارد.
- SMG و Rifle نیز Sight حلقه‌ای توخالی دارند.
- هنگام AIM اسلحه به مرکز دید منتقل می‌شود.
- هنگام شلیک Muzzle Flash سه‌بعدی و Recoil نمایش داده می‌شود.

مپ
- پایگاه صحرایی 24×24
- دیوار، جعبه، بشکه، برج، مخزن، گنبد و سایه‌بان
- کف چندرنگ و معماری صحرایی
- Health و Ammo Pickup سه‌بعدی

بات‌ها
- هر Wave پنج بات دارد.
- اسلحه بات‌ها از میان پنج اسلحه تصادفی انتخاب می‌شود.
- مخروط دید و جهت مستقل بدن اضافه شده است.
- بات در Patrol همیشه رو به بازیکن نیست.
- صدای شلیک یا اصابت، بات‌های نزدیک را Alert می‌کند.
- A* Pathfinding، Cover، Strafe، Retreat و Flank حفظ شده‌اند.
- Damage و سرعت شلیک بات به نوع اسلحه وابسته است.

گیم‌پلی
- پنج اسلحه، Headshot 4×، Shotgun Falloff و One-Shot نزدیک
- Walk، Crouch، Jump و پرش روی جعبه/بشکه
- Minimap موقت و فلش جهت‌دار
- Scope Sniper و Aim
- کنترل چندلمسی و Drag روی FIRE برای شلیک و نگاه هم‌زمان

آپدیت GitHub
Repository:
https://github.com/mohamadsm313m-prog/-strike-zone-

- بررسی فوری هنگام ورود
- JobScheduler دوره‌ای در پس‌زمینه با حداقل دوره 15 دقیقه
- Job فقط هنگام وجود شبکه اجرا می‌شود و بعد از Restart دستگاه باقی می‌ماند.
- در صورت پیدا‌شدن نسخه جدید، Notification نمایش داده می‌شود.
- با بازکردن برنامه، پنجره نسخه جدید شامل Version، Size و Release Notes دیده می‌شود.
- دکمه‌ها: دانلود و بعداً
- دانلود با Android DownloadManager و نصب با تأیید کاربر

محدودیت Android:
بررسی کاملاً دائمی و مخفی هر چند ثانیه مجاز نیست. JobScheduler زمان دقیق اجرا را برای باتری بهینه می‌کند و حداقل بازه دوره‌ای 15 دقیقه است.

مشخصات:
- Package: com.strikezone.fps
- Version: 16.0 / Code 16
- Minimum Android: 6.0 / API 23
- Target: Android 15 / API 35
- فایل: release/StrikeZone-Mobile-v16.0.apk
