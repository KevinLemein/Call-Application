# Enhanced Call Application
**MIS6120 - Mobile Computing Lab 4a**  
**Course:** Master's in Information Systems, USIU-Africa

## 📱 Project Overview

This is an enhanced Android phone call application that demonstrates professional Android development practices including runtime permissions, comprehensive error handling, input validation, and phone state monitoring. Built for Android 7.0 (API 24) and above using Java.

---

## 🚀 Quick Start Guide

### Prerequisites
- Android Studio (Arctic Fox or later)
- Android device or emulator running Android 7.0 (API 24) or higher
- USB cable (for USB installation) OR WiFi connection (for WiFi installation)

## 🏗️ Project Structure

```
CallApplication/
├── app/
│   ├── build.gradle                          # Enhanced with CardView
│   └── src/
│       └── main/
│           ├── AndroidManifest.xml           # Permissions configured
│           ├── java/com/example/callapplication/
│           │   └── MainActivity.java         # Enhanced with error handling
│           └── res/
│               ├── layout/
│               │   └── activity_main.xml     # Improved UI with input field
│               ├── values/
│               │   ├── colors.xml
│               │   ├── strings.xml
│               │   ├── styles.xml
│               │   ├── themes.xml
│               │   └── dimens.xml            # Layout dimensions
│               ├── menu/
│               │   └── menu_main.xml
│               └── xml/
│                   ├── backup_rules.xml
│                   └── data_extraction_rules.xml
├── DOCUMENTATION.md                          # Comprehensive technical docs
├── QUICK_GUIDE.md                           # Quick implementation guide
└── README.md                                # This file
```

## 🔧 Technical Specifications

### Prerequisites
- Android Studio (Arctic Fox or later)
- Android device or emulator running Android 7.0 (API 24) or higher
- USB cable (for USB installation) OR WiFi connection (for WiFi installation)

---

## 📥 Step 1: Clone/Download the Project

### Option A: Clone from GitHub
```bash
# Clone the repository
git clone https://github.com/KevinLemein/Call-Application

# Navigate to project directory
cd Call-Application

Rename the folder to `CallApplication`
```

### Option B: Download as ZIP
1. Click the green "Code" button on GitHub
2. Select "Download ZIP"
3. Extract the ZIP file to your desired location
4. Rename the folder to `CallApplication`

---

## 🔧 Step 2: Open Project in Android Studio

1. **Launch Android Studio**

2. **Open the Project**
    - Click `File` → `Open`
    - Navigate to the `CallApplication` folder
    - Click `OK`

3. **Wait for Gradle Sync**
    - Android Studio will automatically sync Gradle
    - This may take 2-5 minutes on first launch
    - You'll see "Gradle sync finished" in the status bar

4. **If Sync Fails:**
    - Click `File` → `Sync Project with Gradle Files`
    - Or click the elephant icon 🐘 in the toolbar

---

## ✏️ Step 3: Customize with Your Name

### Method 1: Change in Layout XML (Easiest)

1. **Open the layout file:**
   ```
   app/src/main/res/layout/activity_main.xml
   ```

2. **Find this line** (around line 24):
   ```xml
   <TextView
       android:id="@+id/textView2"
       android:text="MIS6120 Kevin Lemein"
       ...
   ```

3. **Replace with your name:**
   ```xml
   <TextView
       android:id="@+id/textView2"
       android:text="MIS6120 YOUR NAME HERE"
       ...
   ```

4. **Save the file** (Ctrl+S or Cmd+S)

### Method 2: Change in strings.xml (Recommended)

1. **Create/Edit strings.xml:**
   ```
   app/src/main/res/values/strings.xml
   ```

2. **Add this line:**
   ```xml
   <resources>
       <string name="app_name">Call Application</string>
       <string name="student_name">MIS6120 YOUR NAME HERE</string>
       <!-- other strings -->
   </resources>
   ```

3. **Update activity_main.xml:**
   ```xml
   <TextView
       android:id="@+id/textView2"
       android:text="@string/student_name"
       ...
   ```

4. **Save both files**

### Verify Your Change
- Look at the preview panel in Android Studio
- Your name should appear in the app preview

---

## 🏗️ Step 4: Build the Application

### Build Debug APK

