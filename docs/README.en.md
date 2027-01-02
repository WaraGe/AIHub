<div align="center">

<p align="center">
  <img src="hero.svg" alt="AIHub — One prompt. Your choice of AI." width="100%">
</p>

[한국어](../README.md) | **English** | [简体中文](README.zh-CN.md) | [繁體中文](README.zh-TW.md) | [日本語](README.ja.md) | [ไทย](README.th.md)

# AIHub

**An Android app that organizes prompts and replies by project and compares them side by side.**

Android 9+ · v1.0.1

[![Download APK](https://img.shields.io/badge/Download_APK-1.0.1-4845CB?style=for-the-badge&logo=android&logoColor=white)](https://github.com/WaraGe/AIHub/releases/download/v1.0.1/AIHub-1.0.1.apk)　[![Latest release](https://img.shields.io/github/v/release/WaraGe/AIHub?style=for-the-badge&label=Latest&color=087B76)](https://github.com/WaraGe/AIHub/releases/latest)

</div>

## Features

- **Projects** — Save prompts, replies and briefs per project, and assign each AI a role and review order.
- **Send to AI apps** — Copy a request and open ChatGPT, Gemini, Claude, Codex or another app. You can connect installed apps directly.
- **Collect replies by sharing** — Share text from another app to AIHub to append it to the draft or save it as an AI reply.
- **Compare replies** — Put replies side by side; sentences shared by every answer are green, other wording is amber, and you can ask the next AI to review.
- **Library and search** — Unified search, checkpoints, templates (six built-in, user editable) and text export.
- **Extras** — Home widget and Quick Settings tile, themes and six icons, app lock, settings backup, in-app update check.

## Requirements

| Item | Details |
| --- | --- |
| Device | Android 9 or later (app lock needs a device screen lock) |
| AI services | Built-in ChatGPT, Gemini, Claude and Codex URLs + custom HTTPS URLs |
| Connected apps | Pickle and Meta Muse built in + any installed app you add |

<a id="start"></a>

## Install and use

1. Download the latest APK from [Releases](https://github.com/WaraGe/AIHub/releases/latest) and install it.
2. In **Work**, choose an AI, assign its role and write a request. Check the connected app for each service in **AI management**.
3. Tap **Copy request and open AI** to pick the target app. If sharing fails, use **Copy request only** and paste in the app.
4. Share the reply from the AI app and choose **AIHub → Save reply**, or copy the reply and paste it into **Reply input** in AIHub.
5. Use **Compare side by side → Compare → Overall review** to check differences and ask the next AI to review.

## Changelog

[GitHub Releases](https://github.com/WaraGe/AIHub/releases) — changes and previous APKs

<details>
<summary><b>Permissions</b></summary>

| Permission | Purpose |
| --- | --- |
| Internet | Update check (GitHub Releases API, HTTPS) |
| Biometrics | App lock |

</details>

<details>
<summary><b>Notes and data</b></summary>

- AIHub does not call paid AI APIs; accounts and usage limits are managed by each service. It never reads or sends conversations in other apps automatically. Sending requests and bringing replies back is manual.
- Drafts, briefs and pasted replies are stored on the device. Copied requests can stay in the Android clipboard, so do not copy passwords, API keys or private material.
- **App lock** — Set a device screen lock (PIN, pattern or password), then turn on **Settings → App lock**. Authentication is required when the app is fully hidden or the screen is recreated, and screen capture is blocked. Stored files themselves are not encrypted.
- **Settings backup** — Includes only theme, language, font and task types; the backup JSON is not encrypted.
- Add the widget and Quick Settings tile in settings. While app lock is on, shared text is reviewed after unlocking.

</details>

<details>
<summary><b>Troubleshooting</b></summary>

- **The app does not receive a request** — In **AI management → Pickle or Muse app connection → Check connection**, check the package name and text-receive registration, and test the path with **Test sentence**. Registration does not guarantee that a specific chat screen opens.
- **No share menu** — Select the text, long-press and look for AIHub in More, or copy the reply and use **Work → Paste → Save as reply**. The clipboard is read only when you press the button.
- **A reply lands in the wrong place** — Check the app name and package in the preview, and use **Copy and open** when sharing is not supported. Whether the target app accepts both text and files must be checked in that app.

</details>

<details>
<summary><b>Build from source</b></summary>

Build with JDK 17, Gradle 8.9 and Android SDK 35.

```bash
gradle :app:assembleRelease
apksigner verify --print-certs AIHub-1.0.1.apk
```

- Package: `com.ukbuild.aihub` · version 1.0.1 (versionCode 95)
- APK: [AIHub-1.0.1.apk](https://github.com/WaraGe/AIHub/releases/download/v1.0.1/AIHub-1.0.1.apk) · [SHA-256](https://github.com/WaraGe/AIHub/releases/download/v1.0.1/AIHub-1.0.1.apk.sha256)
- A separately signed APK added to `dist` goes through Android 13, 14 and 15 install and run checks before it is published to GitHub Releases. Signing keys are not included in the repository.

</details>
