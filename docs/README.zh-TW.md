<div align="center">

<p align="center">
  <img src="hero.svg" alt="AIHub — One prompt. Your choice of AI." width="100%">
</p>

[한국어](../README.md) | [English](README.en.md) | [简体中文](README.zh-CN.md) | **繁體中文** | [日本語](README.ja.md) | [ไทย](README.th.md)

# AIHub

**依專案整理請求與多個 AI 的回答，並並排比較、審閱的 Android 應用程式。**

Android 9+ · v1.0.1

[![下載 APK](https://img.shields.io/badge/%E4%B8%8B%E8%BC%89_APK-1.0.1-4845CB?style=for-the-badge&logo=android&logoColor=white)](https://github.com/WaraGe/AIHub/releases/download/v1.0.1/AIHub-1.0.1.apk)　[![最新版本](https://img.shields.io/github/v/release/WaraGe/AIHub?style=for-the-badge&label=Latest&color=087B76)](https://github.com/WaraGe/AIHub/releases/latest)

</div>

## 主要功能

- **依專案整理** — 每個專案儲存請求、回答與說明，並為 AI 指定角色與協作順序。
- **傳送到 AI 應用程式** — 複製請求後開啟 ChatGPT、Gemini、Claude、Codex 等應用程式。可直接連接已安裝的應用程式。
- **透過分享收集回答** — 在其他應用程式選取文字並分享到 AIHub，即可附加到草稿或儲存為 AI 回答。
- **回答比較** — 並排顯示回答，所有回答共有的句子標綠色、其他表述標橘色，並可請下一個 AI 審閱。
- **保存與搜尋** — 統一搜尋、還原點、範本(內建 6 種、可自訂)與文字匯出。
- **便利功能** — 桌面小工具與快速設定磚、主題與 6 種圖示、應用程式鎖、設定備份、應用程式內更新檢查。

## 支援環境

| 項目 | 說明 |
| --- | --- |
| 裝置 | Android 9 以上 (應用程式鎖需要設定裝置螢幕鎖) |
| AI 服務 | 內建 ChatGPT、Gemini、Claude、Codex 網址 + 自行登記的 HTTPS 網址 |
| 連接應用程式 | 內建 Pickle、Meta Muse 連接 + 自行加入已安裝應用程式 |

<a id="start"></a>

## 安裝與使用

1. 從 [Releases](https://github.com/WaraGe/AIHub/releases/latest) 下載最新 APK 並安裝。
2. 在**工作**中選擇 AI、指定角色並寫下請求。在**AI 管理**中確認各服務要連接的應用程式。
3. 點**複製請求並開啟 AI** 選擇目標應用程式。若無法分享，請用**僅複製請求**後在對應應用程式貼上。
4. 在 AI 應用程式分享回答並選擇 **AIHub → 儲存回答**，或複製回答後貼到 AIHub 的**回答輸入**。
5. 用**並排檢視回答 → 比較 → 綜合審閱**查看差異，並請下一個 AI 審閱。

## 更新紀錄

[GitHub Releases](https://github.com/WaraGe/AIHub/releases) — 各版本變更與舊版 APK

<details>
<summary><b>權限說明</b></summary>

| 權限 | 用途 |
| --- | --- |
| 網際網路 | 檢查更新 (GitHub Releases API, HTTPS) |
| 生物辨識 | 應用程式鎖 |

</details>

<details>
<summary><b>注意事項 · 資料管理</b></summary>

- AIHub 不呼叫付費 AI API，各服務的帳號與用量限制由該服務管理。不會自動讀取或傳送其他應用程式中的對話，傳送請求與取回回答皆由使用者手動完成。
- 草稿、說明、貼上的回答保存在裝置內。複製的請求可能留在 Android 剪貼簿，請勿放入密碼、API 金鑰或私密資料。
- **應用程式鎖** — 先設定裝置螢幕鎖(PIN、圖案或密碼)，再開啟**設定 → 應用程式鎖**。應用程式被完全遮住或畫面重建時需要驗證，並阻止螢幕擷取。不會加密儲存檔案本身。
- **設定備份** — 僅包含主題、語言、字型與任務類型，備份 JSON 未加密。
- 小工具與快速設定磚需在設定中加入。應用程式鎖開啟時，透過分享收到的文字也需解鎖後確認。

</details>

<details>
<summary><b>疑難排解</b></summary>

- **應用程式收不到請求** — 在 **AI 管理 → Pickle 或 Muse 應用程式連接 → 檢查連接**中確認套件名稱和文字接收登錄狀態，並用**測試句子**檢查傳送路徑。登錄接收不保證開啟特定聊天視窗。
- **沒有分享選單** — 長按選取文字，在更多中尋找 AIHub，或複製回答後用**工作 → 貼上 → 儲存為回答**。僅在按下按鈕時讀取剪貼簿。
- **回答進了錯誤位置** — 確認預覽中的應用程式名稱與套件，不支援分享時使用**複製後開啟**。目標應用程式能否同時接收文字與檔案，需在該應用程式確認。

</details>

<details>
<summary><b>開發 · 自行編譯</b></summary>

使用 JDK 17、Gradle 8.9、Android SDK 35 編譯。

```bash
gradle :app:assembleRelease
apksigner verify --print-certs AIHub-1.0.1.apk
```

- 套件：`com.ukbuild.aihub` · 版本 1.0.1 (versionCode 95)
- APK：[AIHub-1.0.1.apk](https://github.com/WaraGe/AIHub/releases/download/v1.0.1/AIHub-1.0.1.apk) · [SHA-256](https://github.com/WaraGe/AIHub/releases/download/v1.0.1/AIHub-1.0.1.apk.sha256)
- 另行簽章的 APK 加入 `dist` 後，通過 Android 13、14、15 安裝與執行檢查再發布到 GitHub Releases。倉庫不包含簽章私鑰。

</details>
