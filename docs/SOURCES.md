# Android references

Incoming text handling uses the Android ACTION_SEND contract. AIHub implements its own Java preview, append, undo and export flow.

- [Android Developers – Receive data](https://developer.android.com/training/sharing/receive)
- [Android Open Source Project – SharesheetSnippets.kt](https://github.com/android/snippets/blob/6b6708573d7bcaf0cd279aedaf9c4d77c71c5b76/compose/snippets/src/main/java/com/example/compose/snippets/sharesheet/SharesheetSnippets.kt), Apache License 2.0, reference only.

# Native app integration

- [Pickle on Google Play](https://play.google.com/store/apps/details?id=com.pickle.client)
- [Meta Muse on Google Play](https://play.google.com/store/apps/details?id=com.facebook.aura)
- [Android package visibility](https://developer.android.com/training/package-visibility/declaring)
- [Sending text with Android intents](https://developer.android.com/training/sharing/send)

The emulator uses an independent test-only receiver with a different package ID. It validates the Android handoff and does not assert that either commercial app accepts a prompt.