1. **Clean the project first:**
   ```
   Build → Clean Project
   ```

2. **Rebuild the project:**
   ```
   Build → Rebuild Project
   ```
    - Wait for build to complete
    - Check the "Build" tab at the bottom for any errors

3. **Generate APK:**
   ```
   Build → Build Bundle(s) / APK(s) → Build APK(s)
   ```
    - Wait for "APK(s) generated successfully" notification
    - Click "locate" to find the APK file
    - Default location: `app/build/outputs/apk/debug/app-debug.apk`

---

## 📱 Step 5: Install on Android Device

### Method A: USB Installation (Easiest)

#### Enable USB Debugging on Your Phone

**For most Android devices:**

1. **Open Settings**

2. **Go to About Phone**
    - Scroll to bottom
    - Find "Build Number"

3. **Enable Developer Mode**
    - Tap "Build Number" 7 times
    - You'll see "You are now a developer!"

4. **Enable USB Debugging**
    - Go back to Settings
    - Find "Developer Options" or "System → Developer Options"
    - Toggle on "USB Debugging"

5. **Connect Your Phone**
    - Connect phone to computer via USB cable
    - Unlock your phone
    - A prompt will appear: "Allow USB Debugging?"
    - Check "Always allow from this computer"
    - Tap "OK"

#### Install from Android Studio

1. **Select Your Device**
    - In Android Studio toolbar, click the device dropdown
    - Your device should appear (e.g., "Samsung Galaxy S21")
    - Select your device

2. **Run the App**
    - Click the green Run button ▶ (or press Shift+F10)
    - Android Studio will:
        - Build the APK
        - Install it on your device
        - Launch the app automatically

3. **App is Installed!**
    - The app icon will appear in your app drawer
    - Named "Call Application"

#### Install APK Manually via USB

```bash
# Make sure phone is connected
adb devices

# Install the APK
adb install app/build/outputs/apk/debug/app-debug.apk

# If app already exists, use -r to reinstall
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

### Method B: WiFi Installation (No Cable Needed!)

#### Requirements
- Android device and computer on same WiFi network
- USB cable (only for initial setup)

#### Setup WiFi Debugging (One-Time)

1. **Connect phone via USB first**
    - Enable USB debugging (see Method A above)
    - Connect phone with USB cable

2. **Get your phone's IP address**
    - On phone: Settings → About Phone → Status → IP Address
    - Example: 192.168.1.100
    - Write this down

3. **Enable WiFi Debugging**
   ```bash
   # Start ADB over TCP/IP on port 5555
   adb tcpip 5555
   ```

4. **Disconnect USB cable**
    - You can now remove the USB cable

5. **Connect via WiFi**
   ```bash
   # Replace with your phone's IP address
   adb connect 192.168.1.100:5555
   ```

   You should see: `connected to 192.168.1.100:5555`

6. **Verify connection**
   ```bash
   adb devices
   ```

   You should see: `192.168.1.100:5555 device`

#### Install App via WiFi

**Option 1: From Android Studio**
1. In device dropdown, select your device (shows IP address)
2. Click Run ▶
3. App installs wirelessly!

**Option 2: Using Command Line**
```bash
# Build APK
cd CallApplication
./gradlew assembleDebug

# Install via WiFi
adb install app/build/outputs/apk/debug/app-debug.apk
```

#### Disconnect WiFi Debugging
```bash
# When done, disconnect
adb disconnect 192.168.1.100:5555

# Or disconnect all
adb disconnect
```

### Method C: Direct APK Installation (No Computer After Build)

1. **Build APK** (on computer with Android Studio)
   ```
   Build → Build Bundle(s) / APK(s) → Build APK(s)
   ```

2. **Transfer APK to Phone**
    - **Via Email:** Email the APK to yourself, open on phone
    - **Via Cloud:** Upload to Google Drive/Dropbox, download on phone
    - **Via USB:** Copy APK file to phone's Download folder
    - **Via Bluetooth:** Send from computer to phone

3. **Install on Phone**
    - Open the APK file on your phone
    - You may see "Install blocked"
    - Go to Settings → Security → Unknown Sources
    - Enable "Allow from this source"
    - Go back and tap Install
    - Tap Open

---

## ✅ Step 6: Test the Application

### First Launch Test

1. **Open the app**
    - Find "Call Application" in app drawer
    - Tap to open

2. **You should see:**
    - App title: "Call Application"
    - Your name: "MIS6120 YOUR NAME"
    - Phone number input field
    - "Make Call" button

3. **Test Permission Request**
    - Click "Make Call" button
    - Permission dialog should appear
    - Tap "Grant Permission"
    - System permission dialog appears
    - Tap "Allow"

4. **Test Call Functionality**
    - Enter a valid number: 0793020804
    - Click "Make Call"
    - Phone dialer should open with the number

5. **Test Invalid Number**
    - Enter: 123
    - Click "Make Call"
    - Should show: "Please enter a valid phone number"

### View Logs (Optional)

```bash
# View app logs
adb logcat -s MainActivity:D

