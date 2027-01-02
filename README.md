<div align="center">

<p align="center">
  <img src="docs/hero.svg" alt="AIHub — One prompt. Your choice of AI." width="100%">
</p>

**한국어** | [English](docs/README.en.md) | [简体中文](docs/README.zh-CN.md) | [繁體中文](docs/README.zh-TW.md) | [日本語](docs/README.ja.md) | [ไทย](docs/README.th.md)

# AIHub

**여러 AI의 답변을 프로젝트별로 정리하고 나란히 비교·검토하는 Android 앱입니다.**

Android 9+ · v1.0.1

[![APK 다운로드](https://img.shields.io/badge/APK_%EB%8B%A4%EC%9A%B4%EB%A1%9C%EB%93%9C-1.0.1-4845CB?style=for-the-badge&logo=android&logoColor=white)](https://github.com/WaraGe/AIHub/releases/download/v1.0.1/AIHub-1.0.1.apk)　[![최신 릴리스](https://img.shields.io/github/v/release/WaraGe/AIHub?style=for-the-badge&label=Latest&color=087B76)](https://github.com/WaraGe/AIHub/releases/latest)

</div>

## 주요 기능

- **프로젝트별 정리** — 프로젝트마다 요청·답변·지침을 저장하고, AI별 역할과 협업 순서를 지정합니다.
- **AI 앱으로 전달** — 요청을 복사해 ChatGPT·Gemini·Claude·Codex 등 원하는 AI 앱을 엽니다. 설치된 앱을 직접 연결할 수 있습니다.
- **공유로 답변 모으기** — 다른 앱에서 글을 선택해 AIHub로 공유하면 초안에 추가하거나 AI 답변으로 저장합니다.
- **답변 비교** — 답변을 나란히 놓고 모든 답변에 공통인 문장은 초록, 다른 표현은 주황으로 표시하며 다음 AI에 검토를 요청합니다.
- **보관과 검색** — 통합 검색, 복원 지점, 템플릿(기본 6종·사용자 편집), 텍스트 내보내기를 지원합니다.
- **편의 기능** — 홈 위젯·빠른 설정 타일, 테마와 아이콘 6종, 앱 잠금, 설정 백업, 인앱 업데이트 확인.

## 지원 환경

| 항목 | 내용 |
| --- | --- |
| 기기 | Android 9 이상 (앱 잠금은 기기 화면 잠금 설정 필요) |
| AI 서비스 | ChatGPT, Gemini, Claude, Codex 기본 주소 + 직접 등록하는 HTTPS 주소 |
| 연결 앱 | Pickle, Meta Muse 기본 연결 + 설치된 앱 직접 추가 |

<a id="start"></a>

## 설치 및 사용법

1. [Releases](https://github.com/WaraGe/AIHub/releases/latest)에서 최신 APK를 받아 설치합니다.
2. **작업**에서 AI를 고르고 역할을 지정한 뒤 요청을 씁니다. **AI 관리**에서 각 서비스에 연결할 앱을 확인하세요.
3. **요청 복사하고 AI 열기**에서 대상 앱을 선택합니다. 공유가 되지 않으면 **요청만 복사**한 뒤 해당 앱에 붙여넣습니다.
4. AI 앱의 답변을 공유해 **AIHub → 답변 저장**을 고르거나, 답변을 복사해 AIHub의 **답변 입력**에 붙여넣습니다.
5. **답변 나란히 보기 → 비교 → 종합 검토**로 차이를 확인하고 다음 AI에 검토를 요청합니다.

## 변경 이력

[GitHub Releases](https://github.com/WaraGe/AIHub/releases) — 버전별 변경 사항과 이전 APK

<details>
<summary><b>권한 안내</b></summary>

| 권한 | 용도 |
| --- | --- |
| 인터넷 | 업데이트 확인 (GitHub Releases API, HTTPS) |
| 생체 인식 | 앱 잠금 |

</details>

<details>
<summary><b>주의사항 · 데이터 관리</b></summary>

- 유료 AI API를 호출하지 않으며, 각 서비스의 계정과 이용 한도는 해당 서비스에서 관리합니다. AIHub가 상대 앱의 대화를 자동으로 읽거나 전송하지 않습니다. 요청 전송과 답변 가져오기는 직접 합니다.
- 초안·지침·붙여넣은 답변은 기기 안에 저장됩니다. 복사한 요청은 Android 클립보드에 남을 수 있으니 비밀번호·API 키·비공개 자료는 넣지 마세요.
- **앱 잠금** — 기기 화면 잠금(PIN·패턴·비밀번호)을 설정한 뒤 **설정 → 앱 잠금**을 켭니다. 앱이 완전히 가려지거나 화면이 다시 만들어지면 인증이 필요하며 화면 캡처를 막습니다. 저장 파일 자체를 암호화하지는 않습니다.
- **설정 백업** — 테마·언어·글꼴·작업 유형만 포함하며 백업 JSON은 암호화되지 않습니다.
- 위젯·빠른 설정 타일은 설정에서 추가합니다. 앱 잠금 중에는 공유로 받은 글도 잠금을 푼 뒤 확인합니다.

</details>

<details>
<summary><b>문제 해결</b></summary>

- **앱이 요청을 받지 않을 때** — **AI 관리 → Pickle 또는 Muse 앱 연결 → 연결 확인**에서 패키지 이름과 텍스트 수신 등록 상태를 확인하고 **테스트 문장**으로 전달 경로를 점검하세요. 수신 등록은 특정 채팅창이 열린다는 보장이 아닙니다.
- **공유 메뉴가 없을 때** — 글자를 길게 선택해 더보기에서 AIHub를 찾거나, 답변을 복사해 **작업 → 붙여넣기 → 답변 저장 등**으로 저장하세요. 버튼을 누를 때만 클립보드를 읽습니다.
- **답변이 원하는 곳에 들어가지 않을 때** — 미리보기의 앱 이름과 패키지를 확인하고, 공유가 안 되면 **복사 후 열기**를 사용하세요. 대상 앱이 글과 파일을 모두 받는지는 그 앱에서 확인해야 합니다.

</details>

<details>
<summary><b>개발 · 직접 빌드</b></summary>

JDK 17, Gradle 8.9, Android SDK 35 환경에서 빌드합니다.

```bash
gradle :app:assembleRelease
apksigner verify --print-certs AIHub-1.0.1.apk
```

- 패키지: `com.ukbuild.aihub` · 버전 1.0.1 (versionCode 95)
- APK: [AIHub-1.0.1.apk](https://github.com/WaraGe/AIHub/releases/download/v1.0.1/AIHub-1.0.1.apk) · [SHA-256](https://github.com/WaraGe/AIHub/releases/download/v1.0.1/AIHub-1.0.1.apk.sha256)
- 서명 전 APK를 빌드하고 별도로 서명한 APK가 `dist`에 추가되면 Android 13·14·15 설치·실행 검사를 거쳐 GitHub Releases에 게시합니다. 개인 키는 저장소에 포함하지 않습니다.

</details>
