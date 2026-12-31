<div align="center">

<p align="center">
  <img src="docs/hero.svg" alt="AIHub — One prompt. Your choice of AI." width="100%">
</p>

<h3 align="center">여러 AI의 답변을 한 프로젝트에서 비교하세요.</h3>

**1.0.0 정식판** · 화면을 돌려도 편집 중인 AI별 보충 초안과 프로젝트 요약이 유지됩니다. 앱 검색어가 초안에 섞이던 문제도 수정했습니다. [변경 기록](notes/1.0.0.md) · [개발 계획](docs/ROADMAP.md)

**한국어** · [English](README.en.md)

<p align="center">
  AIHub는 요청과 답변을 프로젝트별로 정리하는 Android 앱입니다.<br>
  AI마다 역할을 지정하고, 첫 답변을 다른 AI에 전달해 검토할 수 있습니다.
</p>
<p align="center">
  <a href="https://github.com/WaraGe/AIHub/releases/download/v1.0.0/AIHub-1.0.0.apk"><img alt="APK 다운로드" src="https://img.shields.io/badge/Download_APK-1.0.0-4845CB?style=for-the-badge&amp;logo=android&amp;logoColor=white"></a>
  <a href="https://github.com/WaraGe/AIHub/releases/latest"><img alt="최신 릴리스" src="https://img.shields.io/github/v/release/WaraGe/AIHub?style=for-the-badge&amp;label=Latest&amp;color=087B76"></a>
</p>
<p align="center">
  <a href="#start">처음 사용하기</a> · <a href="#looks">화면과 아이콘</a> · <a href="#privacy">데이터 관리</a> · <a href="#english">English</a>
</p>

<a id="start"></a>
## 여러 AI와 작업하기

1. **작업 → AI 협업 순서**에서 프로젝트별 순서를 저장하세요. 같은 요청을 전달하거나 앞선 답변을 모아 다음 AI에 넘길 수 있어요. 각 앱에서 내용을 확인하고 직접 전송합니다.
2. **답변 나란히 보기**에서 공백을 정리한 뒤 모든 답변에 등장하는 문장은 초록, 나머지는 주황으로 표시합니다. 색은 문구 일치 여부만 나타냅니다.
3. **보관함 → 프로젝트 요약**은 기본으로 제외됩니다. 편집 후 다시 포함을 선택해야 해요. **복원 지점 → 저장 후 복원**으로 현재 작업을 먼저 보관할 수 있습니다. 최근 10개까지 유지합니다.

   **[복원 지점과 공유](notes/0.8.5.md)** · 새 복원 지점에는 답변별 판단과 이유가 기기에 저장됩니다. 채택한 답변을 공유하면 채택 이유도 포함되므로 전송 전 미리보기에서 확인하세요.
4. **PC 또는 다른 앱에 공유**에서 같은 형식의 문서 또는 이미지 묶음을 최대 8개까지 첨부할 수 있습니다. 파일을 길게 눌러 선택하고 개수를 확인하세요. 파일과 글을 모두 받는지는 대상 앱에서 확인하세요. 설정의 분할 화면은 기기가 지원하는 경우에 적용됩니다.

**공유 복귀**　공유한 글은 미리보기 1개와 추가 4개까지 메모리에 대기합니다. 앱을 잠근 상태에서도 인증 후 순서대로 확인할 수 있습니다. 답변을 저장할 때는 프로젝트와 AI를 확인하세요. 보충 초안은 연결 대상을 변경하면 다시 포함 승인을 받아야 합니다.

**앱 잠금**　Android 11 이상에서 기기 화면 잠금을 설정한 다음 설정 → 앱 잠금을 켜세요. 앱이 완전히 가려지거나 화면이 다시 만들어지면 인증이 필요합니다. 앱 잠금은 캡처와 미리보기를 차단하며 저장 파일을 암호화하지 않습니다. Android 13·14·15 가상 기기에서 PIN 인증과 취소를 확인했습니다. 실제 생체 센서는 별도 확인이 필요합니다.

