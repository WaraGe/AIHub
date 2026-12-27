<p align="center">
  <img src="docs/hero.svg" alt="AIHub — One prompt. Your choice of AI." width="100%">
</p>

<h3 align="center">한 번 쓴 요청을 여러 AI와 함께 다듬으세요.</h3>

<p align="center">
  기존 구독으로 작업을 이어가는 Android 앱입니다.<br>
  AI마다 역할을 정하고, 답변을 비교하고, 다음 검토자에게 넘길 수 있습니다.
</p>
<p align="center">
  <a href="https://github.com/WaraGe/AIHub/releases/download/v0.2.1/AIHub-0.2.1.apk"><img alt="APK 다운로드" src="https://img.shields.io/badge/Download_APK-0.2.1-4845CB?style=for-the-badge&amp;logo=android&amp;logoColor=white"></a>
  <a href="https://github.com/WaraGe/AIHub/releases/latest"><img alt="최신 릴리스" src="https://img.shields.io/github/v/release/WaraGe/AIHub?style=for-the-badge&amp;label=Latest&amp;color=087B76"></a>
</p>
<p align="center">
  <a href="#start">처음 사용하기</a> · <a href="#looks">화면과 아이콘</a> · <a href="#privacy">데이터 관리</a> · <a href="#english">English</a>
</p>

<a id="start"></a>
## 처음 사용하기

