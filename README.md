# Nagisumi Messages

A standalone, permission-free **SMS composer preview** for the Nagisumi family. Type one
phone number and a draft. Tap **Open messaging app** to review, edit, and send it in your
existing Android texting app. Nothing is sent by Nagisumi Messages.

- Does not ask to become the default SMS app, load a contact list, or access messages.
- No storage, network access, analytics, background work, or backups. Drafts live in memory
  and may disappear if the activity is recreated. The receiving app may save its own copy.
- The receiving app controls SIM choice, carrier charges, final recipient/message, and sending.
- Android 13+; debug and release application IDs are separate.

## Build and test

Use JDK 17 or later with the Android SDK platform configured in the Gradle build.

```sh
./gradlew :apps:messages:testDebugUnitTest :apps:messages:assembleDebug
```

Use a disposable emulator, a synthetic number such as `202-555-0123`, and a fake draft.
Verify the handoff only opens the texting UI, the destination and message are correct, and
nothing sends without a separate action. Cancel in the messaging app. Check the missing-app
message on an emulator without an SMS handler. Real numbers and conversations do not belong
in fixtures, logs, or screenshots.

## Future scope

This is not an inbox, an RCS client, or a replacement for the default texting app. True
SMS/MMS handling needs the [Android default SMS contract](https://developer.android.com/reference/android/provider/Telephony),
permission and role review, secure storage and deletion, and carrier testing. Prove those
flows with synthetic emulator data before requesting explicit consent for real-device testing.

The handoff follows Android’s [common intents guidance](https://developer.android.com/guide/components/intents-common#ComposeMessage).

## License

GPL-3.0-or-later. See [LICENSE](LICENSE), [NOTICE](NOTICE), and
[third-party notices](THIRD_PARTY_NOTICES.md). The included design library is pinned in
[`upstream.lock`](upstream.lock).
