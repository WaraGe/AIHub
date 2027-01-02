<div align="center">

<p align="center">
  <img src="hero.svg" alt="AIHub — One prompt. Your choice of AI." width="100%">
</p>

[한국어](../README.md) | [English](README.en.md) | [简体中文](README.zh-CN.md) | [繁體中文](README.zh-TW.md) | **日本語** | [ไทย](README.th.md)

# AIHub

**複数の AI の回答をプロジェクトごとに整理し、並べて比較・検討する Android アプリです。**

Android 9+ · v1.0.1

[![APK をダウンロード](https://img.shields.io/badge/APK_%E3%83%80%E3%82%A6%E3%83%B3%E3%83%AD%E3%83%BC%E3%83%89-1.0.1-4845CB?style=for-the-badge&logo=android&logoColor=white)](https://github.com/WaraGe/AIHub/releases/download/v1.0.1/AIHub-1.0.1.apk)　[![最新リリース](https://img.shields.io/github/v/release/WaraGe/AIHub?style=for-the-badge&label=Latest&color=087B76)](https://github.com/WaraGe/AIHub/releases/latest)

</div>

## 主な機能

- **プロジェクトごとに整理** — プロジェクトごとにリクエスト・回答・指示を保存し、AI ごとに役割と協力の順序を指定します。
- **AI アプリへ送信** — リクエストをコピーして ChatGPT・Gemini・Claude・Codex などのアプリを開きます。インストール済みのアプリを直接接続できます。
- **共有で回答を集める** — 他のアプリで文字を選んで AIHub に共有すると、下書きに追加したり AI 回答として保存できます。
- **回答の比較** — 回答を並べ、すべての回答に共通する文は緑、異なる表現はオレンジで表示し、次の AI に検討を依頼できます。
- **保管と検索** — 統合検索、復元ポイント、テンプレート(組み込み 6 種・ユーザー編集)、テキスト書き出し。
- **便利な機能** — ホームウィジェット・クイック設定タイル、テーマとアイコン 6 種、アプリロック、設定バックアップ、アプリ内更新確認。

## 対応環境

| 項目 | 内容 |
| --- | --- |
| 端末 | Android 9 以上(アプリロックは端末の画面ロック設定が必要) |
| AI サービス | ChatGPT・Gemini・Claude・Codex の既定 URL + 自分で登録する HTTPS URL |
| 接続アプリ | Pickle・Meta Muse の既定接続 + インストール済みアプリを追加 |

<a id="start"></a>

## インストールと使い方

1. [Releases](https://github.com/WaraGe/AIHub/releases/latest) から最新 APK をダウンロードしてインストールします。
2. **作業**で AI を選び、役割を指定してリクエストを書きます。**AI 管理**で各サービスの接続アプリを確認します。
3. **リクエストをコピーして AI を開く**で対象アプリを選びます。共有できない場合は**リクエストのみコピー**して対象アプリに貼り付けます。
4. AI アプリの回答を共有して **AIHub → 回答を保存**を選ぶか、回答をコピーして AIHub の**回答入力**に貼り付けます。
5. **回答を並べて表示 → 比較 → 総合検討**で違いを確認し、次の AI に検討を依頼します。

## 更新履歴

[GitHub Releases](https://github.com/WaraGe/AIHub/releases) — バージョンごとの変更と過去の APK

<details>
<summary><b>権限について</b></summary>

| 権限 | 用途 |
| --- | --- |
| インターネット | 更新確認 (GitHub Releases API, HTTPS) |
| 生体認証 | アプリロック |

</details>

<details>
<summary><b>注意事項・データ管理</b></summary>

- AIHub は有料 AI API を呼びません。各サービスのアカウントと利用上限はそのサービスが管理します。他のアプリの会話を自動で読んだり送信したりしません。リクエストの送信と回答の取り込みは手動で行います。
- 下書き・指示・貼り付けた回答は端末内に保存されます。コピーしたリクエストは Android のクリップボードに残ることがあるため、パスワード・API キー・非公開の資料は入れないでください。
- **アプリロック** — 端末の画面ロック(PIN・パターン・パスワード)を設定してから **設定 → アプリロック**をオンにします。アプリが完全に隠れたり画面が再作成されたりすると認証が必要になり、画面キャプチャも防ぎます。保存ファイル自体は暗号化しません。
- **設定バックアップ** — テーマ・言語・フォント・作業タイプのみを含み、バックアップ JSON は暗号化されません。
- ウィジェットとクイック設定タイルは設定から追加します。アプリロック中は共有で受け取った文章もロック解除後に確認します。

</details>

<details>
<summary><b>トラブルシューティング</b></summary>

- **アプリがリクエストを受け取らない** — **AI 管理 → Pickle または Muse アプリ接続 → 接続確認**でパッケージ名とテキスト受信の登録状態を確認し、**テスト文**で経路を点検します。登録されていても特定のチャット画面が開くとは限りません。
- **共有メニューがない** — 文字を長押しして選択し、その他から AIHub を探すか、回答をコピーして**作業 → 貼り付け → 回答を保存**を使います。クリップボードはボタンを押したときだけ読みます。
- **回答が思った場所に入らない** — プレビューのアプリ名とパッケージを確認し、共有できない場合は**コピーして開く**を使います。文字とファイルの両方を受け取れるかは対象アプリで確認してください。

</details>

<details>
<summary><b>開発 · 自分でビルド</b></summary>

JDK 17、Gradle 8.9、Android SDK 35 でビルドします。

```bash
gradle :app:assembleRelease
apksigner verify --print-certs AIHub-1.0.1.apk
```

- パッケージ: `com.ukbuild.aihub` · バージョン 1.0.1 (versionCode 95)
- APK: [AIHub-1.0.1.apk](https://github.com/WaraGe/AIHub/releases/download/v1.0.1/AIHub-1.0.1.apk) · [SHA-256](https://github.com/WaraGe/AIHub/releases/download/v1.0.1/AIHub-1.0.1.apk.sha256)
- 別途署名した APK を `dist` に追加すると、Android 13・14・15 のインストール・実行チェックを経て GitHub Releases に公開します。署名用の秘密鍵はリポジトリに含まれません。

</details>