**개인정보**　임시 작업은 앱을 종료하면 사라질 수 있습니다. 외부 앱과 클립보드의 사본은 별도로 남을 수 있어요. 설정에서 최근 앱 미리보기 숨김, 캡처 차단 또는 AIHub가 복사한 현재 항목 지우기를 선택할 수 있습니다. 최근 앱 미리보기 숨김은 Android 13 이상에서 지원합니다. 클립보드 지우기는 앱을 열고 직접 실행하며, 소유권을 확인할 수 없으면 건너뜁니다. 자동 삭제는 보장하지 않습니다.

### 앱 연결과 답변 정리

- 설치된 앱 선택에서 이름이나 패키지명으로 검색하세요. ‘텍스트 공유 지원 앱만’을 끄면 복사 후 열기로 연결할 앱도 찾을 수 있습니다. 피클과 Muse의 실제 수신 여부는 앱 버전에 따라 직접 확인하세요.
- 보관함에서 UTF-8 파일을 5만 자까지 미리 보고 가져올 수 있습니다. 나눠 받은 답변은 기존 답변에 이어 붙이세요.
- 답변 비교에서 검토 기준을 직접 정하거나 제목을 번호로 바꿀 수 있습니다. 본문 속 이름은 그대로 남습니다.

**설정 → 업데이트 확인**에서 버전과 변경 사항을 확인할 수 있어요. GitHub가 제공한 SHA-256과 해당 버전의 공식 APK 주소가 있으면 브라우저로 다운로드할 수 있습니다. 설치 전 해시를 직접 비교하세요.

분할 화면 크기를 바꾸면 공유 미리보기와 파일 선택 중인 요청을 메모리에서 이어받습니다. 프로세스가 종료되면 사라집니다.

## 처음 사용하기

