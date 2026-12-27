# JAM

JAM is an Android messaging app that works both online and offline. Online, you can send text and pictures to your contacts anywhere through Firebase. Offline, you can chat with a nearby device over Bluetooth, without an account or internet connection.

> **Note:** JAM does not encrypt messages itself yet, so avoid using it for sensitive conversations. See [Limitations](docs/LIMITATIONS.md).

## Screenshots

![Five JAM screens: sign in, offline device list, offline chat, profile, and the online Explore tab](jam.png)

*From left to right: sign in, offline devices, offline chat, profile and Explore.*

## Documentation

- [Features and options](docs/FEATURES.md)
- [How it works](docs/HOW_IT_WORKS.md)
- [Limitations](docs/LIMITATIONS.md)

## Install the app

The v1.0.6 APK needs Android 6.0 (API 23) or later. Builds from the current source need Android 7.0 (API 24) or later. Download the APK from the [v1.0.6 release](https://github.com/amritoo/JAM/releases/tag/v1.0.6) and open it on your phone.

## Set up the project

### Requirements

- A recent version of [Android Studio](https://developer.android.com/studio) that supports Android Gradle Plugin 9.4
- JDK 17 or newer (tested with JDK 21)
- Android SDK Platform 37
- A phone or emulator with Android 7.0 or later. Offline chat needs two physical phones with Bluetooth.

### Steps

1. Clone the repository:

   ```shell
   git clone https://github.com/amritoo/JAM.git
   ```

2. Open the `JAM` folder in Android Studio.
3. In the Gradle settings, set **Gradle JDK** to JDK 17 or newer.
4. Let Gradle sync, and install any SDK packages it asks for.

### Use your own Firebase project (optional)

The repository includes a `google-services.json` that points to the JAM team's Firebase project. To use your own:

1. Create a project in the [Firebase console](https://console.firebase.google.com/) and add an Android app with the package name `app.jam.jam`.
2. Turn on **Email/Password** sign-in, **Realtime Database** and **Storage**. Storage may require a paid plan.
3. Set security rules for the database and storage. They are not included in this repository.
4. Download `google-services.json` and replace [`app/google-services.json`](app/google-services.json).
5. Create an admin account in your project, then put its user ID in `CHILD_ADMIN_USER_ID` in [`Constants.java`](app/src/main/java/app/jam/jam/data/Constants.java). New users get this account as their first contact.

## Run the project

**From Android Studio:** connect a phone with USB debugging on, or start an emulator, then press **Run**.

**From a terminal:** set `JAVA_HOME` to JDK 17 or newer and `ANDROID_HOME` to your Android SDK folder. Then build and install on the connected device:

```shell
# Windows
.\gradlew.bat installDebug

# macOS or Linux
sh gradlew installDebug
```

To only build the APK, use `assembleDebug` instead. The file is saved in `app/build/outputs/apk/debug/`.

### Try offline chat

1. Install JAM on two phones and turn on Bluetooth.
2. On both, choose **Start in offline mode instead** and allow location access.
3. Tap **Make discoverable** on one phone and **Scan** on the other. Pairing the phones first makes them easier to find.
4. On each phone, tap the other one in the list. Start chatting when the status shows **Connected**.

## Built with

- Java and XML layouts
- Firebase Authentication, Realtime Database and Storage
- Bluetooth Classic
- [FirebaseUI](https://github.com/firebase/FirebaseUI-Android), [Picasso](https://github.com/square/picasso), [Android Image Cropper](https://github.com/CanHub/Android-Image-Cropper) and [CircleImageView](https://github.com/hdodenhof/CircleImageView)

## Contributing

Issues and pull requests are welcome. The [suggested improvements](docs/LIMITATIONS.md#suggested-order-of-improvements) are a good place to start.