Android 9 이상에서 [최신 릴리스](https://github.com/WaraGe/AIHub/releases/latest)의 APK를 설치하세요. 버전별 APK를 모두 설치할 필요는 없습니다.

> 0.1.0 디버그판은 서명이 다릅니다. 필요한 초안을 별도로 복사한 뒤 기존 앱을 삭제하세요. 삭제하면 기기에 저장된 앱 데이터도 지워집니다. 0.1.1부터는 같은 인증서로 서명합니다.

### 다른 앱에서 이어 쓰기

브라우저나 메신저에서 글을 선택한 뒤 **공유 → AIHub**를 누르세요. 미리보기에 표시된 프로젝트를 확인하고 **초안에 추가** 또는 **교체**를 선택하세요. 기존 글이 있었다면 **실행 취소**로 이전 초안을 복구할 수 있습니다.

- **요청만 복사**를 누르면 서비스 창을 열지 않고 역할과 지침이 포함된 요청을 복사합니다.
- **보관함 → 지침·초안·답변 내보내기**에서 현재 프로젝트를 일반 텍스트 파일로 저장할 수 있습니다. 계정과 설정은 포함되지 않습니다.

### 템플릿으로 시작하기

텍스트를 붙여넣고 **템플릿**을 누르세요. 핵심 요약, 사실 확인, 코드 검토, 비교와 추천, 문장 다듬기, 문제 해결 중 하나를 고르면 요청 문구를 미리 볼 수 있습니다. **앞에 넣기**는 원문을 그대로 둔 채 지시문을 덧붙입니다. AI 답변을 다음 요청의 출발점으로 쓰려면 **초안으로**를 누르세요.

### 예시로 시작하는 코드 검토

1. **AI 관리**에서 ChatGPT에는 구현, Claude에는 코드 검토 역할을 지정합니다.
2. **작업**에서 두 AI를 선택하고 요청을 입력합니다. 자주 쓰는 조합은 작업 유형별로 저장할 수 있습니다.
3. **요청 복사하고 AI 열기**로 첫 서비스를 선택합니다. 열린 서비스에서 내용을 확인하고 직접 붙여넣어 전송합니다.
4. 첫 답변을 **답변 비교**에 붙여넣습니다. **다음 AI 검토**를 누르면 원래 요청과 첫 답변을 함께 넘길 수 있습니다.

| 탭 | 할 수 있는 일 |
| --- | --- |
| 작업 | AI 선택, 작업 유형과 협업 방식 지정, PC 연결 앱으로 공유, 답변 비교 |
| AI 관리 | 역할 편집, HTTPS 서비스 등록, 작업 유형 추가 및 정리 |
| 보관함 | 프로젝트별 지침과 초안 관리, 즐겨찾기 복원, 선택적 복사 기록 |
| 설정 | 언어·테마·아이콘 선택, 위젯 설정, 설정 백업, 업데이트 확인 |

ChatGPT, Gemini, Claude, Codex는 기본 주소가 있습니다. Muse와 Pickle은 사용자가 웹 주소를 직접 입력해야 합니다. PC 공유에는 Android 공유 메뉴에 등록된 연결 앱이 필요합니다.

## Android 15에서 실행한 모습

| 태블릿 라이트 | 한국어 다크 | 설정 |
| :---: | :---: | :---: |
| ![작업 화면](docs/tablet.png) | ![한국어 다크 모드](docs/korean.png) | ![설정](docs/settings.png) |

[0.1.1에서 0.2.1로 업데이트한 뒤 실행한 에뮬레이터 테스트](https://github.com/WaraGe/AIHub/actions/runs/52125011063)

<a id="looks"></a>
## 화면과 아이콘

<img src="docs/icons.svg" width="100%" alt="오로라, 민트, 라일락, 코랄, 오션, 그래파이트">

기본 아이콘은 오로라입니다. 설정에서 색상을 고르면 런처가 아이콘을 새로 표시합니다. 일부 런처는 홈 화면 바로가기를 다시 추가해야 할 수 있습니다.

- **화면 모드**에서 시스템 자동, 라이트, 다크 중 하나를 고르세요. Android 12 이상은 하단바 흐림 효과를 지원합니다. 효과 줄이기도 가능합니다.
- **창 너비 760dp 이상**에서는 AI 선택과 요청 편집이 좌우로 나뉩니다.
- **위젯 · 빠른 실행**에서 실행할 AI를 선택하세요. 위젯은 설정에서, 타일은 Android 빠른 설정 편집에서 추가합니다.

<a id="privacy"></a>
## 데이터 관리

앱은 유료 AI API를 호출하지 않습니다. 각 서비스의 계정과 이용 한도는 해당 서비스에서 관리합니다. 요청 전송과 답변 가져오기는 사용자가 직접 합니다.

- 초안, 프로젝트 지침, 붙여넣은 답변은 앱 내부 저장소에 남습니다. 공유나 템플릿 적용 직전의 초안 한 개는 실행 취소용으로 기기에 저장되며 초안 삭제 시 함께 삭제됩니다. 복사 기록은 기본으로 꺼져 있습니다. 즐겨찾기와 기록은 프로젝트별로 각각 최근 20개까지 보관합니다.
- 복사한 요청은 Android 클립보드에 남을 수 있습니다. 비밀번호, API 키, 비공개 자료는 넣지 마세요.
- 설정 백업에는 테마, 언어, 글꼴, 작업 유형만 포함합니다. 백업 JSON은 암호화되지 않습니다.
- 업데이트 확인을 누르면 GitHub에 공개 릴리스 정보를 요청합니다. 설치 전 [릴리스의 SHA-256](https://github.com/WaraGe/AIHub/releases/latest)과 다운로드한 파일을 비교할 수 있습니다.

<details>
<summary>빌드 및 서명 검증</summary>

JDK 17, Gradle 8.9, Android SDK 35 환경에서 빌드합니다.

~~~sh
gradle :app:assembleRelease
apksigner verify --print-certs AIHub-0.2.1.apk
~~~

서명 인증서 SHA-256

~~~text
652c1c170f8e5c55fc3121a434527c974385e149442ff144015a817728bd411e
~~~

소스 변경 시 서명 전 APK를 빌드합니다. 별도로 서명한 APK가 dist에 추가되면 Android 15 설치·실행 테스트를 거쳐 인증서, 패키지 이름, 버전을 확인하고 GitHub Releases에 게시합니다. 개인키는 저장소에 포함하지 않습니다.

[빌드 및 기기 테스트](https://github.com/WaraGe/AIHub/actions) · [버전별 변경 내역](notes) · [참고 자료](docs/SOURCES.md)

</details>

<a id="english"></a>
## English

AIHub is an Android 9+ workspace for your existing AI subscriptions. Assign roles, save prompts by project, then copy a request into the service you choose. Paste replies back to compare them or request a second review. Share plain text to AIHub, preview it, and append it to your draft. Choose one of six prompt templates or turn an existing reply into a new draft. Export the current project as a text file from Library. AIHub does not call paid AI APIs or collect replies automatically.

[Get the latest APK](https://github.com/WaraGe/AIHub/releases/latest) · [Report an issue](https://github.com/WaraGe/AIHub/issues)
