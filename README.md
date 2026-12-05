# iGallery | م

A fast, private photo and video gallery for Android, with four complete design styles and smooth animations.
The gallery itself works offline: no internet permission, no ads, no tracking, no account.

iGallery | م is made for:

- custom ROMs that ship without a usable gallery app,
- phones whose only gallery is a cloud photo app,
- anyone who wants a smooth, good-looking gallery that keeps their photos private.

## Features

- **Four design styles** with their own layouts and animations, inspired by iOS (Liquid Glass), Samsung One UI,
  Xiaomi HyperOS and Google Gemini
- Photos, videos and GIFs from internal storage and the SD card
- Albums: create, rename, hide, sub-albums, move media between albums, move whole albums between internal storage
  and SD card
- Favorites and trash
- Deep zoom, readable even on huge photos and very long scroll screenshots
- Editor: crop, rotate and mirror photos and videos (saved as a copy)
- Storage overview for internal storage and SD card
- Open photos and videos from other apps ("Open with")
- English and German
- Adjustable graphics quality for older or low-memory devices

## Privacy

iGallery | م has no `INTERNET` permission and does not run a network client. Email, Telegram and privacy-policy
links are handed to the corresponding external app or browser, which may use the network independently. The app
only asks for access to your photos and videos. Settings stay on your device.

**Privacy policy:** https://igallery-m-privacy.mouhamed-support.workers.dev/

## Requirements

Android 10 (API 29) or newer.

## Building

Requirements: JDK 17 and the Android SDK (compile SDK 34).

```sh
./gradlew assembleRelease
```

The APK is written to `app/build/outputs/apk/release/`. Without a signing key the release APK is unsigned.
To sign it, create a `keystore.properties` file in the project root (it is git-ignored and must never be committed):

```properties
storeFile=/path/to/your-release-key.jks
storePassword=...
keyAlias=...
keyPassword=...
```

## Disclaimer

iGallery | م is an independent project and is not affiliated with, endorsed by or connected to Apple, Samsung,
Xiaomi or Google. Their names are only used to describe the visual style each design is inspired by.

## License

Copyright (C) 2026 Soretake

This program is free software: you can redistribute it and/or modify it under the terms of the GNU General Public
License as published by the Free Software Foundation, either version 3 of the License, or (at your option) any later
version.

This program is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied
warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the [GNU General Public License](LICENSE) for
more details.
