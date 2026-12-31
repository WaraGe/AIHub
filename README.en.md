<div align="center">

<p align="center">
  <img src="docs/hero.svg" alt="AIHub — One prompt. Your choice of AI." width="100%">
</p>

<h3 align="center">Compare answers from multiple AI services in one project.</h3>

**1.0.0 stable** · Unsaved per-AI drafts and project briefs survive rotation. App searches no longer leak into drafts. [Release notes](notes/1.0.0.md) · [Roadmap](docs/ROADMAP.md)

[한국어](README.md) · **English**

AIHub organizes prompts and replies on Android. Assign each service a role and send the first answer to another AI for review.

<p align="center">
  <a href="https://github.com/WaraGe/AIHub/releases/download/v1.0.0/AIHub-1.0.0.apk"><img alt="Download APK" src="https://img.shields.io/badge/Download_APK-1.0.0-4845CB?style=for-the-badge&amp;logo=android&amp;logoColor=white"></a>
  <a href="https://github.com/WaraGe/AIHub/releases/latest"><img alt="최신 릴리스" src="https://img.shields.io/github/v/release/WaraGe/AIHub?style=for-the-badge&amp;label=Latest&amp;color=087B76"></a>
</p>

[Get started](#start) · [Appearance](#looks) · [Data](#privacy) · [English](#english)

<a id="start"></a>

## Working across services

1. Save an **AI workflow** per project. Repeat the same request or pass earlier replies to another service. Review and send manually in each app.
2. **Side by side** marks sentences shared by every answer in green after whitespace normalization. Amber indicates other wording. Colors only compare text.
3. Project briefs are excluded until confirmed after each edit. Use **Checkpoints → Save first** to keep your current session before restoring another. Up to ten checkpoints are kept.

   **[Checkpoints and sharing](notes/0.8.5.md)** · New checkpoints store reply decisions and reasons on this device. Sharing accepted replies includes their acceptance reasons. Review the preview before sending.
4. Long-press to select up to eight documents of the same type or a set of images under **Share with PC or another app**. Check whether the destination accepts both text and files. Split-screen placement depends on device and app support.

**Incoming shares**　One preview and four more messages can wait in memory, including while locked. Check the project and AI before saving. Changing a service destination revokes permission to include its supplement.

**App lock**　Set a screen lock on Android 11 or later, then enable App lock in Settings. Authentication is required after the app is fully hidden or the screen is recreated. Captures and previews are blocked. Stored files are not encrypted by this option. The Android 13–15 emulator tests cover PIN authentication and cancellation. Physical biometric sensors remain unverified.

**Privacy**　Hiding the recent preview requires Android 13+. Clipboard clearing is manual in the foreground, requires a matching AIHub marker and is not guaranteed. Temporary sessions may disappear when the process ends. Copies can remain in other apps or on the clipboard. Settings let you hide recent previews, block captures or clear the current AIHub clipboard item.

### Connecting apps and collecting replies

- Search installed apps by name or package. Disable the text-share filter to find copy-and-open targets. Actual Pickle and Muse support remains unverified.
- Preview UTF-8 files up to 50,000 characters in Library or append partial replies to an existing answer.
- Use custom review criteria or shuffle and number reply headings. Names in the body remain visible.

**Settings → Check for updates** shows release notes and the SHA-256 supplied by GitHub. When a matching official APK is available, download it in your browser and compare its checksum before installing.

Shared previews and pending file requests survive window resizing in memory, but are lost if the process ends.

## Get started

Install the [latest APK](https://github.com/WaraGe/AIHub/releases/latest) on Android 9 or later. The 0.1.0 debug build used a different signature. Copy important drafts before uninstalling it, as uninstalling deletes local data. Releases from 0.1.1 share a certificate.

### Use two apps in one project

[Pickle](https://play.google.com/store/apps/details?id=com.pickle.client) and [Meta Muse](https://play.google.com/store/apps/details?id=com.facebook.aura) are default app targets. In Services, switch an existing web entry to its official app or connect another installed app.

<div align="left">

1. Select a service, write your prompt and choose **Copy and open**.
2. Check the app and package in the preview. Android sharing is available only for apps that accept plain text. Otherwise paste and send the prompt yourself.
3. Share the response back to AIHub or paste it into the project. Check the source and destination before saving.
4. Compare replies or pass the first answer to another reviewer.

</div>

AIHub does not read conversations in other apps or send prompts automatically. App associations stay on the device.

### Check app support

Open **Services → Connect → Test connection** to check the package name, launch target and text receiver. Use **Test text** to try a sample without exposing your draft. A registered receiver does not guarantee that the app opens a chat composer.

Select text in supported apps and choose AIHub, or copy a reply and tap **Paste text**. Under **More → Save as AI reply**, confirm the source yourself. The last service used in this project is suggested for up to 30 minutes while the app remains open.

### Project preferences and autosave

The first 0.2.5 launch copies the previous shared configuration to existing projects. Each project then keeps its own AI selection, roles, mode, current task and routing rules. Service connections, task lists and templates remain shared. Drafts save after 600 ms of inactivity. In Library, hide a project to exclude it from the list and search. Restore it through Hidden projects. Hiding is not a security lock.

### Search, restore and compare

Search the current project or the entire library. Save a restore point before editing and keep a separate copy of replies you want to retain. Compare two or more replies side by side before requesting a combined review.

Create up to 30 personal templates per device with eight fields each. Repeated fields need only one value. If you omit `{{draft}}`, AIHub appends the draft. Built-in templates cover summarization, fact checking, code review, comparison, editing and troubleshooting.

Share text from a browser or messenger and choose whether to append or replace the draft. Export project instructions, drafts and answers as plain text. Accounts and settings are excluded.

### Example: code review

Assign implementation to ChatGPT and review to Claude. Paste the first response into the comparison view and choose the next reviewer to pass along the request and the code.

| Tab | Tasks |
| --- | --- |
| Work | Select services, share a prompt and compare answers |
| Services | Edit roles, HTTPS addresses and task types |
| Library | Manage projects, drafts, favorites and optional copy history |
| Settings | Customize appearance, widgets, backups and updates |

## Android 15 screenshots

| Tablet | Korean dark mode | Settings |
| :---: | :---: | :---: |
| ![작업 화면](docs/tablet.png) | ![한국어 다크 모드](docs/korean.png) | ![설정](docs/settings.png) |

| Search | Target app | Saved reply |
| :---: | :---: | :---: |
| ![검색](docs/search.png) | ![테스트 앱 선택](docs/handoff.png) | ![테스트 응답](docs/reply.png) |

00 Share Receiver is an emulator test app excluded from the release. [Android 13–15 emulator checks for 1.0.0](https://github.com/WaraGe/AIHub/actions/runs/52937569413)

<a id="looks"></a>

## Appearance and shortcuts

<img src="docs/icons.svg" width="100%" alt="오로라, 민트, 라일락, 코랄, 오션, 그래파이트">

Aurora is the default icon. Some launchers require adding the shortcut again after you switch icons. Choose system, light or dark mode and reduce visual effects as needed. Android 12 and later support bottom bar blur.

At 760 dp and wider, the service picker and editor appear side by side. Choose a service for the widget or add a tile from Android Quick Settings.

<a id="privacy"></a>

## Data

AIHub uses your existing subscriptions. Services manage their own limits. Drafts, instructions and pasted answers stay in app storage. A local undo copy is cleared when the draft is deleted.

Prompts can remain on the clipboard. Keep passwords, keys and confidential material out of prompts. The unencrypted settings backup contains only theme, language, font and task types. Update checks request public release information from GitHub. Compare the download with the [release SHA-256](https://github.com/WaraGe/AIHub/releases/latest).

<details>
<summary>Build and signature verification</summary>

Use JDK 17, Gradle 8.9 and Android SDK 35.

<div align="left">

~~~sh
gradle :app:assembleRelease
apksigner verify --print-certs AIHub-1.0.0.apk
~~~

</div>

AIHub-1.0.0.apk SHA-256

`43cffb3dcc64fd6d72a5af1e4143b46cb56ca3a259baff5252cca43201739a95`

Signing certificate SHA-256

<div align="left">

~~~text
652c1c170f8e5c55fc3121a434527c974385e149442ff144015a817728bd411e
~~~

</div>

[Build and device tests](https://github.com/WaraGe/AIHub/actions) · [Release notes](notes) · [References](docs/SOURCES.md)

</details>

<details>
<summary>Design references</summary>

[Project search](https://www.reddit.com/r/ChatGPTcomplaints/comments/1qlmk00/) · [Folder search](https://github.com/open-webui/open-webui/discussions/27710) · [Edit history](https://github.com/ChatGPTNextWeb/NextChat/issues/6130) · [Template fields](https://github.com/open-webui/open-webui/discussions/5024) · [Model comparison](https://github.com/open-webui/docs/blob/main/docs/features/chat-conversations/chat-features/multi-model-chats.mdx)

</details>

<a id="english"></a>

[Get the latest APK](https://github.com/WaraGe/AIHub/releases/latest) · [Report an issue](https://github.com/WaraGe/AIHub/issues)

</div>
