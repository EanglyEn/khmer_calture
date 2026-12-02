# Privacy Policy – Khmer Culture Explorer

_Last updated: 2 December 2026_

Khmer Culture Explorer ("the app") is a free guide to Cambodian heritage, made by EanglyEn. This policy explains what the app does with information on your phone. In short: **unless you choose to sign in, the app does not collect, store on a server, or share any personal information.** Signing in is optional and only used to back up and sync your own data (see "Optional account" below).

## What the app keeps on your phone

The app saves a few choices on your phone only, so they are still there next time you open it:

- your wishlist (the items you marked with a heart),
- the items you viewed recently, and the items you marked as learned,
- your settings: style, colour theme, light or dark, text size, festival reminders on or off, and language,
- your best quiz score.

If you are not signed in, this information never leaves your phone. It is deleted when you clear the app's data or uninstall the app. Android may include it in your own device backup, if you have backup turned on; that backup is handled by your phone and your Google account, not by the app.

## Internet use

The photos and the audio recording of cultural items are built into the app, so viewing them needs no internet and contacts no one.

The app uses the internet only to download map tiles from OpenStreetMap (`tile.openstreetmap.org`) when you open the map, and for the optional features described below (sign-in and song search).

Map tiles are requested the same way a web browser loads a picture. As with any website, OpenStreetMap can see your device's IP address and the app's name; see the [OpenStreetMap Foundation privacy policy](https://osmfoundation.org/wiki/Privacy_Policy). The app sends no other information to it.

The app has no advertising, no analytics and no tracking.

## Optional account (sign in with Google)

You can use every part of the app without an account. If you choose **Sign in with Google** in Settings:

- **What is stored:** your Google account's name, email address, profile photo link and a user ID (handled by Google Firebase Authentication), and a copy of your wishlist, the items you marked as learned and your best quiz score (stored in Google Cloud Firestore under your user ID). The app also stores a random ID for each of your phones, so changes are not sent back to the phone that made them.
- **Why:** only to back up this data and keep it the same on all phones where you sign in.
- **Who can see it:** only you. Security rules let each signed-in user read and write only their own data. It is not shared with anyone and not used for advertising.
- **Where it is processed:** by Google Firebase, under the [Firebase privacy and security terms](https://firebase.google.com/support/privacy).
- **Signing out** stops syncing; the data on your phone stays.
- **Deleting your account:** in Settings, choose **Delete account**. This permanently deletes your account and its cloud copy straight away. The data on your phone stays until you clear the app's data or uninstall it. You can also ask for deletion by opening an issue at https://github.com/EanglyEn/khmer_calture/issues.

## Khmer songs (YouTube)

The Songs screen finds and plays songs from YouTube:

- When you search, the words you type (for example a song title or singer) are sent to the YouTube Data API to find matching videos. Nothing else about you is sent.
- Songs play in YouTube's own embedded player. While a song plays, YouTube receives what it needs to play the video, as when you watch an embedded YouTube video on a website, and may show ads.
- This uses YouTube API Services and is covered by the [YouTube Terms of Service](https://www.youtube.com/t/terms) and the [Google Privacy Policy](https://policies.google.com/privacy).

The app does not keep a history of your song searches.

## Notifications

If you turn on festival reminders, the app schedules notifications on your phone. Android asks your permission first. You can turn reminders off in the app's Settings at any time.

## Location

The app does not ask for or use your location. The map shows where cultural places are, not where you are.

## Children

The app is suitable for all ages. Without signing in it collects no information from anyone. Signing in is optional; children should ask a parent or guardian before signing in with a Google account.

## Changes

If this policy changes, the new version will be published at this same address with a new date.

## Contact

Questions about this policy can be raised on the project's GitHub page: <https://github.com/EanglyEn/khmer_calture/issues>.