# View all logs
adb logcat | grep CallApplication
```

---

## 🐛 Troubleshooting

### Build Issues

**Issue: "Gradle sync failed"**
```bash
# Solution 1: Clean and rebuild
./gradlew clean
./gradlew build

# Solution 2: Invalidate caches
File → Invalidate Caches / Restart → Invalidate and Restart
```

**Issue: "CardView not found"**
- Open `app/build.gradle`
- Verify this line exists:
  ```gradle
  implementation 'androidx.cardview:cardview:1.0.0'
  ```
- Click "Sync Now"

### Installation Issues

**Issue: Device not showing in Android Studio**
```bash
# Check if device is connected
adb devices

# If no devices shown:
# 1. Unplug and replug USB cable
# 2. On phone: Revoke USB debugging authorizations
# 3. Reconnect and approve again
```

**Issue: "Installation failed"**
```bash
# Uninstall old version first
adb uninstall com.example.callapplication

# Then install again
adb install app/build/outputs/apk/debug/app-debug.apk
```

**Issue: WiFi connection drops**
```bash
# Reconnect
adb connect 192.168.1.100:5555

# If fails, restart from USB:
adb usb
adb tcpip 5555
adb connect 192.168.1.100:5555
```

### Runtime Issues

**Issue: App crashes on launch**
- Check Logcat for errors:
  ```bash
  adb logcat -s MainActivity:E
  ```
- Verify your Android version is 7.0 or higher

**Issue: Permission never requested**
- Check phone settings: Settings → Apps → Call Application → Permissions
- Clear app data and try again

**Issue: Can't make calls**
- Ensure phone has SIM card or calling capability
- Check permission is granted
- Try on real device (not emulator without phone capability)

---

## 📦 Project Structure
```gradle
dependencies {
    implementation 'androidx.appcompat:appcompat:1.7.1'
    implementation 'com.google.android.material:material:1.13.0'
    implementation 'androidx.cardview:cardview:1.0.0'
    implementation 'androidx.activity:activity:1.11.0'
    implementation 'androidx.constraintlayout:constraintlayout:2.2.1'
}
```

### Permissions Required
```xml
<uses-permission android:name="android.permission.CALL_PHONE" />
<uses-permission android:name="android.permission.READ_PHONE_STATE" />
<uses-feature android:name="android.hardware.telephony" android:required="false" />
```

## 🚀 Building the Project

### Option 1: Using Android Studio (Recommended)

1. **Clone or Download the Project**
   ```bash
   git clone <your-repo-url>
   cd CallApplication
   ```

2. **Open in Android Studio**
    - Launch Android Studio
    - Select "Open an Existing Project"
    - Navigate to the CallApplication folder
    - Click "OK"

3. **Sync Gradle**
    - Android Studio will automatically sync
    - Or manually: File → Sync Project with Gradle Files
    - Wait for sync to complete

4. **Connect Device or Start Emulator**
    - **Physical Device:**
        - Enable Developer Options
        - Enable USB Debugging
        - Connect via USB
    - **Emulator:**
        - Tools → AVD Manager
        - Create/Start a device with API 24+

5. **Build and Run**
    - Click the green "Run" button (▶)
    - Or press Shift+F10
    - Select your device
    - Wait for installation

### Option 2: Command Line Build

1. **Navigate to Project Directory**
   ```bash
   cd CallApplication
   ```

2. **Build Debug APK**
   ```bash
   ./gradlew assembleDebug
   ```
    - Output: `app/build/outputs/apk/debug/app-debug.apk`

3. **Install on Device**
   ```bash
   adb install app/build/outputs/apk/debug/app-debug.apk
   ```

4. **Run App**
   ```bash
   adb shell am start -n com.example.callapplication/.MainActivity
   ```

### Option 3: Building Release APK

1. **Generate Keystore** (first time only)
   ```bash
   keytool -genkey -v -keystore my-release-key.jks -keyalg RSA -keysize 2048 -validity 10000 -alias my-key-alias
   ```

2. **Configure Signing in build.gradle**
   ```gradle
   android {
       signingConfigs {
           release {
               storeFile file("my-release-key.jks")
               storePassword "your-password"
               keyAlias "my-key-alias"
               keyPassword "your-password"
           }
       }
       buildTypes {
           release {
               signingConfig signingConfigs.release
           }
       }
   }
   ```

3. **Build Release APK**
   ```bash
   ./gradlew assembleRelease
   ```

## 🧪 Testing the Application

### Test Case 1: First Launch & Permission Request
1. Fresh install on device
2. Launch app
3. Enter phone number or use default
4. Click "Make Call" button
5. **Expected:** Permission rationale dialog appears
6. Click "Grant Permission"
7. **Expected:** System permission dialog shows
8. Grant permission
9. **Expected:** Call initiates successfully

### Test Case 2: Invalid Phone Number
1. Enter "123456" in input field
2. Click "Make Call"
3. **Expected:** Toast shows "Please enter a valid phone number"

### Test Case 3: Valid Phone Numbers
Test these formats (should all work):
- `+254793020804` ✓
- `254793020804` ✓
- `0793020804` ✓
- `+254 793 020 804` ✓
- `0793-020-804` ✓

### Test Case 4: Permission Denial
1. Deny permission when requested
2. Click "Make Call" again
3. **Expected:** Error toast and permission request again
4. Deny and select "Don't ask again"
5. **Expected:** Settings dialog appears

### Test Case 5: Phone State Monitoring
1. Make a call
2. Monitor Logcat:
   ```bash
   adb logcat -s MainActivity:D
   ```
3. **Expected:** See state transitions:
    - `Call State: IDLE`
    - `Call State: OFFHOOK`
    - `Call State: IDLE` (after hang up)

### Test Case 6: No Phone App (Emulator)
1. Test on emulator without Google Play Services
2. Click "Make Call"
3. **Expected:** Toast shows "No phone app found on this device"

## 📊 Logcat Monitoring

### Filter by Tag
```bash
adb logcat -s MainActivity:D
```

### Expected Log Output
```
D/MainActivity: onCreate: Initializing Call Application
D/MainActivity: Phone state listener registered successfully
D/MainActivity: makePhoneCall: Attempting to call +254793020804
D/MainActivity: Call State: OFFHOOK - Call in progress
D/MainActivity: Call State: IDLE
```

### Error Logs
```bash
adb logcat -s MainActivity:E
```

## 🐛 Troubleshooting

### Issue: Build Failed - CardView Not Found
**Solution:**
```gradle
// Add to app/build.gradle dependencies
implementation 'androidx.cardview:cardview:1.0.0'
```
Then sync Gradle.

### Issue: Permission Dialog Never Shows
**Solution:**
- Check `targetSdk` in build.gradle is 23 or higher
- Verify `AndroidManifest.xml` has permissions declared
- Check device is running Android 6.0+

### Issue: App Crashes on Launch
**Solution:**
1. Check Logcat for stack trace:
   ```bash
   adb logcat | grep -i exception
   ```
2. Verify all resource files exist
3. Clean and rebuild:
   ```
   Build → Clean Project
   Build → Rebuild Project
   ```

### Issue: EditText Not Found
**Solution:**
- Verify `activity_main.xml` has `android:id="@+id/phoneNumberInput"`
- Check the ID matches in MainActivity.java
- Sync and rebuild project

### Issue: Invalid Phone Number Not Detected
**Solution:**
- Check regex patterns in `isValidPhoneNumber()` method
- Verify input type is set to "phone" in XML
- Test with Kenyan number formats

## 📸 Screenshots for Submission

Required screenshots for lab report:

1. **App Launch Screen** - Showing your name and default UI
2. **Permission Rationale Dialog** - First-time permission request
3. **System Permission Dialog** - Android permission prompt
4. **Input with Valid Number** - EditText filled with valid number
5. **Invalid Number Toast** - Error message for invalid input
6. **Successful Call** - Dialer opening with number
7. **Settings Dialog** - For permanent denial scenario
8. **IDE View** - Android Studio showing MainActivity.java
9. **Logcat Output** - Showing call state changes
10. **Build Success** - Gradle build completed

### How to Capture
- **Device:** Press Power + Volume Down
- **Emulator:** Click camera icon in toolbar
- **Logcat:** Right-click → Copy → Paste to document

## 📝 Lab Submission Checklist

For MIS6120 Lab 4a submission:

- [ ] Word document with screenshots
- [ ] Your name visible in app UI
- [ ] Permission request flow demonstrated
- [ ] Valid and invalid number tests shown
- [ ] IDE screenshots included
- [ ] Logcat output captured
- [ ] Brief explanation of enhancements (200-300 words)
- [ ] Code snippets of key methods
- [ ] References to Android documentation

## 🎓 Learning Objectives Achieved

This project demonstrates:

1. ✅ **Runtime Permissions:** Understanding Android 6.0+ permission model
2. ✅ **Intent System:** Using ACTION_CALL for phone calls
3. ✅ **TelephonyManager:** Monitoring phone state
4. ✅ **Input Validation:** Regex pattern matching
5. ✅ **Error Handling:** Try-catch and exception management
6. ✅ **UI/UX Design:** Material Design implementation
7. ✅ **Code Quality:** Documentation and organization
8. ✅ **Testing:** Multiple test scenarios
9. ✅ **Logging:** Debug and error logging
10. ✅ **Lifecycle Management:** Proper cleanup

## 🔗 Key Code Sections

### Permission Request (MainActivity.java:175-200)
```java
private void requestCallPermission() {
    if (ActivityCompat.shouldShowRequestPermissionRationale(this, 
            Manifest.permission.CALL_PHONE)) {
        showPermissionRationaleDialog();
    } else {
        ActivityCompat.requestPermissions(this,
                new String[]{Manifest.permission.CALL_PHONE},
                PERMISSION_REQUEST_CALL_PHONE);
    }
}
```

### Phone Number Validation (MainActivity.java:158-172)
```java
private boolean isValidPhoneNumber(String phoneNumber) {
    if (phoneNumber == null || phoneNumber.isEmpty()) {
        return false;
    }
    phoneNumber = phoneNumber.replaceAll("[\\s-]", "");
    return phoneNumber.matches("^\\+?254[17]\\d{8}$") || 
           phoneNumber.matches("^0[17]\\d{8}$");
}
```

### Making Call with Error Handling (MainActivity.java:254-280)
```java
private void makePhoneCall(String phoneNumber) {
    try {
        Intent phoneIntent = new Intent(Intent.ACTION_CALL);
        phoneIntent.setData(Uri.parse("tel:" + phoneNumber));
        
        if (phoneIntent.resolveActivity(getPackageManager()) != null) {
            startActivity(phoneIntent);
            showToast("Calling " + phoneNumber);
        } else {
            showToast("No phone app found on this device");
        }
    } catch (SecurityException e) {
        showToast("Permission denied to make calls");
        requestCallPermission();
    } catch (Exception e) {
        showToast("Error making call: " + e.getMessage());
    }
}
```

## 📚 Additional Resources

- [Complete Documentation](DOCUMENTATION.md) - Comprehensive technical documentation
- [Quick Guide](QUICK_GUIDE.md) - Fast implementation reference
- [Android Permissions Guide](https://developer.android.com/guide/topics/permissions/overview)
- [TelephonyManager API](https://developer.android.com/reference/android/telephony/TelephonyManager)
- [Material Design](https://material.io/develop/android)

## 🤝 Credits

**Developer:** Kevin Lemein  
**Course:** MIS6120 - Mobile Computing  
**Institution:** United States International University - Africa (USIU-Africa)  
**Instructor:** Dr. G. Chege  
**Date:** November 2025

## 📄 License

This project is submitted as part of academic coursework for MIS6120. Educational use only.

## 🆘 Support

For issues or questions:
1. Reach to me klemein15@gmail.com

---