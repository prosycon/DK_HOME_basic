10 RELAY CONTROL - APK BUILD INSTRUCTIONS
==========================================
This is a complete Android Studio project. Your app (10 switches + password Service screen, default password 1234) is inside app/src/main/assets/index.html

OPTION A - Build APK in Android Studio (FREE, 2 minutes, no coding):
1. Install Android Studio from developer.android.com/studio (on PC/Mac)
2. Open this folder in Android Studio > wait for Gradle Sync to finish
3. Menu: Build > Build App Bundle(s) / APK(s) > Build APK(s)
4. Click 'locate' > copy app-debug.apk to your phone > tap it > Install
   (Allow 'Install unknown apps' if asked)

OPTION B - No PC? Use an online APK builder:
- Go to apponline / AppsGeyser / Median.co, upload the file 10-Relay-Control-App.html as a Web App, download APK.

WHY NO DIRECT .APK HERE: A real APK must be compiled with Android SDK + signed. This project is ready to compile - it is the exact source for the APK.

IMPORTANT: usesCleartextTraffic=true is already set, so the APK can talk to http://192.168.1.101..110 ESP-01 modules on your WiFi - Chrome PWA cannot always do this.
Default Service password: 1234
