<div align="center">

<img src="docs/hero.svg" alt="AIHub — One prompt. Your choice of AI." width="100%">

**한국어** | [English](docs/README.en.md) | [简体中文](docs/README.zh-CN.md) | [繁體中文](docs/README.zh-TW.md) | [日本語](docs/README.ja.md) | [ไทย](docs/README.th.md)

# AIHub

**여러 AI의 답변을 프로젝트별로 정리하고 나란히 비교·검토하는 Android 앱입니다.**

Android 9+ · v1.0.1

[![APK 다운로드](https://img.shields.io/badge/APK_%EB%8B%A4%EC%9A%B4%EB%A1%9C%EB%93%9C-1.0.1-4845CB?style=for-the-badge&logo=android&logoColor=white)](https://github.com/WaraGe/AIHub/releases/download/v1.0.1/AIHub-1.0.1.apk)　[![최신 릴리스](https://img.shields.io/github/v/release/WaraGe/AIHub?style=for-the-badge&label=Latest&color=087B76)](https://github.com/WaraGe/AIHub/releases/latest)

[화면](#looks) · [처음 사용하기](#start) · [주요 기능](#features) · [변경 이력](https://github.com/WaraGe/AIHub/releases)

</div>

AIHub는 요청과 답변을 프로젝트별로 정리하는 Android 앱입니다. AI마다 역할을 지정하고, 첫 답변을 다른 AI에 전달해 검토할 수 있습니다. AIHub가 유료 AI API를 호출하거나 요청을 자동으로 전송하지 않으며, 각 AI 앱에서 내용을 확인하고 직접 전송합니다.

<a id="looks"></a>

## 화면

<div align="center">

<table align="center">
  <tr>
    <td align="center"><img src="docs/tablet.png" width="220" alt="AIHub 태블릿 작업 화면"><br><sub>태블릿 · 작업 화면</sub></td>
    <td align="center"><img src="docs/korean.png" width="220" alt="AIHub 작업 화면 (한국어 다크)"><br><sub>작업 · 한국어 다크</sub></td>
    <td align="center"><img src="docs/reply.png" width="220" alt="AIHub 답변 비교와 답변 입력"><br><sub>답변 비교 · 답변 입력</sub></td>
  </tr>
  <tr>
    <td align="center"><img src="docs/search.png" width="220" alt="AIHub 보관함 통합 검색"><br><sub>보관함 · 통합 검색</sub></td>
    <td align="center"><img src="docs/handoff.png" width="220" alt="AIHub 서비스 선택"><br><sub>연결할 AI 앱 선택</sub></td>
    <td align="center"><img src="docs/settings.png" width="220" alt="AIHub 설정"><br><sub>설정</sub></td>
  </tr>
</table>

<sub>AIHub 1.0.1 · Android 15에서 실행한 화면 (연결 화면의 ‘00 Share Receiver’는 검증용 앱이며 배포 APK에 포함되지 않습니다)</sub>

<details>
<summary>영문 다크 화면 · 앱 아이콘 6종 보기</summary>

<table align="center">
  <tr>
    <td align="center"><img src="docs/dark.png" width="200" alt="AIHub 작업 화면 (영문 다크)"><br><sub>작업 화면 · 영문 다크</sub></td>
  </tr>
</table>

<img src="docs/icons.svg" width="100%" alt="AIHub 앱 아이콘 6종 — Aurora, Mint, Lilac, Coral, Ocean, Graphite">

<sub>앱 아이콘 6종 — Aurora · Mint · Lilac · Coral · Ocean · Graphite</sub>

</details>

</div>

<a id="features"></a>

## 주요 기능

| 기능 | 설명 |
| --- | --- |
| **프로젝트별 정리** | 프로젝트마다 요청·답변·지침을 저장하고, AI별 역할과 협업 순서를 지정합니다. 입력을 멈추면 0.6초 뒤 초안을 자동 저장합니다. |
| **AI 앱으로 전달** | 요청을 복사해 ChatGPT·Gemini·Claude·Codex 등 원하는 AI 앱을 엽니다. Pickle·Meta Muse는 기본 연결 대상이며 설치된 앱을 직접 연결할 수 있습니다. |
| **공유로 답변 모으기** | 다른 앱에서 글을 선택해 AIHub로 공유하면 초안에 추가하거나 AI 답변으로 저장합니다. 복사한 답변은 **답변 입력**에 붙여넣습니다. |
| **답변 비교** | 답변을 나란히 놓고 모든 답변에 공통인 문장은 초록, 다른 표현은 주황으로 표시하며 다음 AI에 검토를 요청합니다. |
| **보관과 검색** | 통합 검색(최대 100건), 복원 지점(최근 10개), 템플릿(기본 6종·사용자 편집 최대 30개), 텍스트·파일 내보내기(UTF-8, 5만 자까지 가져오기). |
| **편의 기능** | 홈 위젯·빠른 설정 타일, 라이트·다크 테마와 앱 아이콘 6종, 앱 잠금, 화면 캡처 차단, 설정 백업, 인앱 업데이트 확인. |

## 지원 환경

| 항목 | 내용 |
| --- | --- |
| 기기 | Android 9 이상 (앱 잠금은 Android 11 이상 + 기기 화면 잠금 설정 필요) |
| AI 서비스 | ChatGPT, Gemini, Claude, Codex 기본 주소 + 직접 등록하는 HTTPS 주소 |
| 연결 앱 | Pickle, Meta Muse 기본 연결 + 설치된 앱 직접 추가 |
| 저장 | 기기 안에만 저장. 계정·서버 없음 |

<a id="start"></a>

## 설치 및 사용법

1. [Releases](https://github.com/WaraGe/AIHub/releases/latest)에서 최신 APK를 받아 설치합니다. 버전별 APK를 모두 설치할 필요는 없으며, 기존 설치자는 앱을 삭제하지 않고 업데이트합니다.
2. **작업**에서 AI를 고르고 역할을 지정한 뒤 요청을 씁니다. **AI 관리**에서 각 서비스에 연결할 앱을 확인하세요.
3. **요청 복사하고 AI 열기**에서 대상 앱을 선택합니다. 공유가 되지 않으면 **요청만 복사**한 뒤 해당 앱에 붙여넣습니다.
4. AI 앱의 답변을 공유해 **AIHub → 답변 저장**을 고르거나, 답변을 복사해 AIHub의 **답변 입력**에 붙여넣습니다.
5. **답변 나란히 보기 → 비교 → 종합 검토**로 차이를 확인하고 다음 AI에 검토를 요청합니다.

<details>
<summary><b>Pickle·Meta Muse 연결과 공유로 답변 모으기</b></summary>

- **기본 연결 앱** — Pickle과 Meta Muse는 기본 앱 연결 대상입니다. 기존에 웹 주소를 등록했다면 **AI 관리 → 앱 연결 → 공식 앱으로 연결**로 바꾸세요. 다른 앱도 **설치된 앱 추가**에서 직접 연결할 수 있습니다.
- **요청 전달** — 미리보기에 표시된 앱 이름과 패키지를 확인하세요. **앱에 공유**는 Android에서 일반 텍스트를 받을 수 있다고 표시한 앱에만 나타납니다. 공유 화면이 원하는 입력창으로 연결되지 않으면 **복사 후 열기**를 사용하세요.
- **답변 저장** — AI 앱에서 답변 텍스트를 공유할 수 있으면 **AIHub → 답변 저장 등 → AI 답변으로 저장**을 고르고 출처와 프로젝트를 확인합니다. 공유 기능이 없다면 답변을 복사해 **작업 → 붙여넣기 → 답변 저장 등**으로 저장하세요. 버튼을 누를 때만 클립보드를 읽습니다.
- **다른 앱에서 이어 쓰기** — 브라우저나 메신저에서 글을 선택한 뒤 **공유 → AIHub**를 누르면 미리보기의 프로젝트를 확인하고 **초안에 추가** 또는 **초안 교체**를 고릅니다. 기존 글이 있었다면 **실행 취소**로 되돌릴 수 있습니다.
- **답변 비교** — 두 개 이상의 답변을 붙여넣고 **답변 나란히 보기 → 비교 → 종합 검토**를 선택합니다. 공백을 정리한 뒤 모든 답변에 등장하는 문장은 초록, 나머지는 주황으로 표시하며, 색은 문구 일치 여부만 나타냅니다. 검토 요청은 내용을 확인한 뒤 직접 전달합니다.

</details>

<details>
<summary><b>검색 · 복원 · 템플릿 · 내보내기</b></summary>

| 하고 싶은 일 | 사용 방법 |
| --- | --- |
| 어디에 썼는지 모르는 문장 찾기 | **보관함 → 통합 검색 → 전체 검색** 또는 현재 프로젝트. 결과를 열거나 현재 초안에 추가합니다. |
| 편집 전 상태 남기기 | **보관함 → 복원 지점 → 현재 초안과 답변 저장**. 최근 10개까지 유지하며 복원 전에 유지할 답변은 따로 저장하세요. |
| 반복 요청의 일부만 바꾸기 | **작업 → 템플릿 → 내 템플릿 → 템플릿 만들기**. 예: `{{대상}}에게 {{말투}}로 설명해 줘. {{draft}}` (템플릿당 입력란 8개, 기기당 30개) |
| 프로젝트를 목록에서 숨기기 | **보관함 → 이 프로젝트 숨기기**. 잠금 기능은 아닙니다. |
| 백업하고 옮기기 | **보관함 → 지침·초안·답변 내보내기**(일반 텍스트) · **설정 → 백업 및 복원**(테마·언어·글꼴·작업 유형) |

</details>

<details>
<summary><b>앱 잠금과 화면 보호</b></summary>

- **앱 잠금** — 기기 화면 잠금(PIN·패턴·비밀번호)을 설정한 뒤 **설정 → 앱 잠금**을 켭니다. 앱이 완전히 가려지거나 화면이 다시 만들어지면 인증이 필요하며 화면 캡처를 막습니다. 저장 파일 자체를 암호화하지는 않습니다.
- **개인정보 설정** — 최근 앱 미리보기 숨김(Android 13 이상), 캡처 차단, AIHub가 복사한 클립보드 항목 지우기를 설정에서 선택할 수 있습니다. 클립보드 지우기는 앱을 열고 직접 실행하며 자동 삭제는 보장하지 않습니다.
- **설정 백업** — 테마·언어·글꼴·작업 유형만 포함하며 백업 JSON은 암호화되지 않습니다.
- 위젯·빠른 설정 타일은 설정에서 추가합니다. 앱 잠금 중에는 공유로 받은 글도 잠금을 푼 뒤 확인합니다.

</details>

## 자주 묻는 질문

<details>
<summary><b>앱이 요청을 받지 않을 때</b></summary>

**AI 관리 → Pickle 또는 Muse 앱 연결 → 연결 확인**에서 패키지 이름과 텍스트 수신 등록 상태를 확인하고 **테스트 문장**으로 전달 경로를 점검하세요. 수신 등록은 특정 채팅창이 열린다는 보장이 아닙니다.

</details>

<details>
<summary><b>공유 메뉴가 없을 때</b></summary>

글자를 길게 선택해 더보기에서 AIHub를 찾거나, 답변을 복사해 **작업 → 붙여넣기 → 답변 저장 등**으로 저장하세요. 버튼을 누를 때만 클립보드를 읽습니다.

</details>

<details>
<summary><b>답변이 원하는 곳에 들어가지 않을 때</b></summary>

미리보기의 앱 이름과 패키지를 확인하고, 공유가 안 되면 **복사 후 열기**를 사용하세요. 대상 앱이 글과 파일을 모두 받는지는 그 앱에서 확인해야 합니다.

</details>

<details>
<summary><b>업데이트는 어떻게 하나요?</b></summary>

**설정 → 업데이트 확인**에서 버전과 변경 사항을 볼 수 있습니다. GitHub가 제공한 SHA-256과 공식 APK 주소가 있으면 브라우저로 다운로드하니 설치 전 해시를 직접 비교하세요. 기존 설치자는 삭제 없이 업데이트할 수 있습니다.

</details>

## 권한 안내

| 권한 | 용도 |
| --- | --- |
| 인터넷 | 업데이트 확인 (GitHub Releases API, HTTPS) |
| 생체 인식 | 앱 잠금 |

<details>
<summary><b>주의사항 · 데이터 관리</b></summary>

- 유료 AI API를 호출하지 않으며, 각 서비스의 계정과 이용 한도는 해당 서비스에서 관리합니다. AIHub가 상대 앱의 대화를 자동으로 읽거나 전송하지 않습니다. 요청 전송과 답변 가져오기는 직접 합니다.
- 초안·지침·붙여넣은 답변은 기기 안에 저장됩니다. 복사한 요청은 Android 클립보드에 남을 수 있으니 비밀번호·API 키·비공개 자료는 넣지 마세요.
- 임시 작업은 앱을 종료하면 사라질 수 있고, 외부 앱과 클립보드의 사본은 별도로 남을 수 있습니다.
- 프로젝트별 AI 선택·역할·협업 방식·작업 유형은 프로젝트마다 따로 저장되고, 서비스 주소·연결 앱·작업 유형 목록·템플릿은 공통으로 사용합니다.

</details>

## 변경 이력

[GitHub Releases](https://github.com/WaraGe/AIHub/releases) — 버전별 변경 사항과 이전 APK · [notes/1.0.1.md](notes/1.0.1.md) · [개발 계획](docs/ROADMAP.md)

- 패키지: `com.ukbuild.aihub` · 버전 1.0.1 (versionCode 95)
- APK: [AIHub-1.0.1.apk](https://github.com/WaraGe/AIHub/releases/download/v1.0.1/AIHub-1.0.1.apk) · [SHA-256](https://github.com/WaraGe/AIHub/releases/download/v1.0.1/AIHub-1.0.1.apk.sha256)
- 서명 전 APK를 빌드하고 별도로 서명한 APK가 `dist`에 추가되면 Android 13·14·15 설치·실행 검사를 거쳐 GitHub Releases에 게시합니다. 개인 키는 저장소에 포함하지 않습니다.

<details>
<summary><b>개발 · 직접 빌드</b></summary>

JDK 17, Gradle 8.9, Android SDK 35 환경에서 빌드합니다.

```bash
gradle :app:assembleRelease
apksigner verify --print-certs AIHub-1.0.1.apk
```

</details>
