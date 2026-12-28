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


## 2026-12-28 · 0.3.9

- [AIHub #1](https://github.com/WaraGe/AIHub/issues/1), [Android shared text](https://developer.android.com/training/sharing/receive) and [Open WebUI #29760](https://github.com/open-webui/open-webui/issues/29760) informed the project switch test. Android shared text alone cannot identify the originating project. In 0.3.8, request in A, switch to B, share the late reply and save as AI reply. Only B is available. Repeat the share and append to duplicate the text. 0.3.9 prompts for the destination, checks existing text and keeps B open. No automatic source inference.
- Temporary work remains memory-only. [ChatGPT](https://help.openai.com/ko-kr/articles/8914046-temporary-chat-in-chatgpt), [Gemini](https://support.google.com/gemini/answer/13275745) and the [Open WebUI report](https://github.com/open-webui/open-webui/issues/31633) inform the check that temporary replies never reach the saved-project picker.
- [Signal screen protection](https://support.signal.org/hc/en-us/articles/360043469312-Screen-Security) and [Bitwarden Android #2067](https://github.com/bitwarden/android/issues/2067) inform separate preview, capture and clipboard tests. Clipboard clearing is foreground-only and best effort. Unknown ownership or a newer foreign clip prevents clearing.
- The Pickle and Meta Muse store pages above identify the apps. They do not establish support for returning text via Android Sharesheet. The test receiver remains a stand-in.
