<div align="center">

<p align="center">
  <img src="hero.svg" alt="AIHub — One prompt. Your choice of AI." width="100%">
</p>

[한국어](../README.md) | [English](README.en.md) | **简体中文** | [繁體中文](README.zh-TW.md) | [日本語](README.ja.md) | [ไทย](README.th.md)

# AIHub

**按项目整理请求与多个 AI 的回答，并排比较、审阅的 Android 应用。**

Android 9+ · v1.0.1

[![下载 APK](https://img.shields.io/badge/%E4%B8%8B%E8%BD%BD_APK-1.0.1-4845CB?style=for-the-badge&logo=android&logoColor=white)](https://github.com/WaraGe/AIHub/releases/download/v1.0.1/AIHub-1.0.1.apk)　[![最新版本](https://img.shields.io/github/v/release/WaraGe/AIHub?style=for-the-badge&label=Latest&color=087B76)](https://github.com/WaraGe/AIHub/releases/latest)

</div>

## 主要功能

- **按项目整理** — 每个项目保存请求、回答和说明，并为 AI 指定角色与协作顺序。
- **发送到 AI 应用** — 复制请求后打开 ChatGPT、Gemini、Claude、Codex 等应用。可直接连接已安装的应用。
- **通过共享收集回答** — 在其他应用选中文字并分享到 AIHub，即可追加到草稿或保存为 AI 回答。
- **回答比较** — 并排显示回答，所有回答共有的句子标绿色、其他表述标橙色，并可请下一个 AI 审阅。
- **保存与搜索** — 统一搜索、还原点、模板(内置 6 种、可自定义)与文本导出。
- **便捷功能** — 桌面小组件与快捷设置磁贴、主题与 6 种图标、应用锁、设置备份、应用内更新检查。

## 支持环境

| 项目 | 说明 |
| --- | --- |
| 设备 | Android 9 及以上 (应用锁需要设置设备屏幕锁) |
| AI 服务 | 内置 ChatGPT、Gemini、Claude、Codex 地址 + 自行登记的 HTTPS 地址 |
| 连接应用 | 内置 Pickle、Meta Muse 连接 + 自行添加已安装应用 |

<a id="start"></a>

## 安装与使用

1. 从 [Releases](https://github.com/WaraGe/AIHub/releases/latest) 下载最新 APK 并安装。
2. 在**工作**中选择 AI、指定角色并写下请求。在**AI 管理**中确认各服务要连接的应用。
3. 点按**复制请求并打开 AI** 选择目标应用。若无法共享，请用**仅复制请求**后在对应应用中粘贴。
4. 在 AI 应用中分享回答并选择 **AIHub → 保存回答**，或复制回答后粘贴到 AIHub 的**回答输入**。
5. 用**并排查看回答 → 比较 → 综合审阅**查看差异，并请下一个 AI 审阅。

## 更新记录

[GitHub Releases](https://github.com/WaraGe/AIHub/releases) — 各版本变更与旧版 APK

<details>
<summary><b>权限说明</b></summary>

| 权限 | 用途 |
| --- | --- |
| 互联网 | 检查更新 (GitHub Releases API, HTTPS) |
| 生物识别 | 应用锁 |

</details>

<details>
<summary><b>注意事项 · 数据管理</b></summary>

- AIHub 不调用付费 AI API，各服务的账号与用量限制由该服务管理。不会自动读取或发送其他应用中的对话，发送请求与取回回答均由用户手动完成。
- 草稿、说明、粘贴的回答保存在设备内。复制的请求可能留在 Android 剪贴板，请勿放入密码、API 密钥或私密资料。
- **应用锁** — 先设置设备屏幕锁(PIN、图案或密码)，再开启**设置 → 应用锁**。应用被完全遮挡或画面重建时需要认证，并阻止屏幕截图。不会加密存储文件本身。
- **设置备份** — 仅包含主题、语言、字体和任务类型，备份 JSON 未加密。
- 小组件与快捷设置磁贴需在设置中添加。应用锁开启时，通过共享收到的文字也需解锁后确认。

</details>

<details>
<summary><b>故障排查</b></summary>

- **应用收不到请求** — 在 **AI 管理 → Pickle 或 Muse 应用连接 → 检查连接**中确认包名和文本接收登记状态，并用**测试句子**检查传输路径。登记接收并不保证打开特定聊天窗口。
- **没有共享菜单** — 长按选中文字，在更多中查找 AIHub，或复制回答后用**工作 → 粘贴 → 保存为回答**。仅在按下按钮时读取剪贴板。
- **回答进了错误位置** — 确认预览中的应用名称与包名，不支持共享时使用**复制后打开**。目标应用能否同时接收文字与文件，需在该应用中确认。

</details>

<details>
<summary><b>开发 · 自行编译</b></summary>

使用 JDK 17、Gradle 8.9、Android SDK 35 编译。

```bash
gradle :app:assembleRelease
apksigner verify --print-certs AIHub-1.0.1.apk
```

- 包名：`com.ukbuild.aihub` · 版本 1.0.1 (versionCode 95)
- APK：[AIHub-1.0.1.apk](https://github.com/WaraGe/AIHub/releases/download/v1.0.1/AIHub-1.0.1.apk) · [SHA-256](https://github.com/WaraGe/AIHub/releases/download/v1.0.1/AIHub-1.0.1.apk.sha256)
- 另行签名的 APK 加入 `dist` 后，通过 Android 13、14、15 安装与运行检查再发布到 GitHub Releases。仓库不包含签名私钥。

</details>