Android 9 이상에서 [최신 릴리스](https://github.com/WaraGe/AIHub/releases/latest)의 APK를 설치하세요. 버전별 APK를 모두 설치할 필요는 없습니다.

> 0.1.0 디버그판은 서명이 다릅니다. 필요한 초안을 별도로 복사한 뒤 기존 앱을 삭제하세요. 삭제하면 기기에 저장된 앱 데이터도 지워집니다. 0.1.1부터는 같은 인증서로 서명합니다.

### 피클과 Meta Muse를 같은 프로젝트에서 사용하기

[피클](https://play.google.com/store/apps/details?id=com.pickle.client)과 [Meta Muse](https://play.google.com/store/apps/details?id=com.facebook.aura)는 기본 앱 연결 대상입니다. 기존에 웹 주소를 등록했다면 **AI 관리 → 앱 연결 → 공식 앱으로 연결**로 바꾸세요. 다른 앱도 **설치된 앱 추가**에서 직접 연결할 수 있습니다.

<div align="left">

1. 작업에서 원하는 AI를 선택하고 요청을 작성하세요. **요청 복사하고 AI 열기**에서 대상 앱을 고릅니다.
2. 미리보기에 표시된 앱 이름과 패키지를 확인하세요. **앱에 공유**는 Android에서 일반 텍스트를 받을 수 있다고 표시한 앱에만 나타납니다. 공유 화면이 원하는 입력창으로 연결되지 않으면 **복사 후 열기**를 사용하세요.
3. 앱에서 답변 텍스트를 공유할 수 있다면 **AIHub → 답변 저장 등 → AI 답변으로 저장**을 고릅니다. 출처와 프로젝트를 확인하고 저장하세요. 공유 기능이 없다면 답변을 복사하고 AIHub의 **답변 입력**에 붙여넣으세요.
4. 답변을 모아서 비교하거나 다음 검토자에게 전달하세요.

</div>

AIHub가 상대 앱의 대화 내용을 자동으로 읽거나 전송하지 않습니다. 연결 앱 목록은 기기 안에서만 사용합니다. Android 13·14·15 에뮬레이터에서 Pickle 항목에 별도 테스트 앱을 연결해 실행, 텍스트 수신, 응답 공유 및 저장을 확인했습니다. 실제 피클·Muse 앱 자체는 테스트하지 않았습니다. 실제 서비스의 공유 지원은 버전과 기기에 따라 다릅니다.

### 앱이 요청을 받지 않을 때

**AI 관리 → Pickle 또는 Muse 앱 연결 → 연결 확인**에서 패키지 이름과 텍스트 수신 등록 상태를 확인하세요. **테스트 문장**을 선택하면 실제 프로젝트 내용을 쓰지 않고 전달 경로를 확인할 수 있습니다. 수신 등록은 앱에서 특정 채팅창이 열린다는 보장이 아닙니다.

<div align="left">

- 공유 메뉴가 없다면 글자를 길게 선택한 뒤 더보기에서 AIHub를 찾으세요. 텍스트 처리 메뉴를 지원하는 앱에서 사용할 수 있습니다.
- 답변을 복사한 경우 **작업 → 붙여넣기 → 답변 저장 등 → AI 답변으로 저장**을 선택하세요. 버튼을 누를 때만 클립보드를 읽습니다.
- 같은 프로젝트에서 30분 이내에 요청한 마지막 AI를 출처 목록 맨 위에 표시합니다. 앱이 다시 시작되면 표시가 초기화됩니다. 실제 출처는 직접 확인하세요.

</div>

### 프로젝트별 설정과 자동 저장

기존 프로젝트는 0.2.5로 처음 업데이트할 때 이전 공통 설정을 복사합니다. 그 뒤로는 AI 선택, 역할, 협업 방식, 현재 작업 유형과 자동 선택 규칙이 프로젝트마다 따로 저장됩니다. 서비스 주소, 연결 앱, 작업 유형 목록과 템플릿은 계속 공통으로 사용합니다.

- 입력을 멈추면 0.6초 뒤 초안을 저장합니다. 저장 직전에 앱을 강제 종료하면 마지막 입력은 남지 않을 수 있습니다.
- **보관함 → 이 프로젝트 숨기기**로 목록과 통합 검색에서 제외할 수 있습니다. **숨긴 프로젝트**에서 선택하면 복원됩니다. 기본 프로젝트는 숨길 수 없습니다. 숨기기는 잠금 기능이 아닙니다.

### 검색·복원·비교

| 하고 싶은 일 | 사용 방법 |
| --- | --- |
| 어디에 썼는지 모르는 문장 찾기 | 보관함 → 통합 검색 → 전체 검색 또는 현재 프로젝트. 결과를 열거나 현재 초안에 추가하세요. |
| 편집 전 상태 남기기 | 보관함 → 복원 지점 → 현재 초안과 답변 저장. 복원 전에 유지할 답변은 따로 저장하세요. |
| 반복 요청의 일부만 바꾸기 | 작업 → 템플릿 → 내 템플릿 → 템플릿 만들기. 예를 들어 **{{대상}}에게 {{말투}}로 설명해 줘. {{draft}}** 를 저장하세요. |
| 서로 다른 답변을 함께 검토하기 | 답변 비교에 두 개 이상 붙여넣고 답변 나란히 보기 → 비교 → 종합 검토를 선택하세요. 검토 요청은 내용을 확인한 뒤 직접 전달합니다. |

사용자 템플릿은 기기당 30개, 입력란은 템플릿당 8개까지입니다. 같은 이름의 입력란은 한 번만 채웁니다. {{draft}}를 생략하면 원문을 끝에 붙입니다. 검색 결과는 최대 100건이며 AIHub에 저장한 내용만 대상으로 합니다.

### 다른 앱에서 이어 쓰기

브라우저나 메신저에서 글을 선택한 뒤 **공유 → AIHub**를 누르세요. 미리보기에 표시된 프로젝트를 확인하고 **초안에 추가** 또는 **답변 저장 등 → 초안 교체**를 선택하세요. 기존 글이 있었다면 **실행 취소**로 이전 초안을 복구할 수 있습니다.

<div align="left">

- **요청만 복사**를 누르면 서비스 창을 열지 않고 역할과 지침이 포함된 요청을 복사합니다.
- **보관함 → 지침·초안·답변 내보내기**에서 현재 프로젝트를 일반 텍스트 파일로 저장할 수 있습니다. 계정과 설정은 포함되지 않습니다.

</div>

### 템플릿으로 시작하기

텍스트를 붙여넣고 **템플릿**을 누르세요. 핵심 요약, 사실 확인, 코드 검토, 비교와 추천, 문장 다듬기, 문제 해결 중 하나를 고르면 요청 문구를 미리 볼 수 있습니다. **앞에 넣기**는 원문을 그대로 둔 채 지시문을 덧붙입니다. AI 답변을 다음 요청의 출발점으로 쓰려면 **초안으로**를 누르세요.

### 코드 검토 예시

**AI 관리**에서 ChatGPT에 구현을, Claude에 코드 검토를 맡깁니다. ChatGPT의 답변을 **답변 비교**에 붙여넣고 **다음 AI 검토**를 누르면 원래 요청과 코드를 함께 전달할 수 있습니다.

| 탭 | 할 수 있는 일 |
| --- | --- |
| 작업 | AI 선택, 작업 유형과 협업 방식 지정, PC 연결 앱으로 공유, 답변 비교 |
| AI 관리 | 역할 편집, HTTPS 서비스 등록, 작업 유형 추가 및 정리 |
| 보관함 | 프로젝트별 지침과 초안 관리, 즐겨찾기 복원, 선택적 복사 기록 |
| 설정 | 언어·테마·아이콘 선택, 위젯 설정, 설정 백업, 업데이트 확인 |

ChatGPT, Gemini, Claude, Codex는 기본 웹 주소가 있습니다. AI 관리에서 각 서비스에 설치된 앱을 연결할 수 있습니다. PC 공유에는 Android 공유 메뉴에 등록된 연결 앱이 필요합니다.

## Android 15에서 실행한 모습

| 태블릿 라이트 | 한국어 다크 | 설정 |
| :---: | :---: | :---: |
| ![작업 화면](docs/tablet.png) | ![한국어 다크 모드](docs/korean.png) | ![설정](docs/settings.png) |

| 통합 검색 | 연결 대상 확인 | 답변 저장 결과 |
| :---: | :---: | :---: |
| ![검색](docs/search.png) | ![테스트 앱 선택](docs/handoff.png) | ![테스트 응답](docs/reply.png) |

위 화면의 00 Share Receiver는 에뮬레이터 전용 수신 앱입니다. 배포 APK에는 포함되지 않습니다.

[Android 13·14·15 설치 및 프로젝트 전환 테스트](https://github.com/WaraGe/AIHub/actions/runs/52937569413)

<a id="looks"></a>
## 화면과 아이콘

<img src="docs/icons.svg" width="100%" alt="오로라, 민트, 라일락, 코랄, 오션, 그래파이트">

기본 아이콘은 오로라입니다. 설정에서 색상을 고르면 런처가 아이콘을 새로 표시합니다. 일부 런처는 홈 화면 바로가기를 다시 추가해야 할 수 있습니다.

<div align="left">

- **화면 모드**에서 시스템 자동, 라이트, 다크 중 하나를 고르세요. Android 12 이상은 하단바 흐림 효과를 지원합니다. 효과 줄이기도 가능합니다.
- **창 너비 760dp 이상**에서는 AI 선택과 요청 편집이 좌우로 나뉩니다.
- **위젯 · 빠른 실행**에서 실행할 AI를 선택하세요. 위젯은 설정에서, 타일은 Android 빠른 설정 편집에서 추가합니다.

</div>

<a id="privacy"></a>
## 데이터 관리

앱은 유료 AI API를 호출하지 않습니다. 각 서비스의 계정과 이용 한도는 해당 서비스에서 관리합니다. 요청 전송과 답변 가져오기는 사용자가 직접 합니다.

<div align="left">

- 초안, 프로젝트 지침, 붙여넣은 답변은 앱 내부 저장소에 남습니다. 공유나 템플릿 적용 직전의 초안 한 개는 실행 취소용으로 기기에 저장되며 초안 삭제 시 함께 삭제됩니다. 복사 기록은 기본으로 꺼져 있습니다. 즐겨찾기와 기록은 프로젝트별로 각각 최근 20개까지 보관합니다. 복원 지점은 프로젝트마다 최근 10개를 보관하며 지점별로 초안과 AI 구성, 답변을 포함해 최대 25만 자입니다. 초안을 삭제해도 별도 저장한 복원 지점은 남습니다.
- 복사한 요청은 Android 클립보드에 남을 수 있습니다. 비밀번호, API 키, 비공개 자료는 넣지 마세요.
- 설정 백업에는 테마, 언어, 글꼴, 작업 유형만 포함합니다. 백업 JSON은 암호화되지 않습니다.
- 업데이트 확인을 누르면 GitHub에 공개 릴리스 정보를 요청합니다. 설치 전 [릴리스의 SHA-256](https://github.com/WaraGe/AIHub/releases/latest)과 다운로드한 파일을 비교할 수 있습니다.

</div>

<details>
<summary>빌드 및 서명 검증</summary>

JDK 17, Gradle 8.9, Android SDK 35 환경에서 빌드합니다.

<div align="left">

~~~sh
gradle :app:assembleRelease
apksigner verify --print-certs AIHub-1.0.0.apk
~~~

</div>

AIHub-1.0.0.apk SHA-256

`43cffb3dcc64fd6d72a5af1e4143b46cb56ca3a259baff5252cca43201739a95`

서명 인증서 SHA-256

<div align="left">

~~~text
652c1c170f8e5c55fc3121a434527c974385e149442ff144015a817728bd411e
~~~

</div>

소스 변경 시 서명 전 APK를 빌드합니다. 별도로 서명한 APK가 dist에 추가되면 Android 13·14·15 설치·실행 테스트를 거쳐 인증서, 패키지 이름, 버전을 확인하고 GitHub Releases에 게시합니다. 개인키는 저장소에 포함하지 않습니다.

[빌드 및 기기 테스트](https://github.com/WaraGe/AIHub/actions) · [버전별 변경 내역](notes) · [참고 자료](docs/SOURCES.md)

</details>

<details>
<summary>기능 설계에 참고한 사용자 의견</summary>

<div align="left">

- [ChatGPT 프로젝트 찾기](https://www.reddit.com/r/ChatGPTcomplaints/comments/1qlmk00/)와 [Open WebUI 폴더 검색](https://github.com/open-webui/open-webui/discussions/27710)을 참고해 프로젝트 단위 검색을 넣었습니다.
- [NextChat 편집 이력 요청](https://github.com/ChatGPTNextWeb/NextChat/issues/6130)을 참고해 사용자가 직접 남기는 복원 지점을 만들었습니다.
- [Open WebUI 입력란과 미리보기](https://github.com/open-webui/open-webui/discussions/5024), [다중 모델 비교](https://github.com/open-webui/docs/blob/main/docs/features/chat-conversations/chat-features/multi-model-chats.mdx)를 AIHub의 수동 전달 방식에 맞췄습니다.

</div>

</details>

<a id="english"></a>
## English

Connect an installed app from Services, then use Android text sharing or copy and open. Share replies back to AIHub and select their source manually.

AIHub is an Android 9+ workspace for your existing AI subscriptions. Assign roles, save prompts by project, then copy a request into the service you choose. Paste replies back to compare them or request a second review. Share plain text to AIHub, preview it, and append it to your draft. Choose one of six prompt templates or turn an existing reply into a new draft. Export the current project as a text file from Library. AIHub does not call paid AI APIs or collect replies automatically.

[Get the latest APK](https://github.com/WaraGe/AIHub/releases/latest) · [Report an issue](https://github.com/WaraGe/AIHub/issues)

</div>
