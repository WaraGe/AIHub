# AIHub 개발 계획

## 1.0 안정판 · 2026-12-31

[1.0.1](../notes/1.0.1.md) · 5251e2f9 · [자동 검사 147개](https://github.com/WaraGe/AIHub/actions/runs/52961099480)와 [Android 13·14·15 검사 및 게시](https://github.com/WaraGe/AIHub/actions/runs/52961403296)가 끝났다. 세 에뮬레이터에서 비교 화면 크기 변경과 강조 유지, 임시 작업과 잠금 복귀, 지연된 답변의 프로젝트 구분, PNG·PDF 전달을 확인했다. 긴 마침표 입력의 처리 시간은 로컬 Java에서 측정했다.

[Android 여러 항목 공유](https://developer.android.com/reference/android/content/Intent#ACTION_SEND_MULTIPLE) 경계 검사에서는 기존 대기 글 0~5개에 새 글 1~6개를 보내고, 일부 본문을 공백으로 바꾼 뒤 ClipData의 한 항목을 다르게 설정했다. 잠금 여부와 49,999~50,001자 경계를 포함한 로컬 Java 모의 검사 9,219건에서 순서가 유지됐고 용량 초과 시 일부만 추가되지 않았다. 다음 실기기 검증은 [피클](https://play.google.com/store/apps/details?id=com.pickle.client)과 [Muse](https://about.fb.com/ko/news/2026/12/meta-muse-launch-in-korea/)의 공유 메뉴에서 실제 전달 형식과 잠금 복귀 순서를 확인하는 것이다.

[1.0.0](https://github.com/WaraGe/AIHub/releases/tag/v1.0.0) 기준 커밋은 4eb4dab9다. [자동 검사 142개](https://github.com/WaraGe/AIHub/actions/runs/52937320820)와 [Android 13·14·15 검사 및 서명 확인](https://github.com/WaraGe/AIHub/actions/runs/52937569413)이 통과했다. 안정판 패치는 보안 문제와 재현된 결함에 한정한다.

- [이전 실패](https://github.com/WaraGe/AIHub/actions/runs/52933287971)를 재현하려면 설치 앱에서 testreceiver를 검색해 00 Share Receiver를 Pickle에 연결한다. 답변을 공유받고 프로젝트를 전환한 뒤 기본 프로젝트의 보충 초안에 OnlyForFixture43을 입력한다. 창을 1550×800, 1280×1920 순으로 바꿔도 정확히 16자가 남아야 한다. 세 환경에서 통과했다. [입력란 식별자](https://developer.android.com/reference/android/view/inputmethod/EditorInfo#fieldId)와 [키보드 입력 재시작](https://developer.android.com/reference/android/view/inputmethod/InputMethodManager#restartInput(android.view.View))을 함께 검토했다.
- 다음 수동 검사는 한글 조합 중 검색 취소 후 다른 프로젝트에서 편집하는 경우다. [조합 완료 순서에 관한 타 환경 보고](https://github.com/anomalyco/opentui/issues/942#issuecomment-5401388414)는 참고 자료다. AIHub에서 같은 증상은 확인되지 않았다.
- 임시 작업의 저장 경계는 [Open WebUI 검증 댓글](https://github.com/open-webui/open-webui/issues/31633#issuecomment-5908517910), [ChatGPT](https://help.openai.com/en/articles/8914046-temporary-chat-faq), [Gemini](https://support.google.com/gemini/answer/13275745)를 참고했다. 임시 작업 중 잠금과 공유 복귀를 검사했다. [화면 보호](https://support.signal.org/hc/en-us/articles/360043469312-Screen-Security)는 Android 13·14에서 창 플래그, 15에서 캡처 이미지로 검사했다. 제조사별 최근 앱 화면은 미검증이다. [클립보드](https://github.com/bitwarden/android/issues/2067)는 후속 복사본 보존을 검사했다. 키보드 기록 삭제는 보장하지 않는다.
- 태블릿 분할 화면에서 긴 답변 비교와 AI별 초안 격리, 이미지·PDF 전달, 생체인증 센서, [피클](https://play.google.com/store/apps/details?id=com.pickle.client)과 [Muse](https://about.fb.com/ko/news/2026/12/meta-muse-launch-in-korea/) 양방향 전달은 실기기 확인 대상으로 남긴다. 테스트 앱 및 PIN 결과와 구분한다. [인수인계 제안](https://github.com/WaraGe/AIHub/issues/1)은 기능 확장 검토 대상으로 유지한다.

## 이전 검사 기록

[0.8.1](https://github.com/WaraGe/AIHub/actions/runs/52613486198)과 [0.8.2](https://github.com/WaraGe/AIHub/actions/runs/52633224197)는 Android 13·14·15에서 통과했다. 임시 종료 중 추가한 공유 글과 일반 초안 유지, 종료 후 검색·내보내기 제외를 확인했다. 보호 화면은 13·14에서 창의 SECURE 플래그, 15에서 캡처 이미지 명암을 검사했다. 제조사별 최근 앱 미리보기는 별도 확인이 필요하다.

[0.8.3 기기 검사](https://github.com/WaraGe/AIHub/actions/runs/52651290018)에서 세 버전 모두 검토 중 초안 변경 시 이전 요청을 전달하지 않고 외부에서 복사한 글을 보존했다.

[0.8.4 기기 검사](https://github.com/WaraGe/AIHub/actions/runs/52660273788)에서 Android 13·14·15 모두 사용자 추가 AI의 삭제 확인 중 저장한 새 답변이 남았다.

[0.8.5 기기 검사](https://github.com/WaraGe/AIHub/actions/runs/52667707979)에서 Android 13·14·15 모두 복원 지점의 판단과 이유를 복구하고 채택본에서 제외한 이유가 빠지는 것을 확인했다.

[0.8.6 기기 검사](https://github.com/WaraGe/AIHub/actions/runs/52675220002)에서 Android 13·14·15 모두 충돌하는 공유 묶음을 거절하고 이어서 정상 묶음의 공백 항목을 원문으로 복구했다.

[0.8.7 기기 검사](https://github.com/WaraGe/AIHub/actions/runs/52683283151)에서 Android 13·14·15 모두 파일 추가 후 대기 중인 공유 글을 취소하고 이전 초안을 복원했다. 느린 파일 제공자와 자동 저장 사이의 순서는 Java 모의 검사로 확인했다.

[0.8.8 기기 검사](https://github.com/WaraGe/AIHub/actions/runs/52692034403)에서 Android 13·14·15 모두 새 답변을 저장한 뒤 이전 임시 선택 창을 적용해도 AI 선택이 유지됐다. 피클 이름을 사용한 테스트 공유이며 실제 피클·Muse 실행은 별도 확인이 필요하다.

[0.8.9 기기 검사](https://github.com/WaraGe/AIHub/actions/runs/52699119179)에서 Android 13·14·15 모두 새 공유 글이 들어온 뒤 이전 삭제 요청을 거부하고 파일 추가 전 초안을 복원했다. 같은 이름의 새 프로젝트로 파일이 늦게 도착하는 경우는 Java 모의 검사로 확인했다.

[0.9.0](../notes/0.9.0.md)은 브라우저나 설치 앱 실행 실패 후 잘못된 AI를 최근 요청으로 추천하는 문제를 다룬다. [Android 13·14·15 검사](https://github.com/WaraGe/AIHub/actions/runs/52708096381)에서 잠금 전후 임시 초안과 공유 글 유지를 확인했다. 브라우저 부재는 Java 모의 검사로 확인했다.

[0.9.1](../notes/0.9.1.md)에서 복원 전 보충 초안 변경을 안내한다. [Android 13·14·15 검사](https://github.com/WaraGe/AIHub/actions/runs/52718015319)에서 유지 표시와 본문 비노출을 확인했다.

[0.9.2](../notes/0.9.2.md)는 공유 미리보기 중 창 크기를 바꾼 뒤 비교 화면으로 복귀하는 동작을 다룬다. [Android 13·14·15 검사](https://github.com/WaraGe/AIHub/actions/runs/52727578086)에서 비교 화면 복귀와 강조 설정 유지를 확인했다.

[0.9.3](../notes/0.9.3.md)은 [프로젝트별 필수 문장 확인](https://github.com/WaraGe/AIHub/issues/1#issuecomment-8124048893)을 다룬다. [Android 13·14·15 검사](https://github.com/WaraGe/AIHub/actions/runs/52735939505)에서 선택한 조건만 복원하고 전송 없이 실행 취소하는 흐름을 확인했다.

[0.9.4](../notes/0.9.4.md)는 공백만 붙여넣을 때 기존 답변과 판단을 보존하고 두 검토 경로에도 조건 확인을 적용한다. [Android 13·14·15 검사](https://github.com/WaraGe/AIHub/actions/runs/52766423090)에서 공백 저장 거절 후 채택 유지와 임시 작업, 화면 보호, 공유 복귀를 확인했다.

[0.9.5](../notes/0.9.5.md)는 클립보드 확인 실패와 빈 선택에서 다른 글이 들어오는 문제, HTML만 담긴 일반 텍스트 공유를 다룬다. [Android 13·14·15 검사](https://github.com/WaraGe/AIHub/actions/runs/52776164172)에서 HTML 대체 본문과 취소 후 초안 유지, 타 앱 클립보드 보존을 확인했다.

[0.9.6](../notes/0.9.6.md)는 즐겨찾기와 복사 기록을 불러오기 전 답변 판단을 복원 지점에 남기고, 확인 중 구성이 바뀌면 교체를 중단한다. [Android 13·14·15 검사](https://github.com/WaraGe/AIHub/actions/runs/52797533654)에서 즐겨찾기 교체와 복원 지점의 판단·이유 복구를 확인했다.

[0.9.7](../notes/0.9.7.md)는 [Android 앱 공개 범위](https://developer.android.com/training/package-visibility/declaring)에 따라 실행 아이콘이 없는 텍스트 공유 앱을 찾고 테스트 문장을 전달한다. [검사 기록](https://github.com/WaraGe/AIHub/actions/runs/52839768663)은 에뮬레이터의 테스트 앱 기준이다. Android 13에서는 [인텐트 필터](https://developer.android.com/guide/components/intents-filters)에 맞춰 테스트 수신기를 SEND와 text/plain으로 호출한다. 피클과 Muse의 실제 답변 반환과 홈 화면 위젯 조작은 미검증이다.

[0.9.8](../notes/0.9.8.md)은 긴 답변을 붙여넣을 때 일부만 저장되는 문제를 수정했다. [Android 13·14·15 검사](https://github.com/WaraGe/AIHub/actions/runs/52848754582)에서 50,001단위를 붙여넣어도 선택한 답변 전체가 유지됐다.

[0.9.9](../notes/0.9.9.md)는 [Android 13·14·15 검사](https://github.com/WaraGe/AIHub/actions/runs/52905715883)를 통과했다. 두 번의 화면 크기 변경 뒤에도 답변 본문과 선택 범위가 유지됐다. 편집 중 공유로 받은 새 답변 보호와 잠금 해제 후 공유 복귀도 확인했다.

[0.10.0](../notes/0.10.0.md)은 [Android 13·14·15 검사](https://github.com/WaraGe/AIHub/actions/runs/52913196415)를 통과했다. AI 역할 편집 중 크기 변경과 가로·세로 전환 뒤에도 입력이 남고 취소하면 기존 역할이 유지됐다.

[0.10.1 후보](../notes/0.10.1.md)는 AI별 보충 초안과 프로젝트 요약의 미저장 입력을 같은 방식으로 검사한다. 피클·Muse 실기기에서의 양방향 전달은 별도 검증 항목이다.

[첫 검사](https://github.com/WaraGe/AIHub/actions/runs/52919869004)에서 Android 15는 통과했다. Android 13·14에서는 테스트 수신 앱을 검색해 연결하고 기본 프로젝트의 Pickle 보충 초안에 OnlyForFixture43을 입력한 뒤 가로 화면으로 바꾸자 예상한 16자 뒤에 검색어와 같은 12자가 더 있었다. 유입 시점은 확인 중이다. [입력 포커스 안내](https://developer.android.com/develop/ui/views/touch-and-input/keyboard-input/visibility)를 참고해 검색란과 보충 초안·요약을 열 때, 입력 직후, 회전 후 각각 원문 일치를 검사한다. 테스트 앱으로 진행한 결과다.

기능별로 아래 순서로 검증한다. 재현된 데이터 손실이나 프로젝트 간 혼입을 먼저 수정한다.

1. **나란히 보기** — [공유로 교체한 답변의 검토 차단](../notes/0.7.3.md)을 추가했다. 설치 앱의 최종 확인창에서 교체하는 경우는 기기 검증이 남았다. — 길이가 다른 답변 두 개와 한 줄 답변을 준비한다. 연동을 끄고 두 번째 답변을 절반까지 내린 뒤 켠다. 첫 답변이 절반으로 이동하고 짧은 답변은 고정돼야 한다. 양방향 스와이프, 연동 해제, 원문 전환을 확인한다. 창 높이 499dp와 500dp에서 버튼 접근성과 창 크기 변경 후 읽던 위치를 검사한다. 가상 기기 검사에 긴 답변 두 개와 화면 크기 변경 전후의 연동·강조 선택 검사를 추가했다. [0.6.3](../notes/0.6.3.md)에서 두 답변의 실제 이동 비율과 창 크기 복귀 후 오차, 맨 위 이동을 검사한다. 짧은 답변의 동시 표시는 추가 검증 대상이다.
2. **AI별 초안 분리** — 프로젝트별 보충 초안을 AI마다 따로 저장한다. 기본 제외, 포함 확인, 다른 AI 요청에서 제외하는 동작을 기기 검사에 추가했다. 연결 대상을 바꾸면 보충 초안을 유지하면서 포함 승인을 해제한다. 복원과 임시 작업 종료 뒤 다른 대상에 섞이지 않는지 추가 확인한다.
3. **첨부 전달** — PNG와 PDF를 시스템에서 선택해 테스트 수신기에서 읽기와 요청문 수신을 검사한다. 테스트 수신기에서 이미지 2개와 요청문을 검사하고 취소한 뒤 초안이 유지되는지 확인한다. 혼합 문서 및 실제 서비스별 지원 여부는 별도 확인한다.
4. **선택적 앱 잠금** — 가상 기기에서 PIN 인증·취소, 잠금 중 연속 공유 두 건, 화면 크기 변경 및 잠금 해제 후 수신 순서를 검사한다. 제조사별 실제 생체 센서와 기기 잠금 수단 변경은 추가 검증 대상이다.
5. **피클·Muse** — Android 공유로 연속 수신한 답변과 저장 위치 선택 취소를 검사한다. 실제 앱별 공유 메뉴와 수동 복사 경로는 실기기 확인이 필요하다. 테스트 수신기 결과와 실제 앱 결과를 구분한다.


## 2026-12-28 검사 기록

[0.4.7 가상 기기 검사](https://github.com/WaraGe/AIHub/actions/runs/52272924881)에서 Android 13·14·15 모두 이미지 2개 공유 및 취소, 잠금 중 공유 순서와 화면 크기 변경, 기기 PIN 및 잠금 해제 취소를 통과했다. 테스트 수신기로 검사했다.

다음 확인 항목은 여러 앱에서 공유한 답변의 프로젝트별 저장 취소, 임시 작업이 열린 상태의 잠금 복귀, 짧은 답변이 섞인 비교 창의 실제 스크롤 위치다.


묶음 공유 · 텍스트 2건을 하나의 Android 공유 작업으로 받아 첫 글을 취소하고 두 번째 글만 추가한 뒤 실행 취소하는 기기 검사를 추가했다. 실제 피클·Muse의 묶음 공유 지원은 확인되지 않았다.


[0.4.9 클립보드 검사](../notes/0.4.9.md) · 테스트 앱에서 기존 클립을 확장해 다시 복사한 뒤 지우기와 두 항목 검토·취소를 검사한다.

[0.4.8 검사](https://github.com/WaraGe/AIHub/actions/runs/52281152704) · Android 13·14·15에서 묶음 공유 검사를 통과했다. 0.4.9에는 임시 작업 중 홈으로 나간 뒤 공유로 복귀해 PIN 인증 전후와 종료 후 일반 초안을 확인하는 검사를 추가했다.

[복원 전 요청 비교](../notes/0.5.0.md) · 같은 초안, 수정본, 교체 전 백업의 비교를 검사한다. 긴 답변의 나란히 보기와 독립적으로 작동한다.

[0.5.0 검사](https://github.com/WaraGe/AIHub/actions/runs/52288779635) · Android 13·14·15에서 복원 지점 비교와 교체 전 백업을 확인했다. [0.5.1 진단 검사](../notes/0.5.1.md)는 공유 방식별 등록 여부를 분리한다. 실제 피클·Muse는 앱 버전과 함께 별도로 확인한다.

[0.5.2 공유 답변 중복 판정](../notes/0.5.2.md) · 다른 프로젝트로 저장할 때 마지막 문단이 같은 경우 저장 옵션을 취소해도 미리보기가 남고 원래 답변은 한 번만 표시되는지 확인한다.

[0.5.1 기기 검사](https://github.com/WaraGe/AIHub/actions/runs/52300230667) · Android 13·14·15에서 테스트 앱의 형식별 공유 등록과 미등록 구분을 확인했다. 피클과 Meta Muse 실기기 확인은 남아 있다.

[0.5.2 검사](https://github.com/WaraGe/AIHub/actions/runs/52304474829) · 세 버전에서 마지막 문단 중복 확인과 저장 취소, 다른 프로젝트의 기존 답변 보존을 확인했다.

[0.5.3 선택 복원](../notes/0.5.3.md) · 복원 지점에서 누락된 조건을 선택하고 취소한 뒤 다시 추가하고 실행 취소하는 흐름을 검사한다.

[임시 작업과 프로세스 재생성](../notes/0.5.6.md) · 앱 전환, 창 크기 변경과 프로세스 재생성을 구분한다. 복원된 화면에서 공유를 받아도 일반 프로젝트에 들어가지 않아야 한다.

[0.5.3](https://github.com/WaraGe/AIHub/actions/runs/52308755923) · [0.5.4](https://github.com/WaraGe/AIHub/actions/runs/52309132238) · [0.5.5](https://github.com/WaraGe/AIHub/actions/runs/52313117924)에서 Android 13·14·15 자동 검사를 통과했다. 하단 탭 드래그와 긴 답변 스크롤의 실제 좌표 비교는 추가 확인 대상이다.

[0.5.6 검사](https://github.com/WaraGe/AIHub/actions/runs/52321912539) · 세 가상 기기에서 프로세스 교체 후 빈 임시 작업과 일반 초안 보존을 확인했다. [0.5.7](../notes/0.5.7.md)은 이미 대화상자가 열린 상태의 잠금과 연속 공유를 검사한다.

[0.5.7 검사](https://github.com/WaraGe/AIHub/actions/runs/52327059744) · 세 가상 기기에서 잠금 복귀 후 메뉴와 대기 중인 글의 순서를 확인했다. [0.5.8](../notes/0.5.8.md)은 공유 글을 편집하고 취소하거나 적용했을 때 원본 초안과 다음 글이 바뀌지 않는지 검사한다.

[0.5.8 검사](https://github.com/WaraGe/AIHub/actions/runs/52342572130)와 [0.5.9 검사](https://github.com/WaraGe/AIHub/actions/runs/52347338654)에서 세 가상 기기의 공유 글 편집과 탭 드래그 취소 검사가 통과했다. [0.6.0](../notes/0.6.0.md)은 편집 도중 창 크기를 바꾼 뒤 취소·적용과 다음 글의 순서를 확인한다. 잠금 중 창 재생성과 실제 태블릿의 분할 화면은 추가 확인 대상이다.

[0.6.0 검사](https://github.com/WaraGe/AIHub/actions/runs/52353916270) · 세 가상 기기에서 창 크기를 바꾼 뒤 편집 내용과 다음 글 순서를 확인했다. [0.6.1](../notes/0.6.1.md)은 파일 선택기에서 UTF-8 문서를 가져오고 앱 공유와 함께 순서대로 검토하는 과정을 검사한다. 느린 저장소에서 파일 읽기 완료 직전 회전과 프로젝트 변경은 별도 검증 대상이다.

[0.6.1 검사](https://github.com/WaraGe/AIHub/actions/runs/52363910359) · Android 13·14·15에서 UTF-8 파일 미리보기와 후속 공유 순서를 확인했다. [0.6.2](../notes/0.6.2.md)는 임시 작업 종료 후 실제 내보낸 문서에 다른 프로젝트와 임시 작업의 문구가 섞이지 않는지 확인한다.

[0.6.2 검사](https://github.com/WaraGe/AIHub/actions/runs/52374465120) · 세 가상 기기에서 내보낸 문서의 프로젝트 격리를 확인했다.

[0.6.3 기기 검사](https://github.com/WaraGe/AIHub/actions/runs/52385305451)에서 세 가상 기기의 긴 답변 위치 연동·복원과 맨 위 이동을 확인했다. [0.6.4](../notes/0.6.4.md)에서는 두 답변 중 채택한 본문만 미리보기에 포함하는지 검사한다. 프로젝트 전환과 수정 후 판단 초기화의 기기 검사를 이어간다.

[0.6.4 검사](https://github.com/WaraGe/AIHub/actions/runs/52395966150)에서 세 기기 모두 제외한 답변이 미리보기에 나타나지 않았다. [0.6.5](../notes/0.6.5.md)는 공유 취소 후 선택 유지와 수신 원문 일치를 검사한다. 다음 검토 대상은 프로젝트 변경과 답변 편집 후 판단 격리, [복원 전 초안 비교](https://github.com/WaraGe/AIHub/issues/1#issuecomment-8124048893)다.

[0.6.5 검사](https://github.com/WaraGe/AIHub/actions/runs/52404455480)에서 세 가상 기기의 공유 취소와 재전달을 확인했다. 복원 전 비교와 선택한 줄 추가는 이미 구현됐다. [0.6.6](../notes/0.6.6.md)은 편집 중 공유받은 답변의 보존과 해당 AI의 판단 초기화를 검사한다. 다음은 다른 프로젝트에서 같은 AI로 지연 도착한 답변과 기존 판단의 격리 검사다.

[0.6.6 검사](https://github.com/WaraGe/AIHub/actions/runs/52413158576)에서 세 가상 기기 모두 편집 중 도착한 답변과 다른 AI의 판단이 유지됐다. [0.6.7](../notes/0.6.7.md)에서는 프로젝트 이름이 목록을 분리하거나 비어 보이는 문제를 막는다. 이전 버전에서 손상된 목록은 임의로 합치지 않는다.

[0.6.7 검사](https://github.com/WaraGe/AIHub/actions/runs/52422450474)에서 세 기기의 프로젝트 생성과 전환을 확인했다. [0.6.8](../notes/0.6.8.md)에서는 다른 프로젝트로 이동한 뒤에도 원래 프로젝트와 AI에만 최근 요청 표시가 붙는지 검사한다. 다음 점검 대상은 이름과 상태 표시가 겹치는 경우와 프로젝트별 삭제 후 복귀다.

[0.6.8 검사](https://github.com/WaraGe/AIHub/actions/runs/52430580586)에서 세 가상 기기의 프로젝트 전환 후 최근 요청 표시와 중복 답변 처리를 확인했다. [0.6.9](../notes/0.6.9.md)에서는 답변을 저장할 때 프로젝트·AI 이름과 상태가 같은 문구로 표시되는 문제를 수정한다. 다음은 삭제한 AI와 프로젝트의 남은 연결 정보 및 복원 동작 점검이다.

[0.6.9 기기 검사](https://github.com/WaraGe/AIHub/actions/runs/52437742270)가 Android 13·14·15에서 통과했다. [0.7.0](../notes/0.7.0.md)은 답변 편집에서 들여쓰기와 채택 상태를 보존한다. 다음은 AI별 보충 초안과 공유 글 편집에서도 같은 형식이 유지되는지 확인한다.

[0.7.0 검사](https://github.com/WaraGe/AIHub/actions/runs/52446264321)에서 세 가상 기기 모두 원문 전달과 변경 없는 답변의 채택 유지를 확인했다. [0.7.1](../notes/0.7.1.md)은 보충 초안과 프로젝트 요약을 그대로 저장할 때 포함 설정이 해제되지 않는지 검사한다. 다음 검토 대상은 긴 요청을 조합할 때의 누락과 공유 대상 변경 후 이전 승인 재사용 여부다.

[0.7.1 검사](https://github.com/WaraGe/AIHub/actions/runs/52453204378)에서 세 가상 기기 모두 보충 초안과 요약의 포함 설정을 유지했다. [0.7.2](../notes/0.7.2.md)는 삭제 확인 중 받은 새 답변을 보호한다. 다음은 여러 답변을 모아 검토할 때 미리보기와 실제 전달 시점의 내용 일치 여부를 확인한다.

### 0.7.3 협업 순서 검증

[이전 답변 재확인](../notes/0.7.3.md)을 순차 검토까지 적용했다. 독립 검사에서 답변 교체·삭제, 순서 변경, 프로젝트 이동, 임시 작업 전환과 무관한 답변 변경을 구분했다. 가상 기기에서 세 번째 단계의 확인창을 열고 첫 번째 답변을 교체하는 검사가 남았다.

### 0.7.4 복원 중 새로 받은 내용 보호

[0.7.3 검사](https://github.com/WaraGe/AIHub/actions/runs/52496970495)에서 Android 13·14·15의 이름 가리기 직전 답변 교체를 확인했다. [0.7.4](../notes/0.7.4.md)에서는 복원 확인 중 외부 글을 초안에 추가하고 이전 확인창에서 교체를 눌러도 새 문장이 남는지 검사한다. 같은 상황에서 답변만 바뀌는 경우는 독립 검사에서 확인했고 기기 검증이 남아 있다.

### 0.7.5 공유 본문 누락 방지

[0.7.4 검사](https://github.com/WaraGe/AIHub/actions/runs/52506258793)에서 Android 13·14·15 모두 복원 확인 중 추가한 초안이 유지됐다. [0.7.5](../notes/0.7.5.md)는 빈 일반 텍스트와 HTML 본문이 함께 온 경우를 검사한다. ClipData 대체 경로의 기기 검증이 남아 있다.

### 2026-12-29 기기 검사와 공유 수신

[0.7.5 기기 검사](https://github.com/WaraGe/AIHub/actions/runs/52515725998/attempts/1)에서 Android 14는 마지막 잠금 복귀 검사를 통과했지만 작업 시간이 30분에 도달해 취소됐다. 이후 검사부터 에뮬레이터 종료와 증거 업로드를 포함해 최대 40분을 허용한다. 세 기기의 성공 조건은 유지한다.

[RikkaHub #2279](https://github.com/rikkahub/rikkahub/issues/2279)는 이미지 여러 개를 공유 목록에서 받는 기능을 요청했다. [#1832](https://github.com/rikkahub/rikkahub/issues/1832)와 [후속 댓글](https://github.com/rikkahub/rikkahub/issues/1832#issuecomment-5494997598)은 수신 대상 선택을 다룬다. AIHub에서는 기존 수동 프로젝트·AI 선택을 유지한다. [Android 공유 수신](https://developer.android.com/training/sharing/receive)과 [ClipData](https://developer.android.com/reference/android/content/ClipData)에 따라 빈 본문과 여러 텍스트가 결합된 공유의 누락 여부를 먼저 확인한다. 이미지 수신은 파일 접근 권한과 임시 작업 종료 시 폐기 검증이 남아 있다.

### 0.7.6 초안 보호와 공유 취소

[0.7.5 검사](https://github.com/WaraGe/AIHub/actions/runs/52515725998/attempts/2)에서 Android 14 재검사까지 통과했다. [0.7.6](../notes/0.7.6.md)에서는 템플릿 확인 중 추가한 글과 실행 취소를 검사한다. 테스트 앱에서 일반 본문을 비우고 ClipData에만 답변을 넣어 공유한 뒤 취소했을 때 기존 초안이 유지되는지도 확인한다.

## 공유 복귀 회귀 검사 순서

[0.8.0 기기 검사](https://github.com/WaraGe/AIHub/actions/runs/52592657465)에서 초안 삭제 확인 중 새로 받은 글과 실행 취소가 유지됐다. 다음 후보는 [보관함의 이전 요청을 불러올 때 새 글 보호](../notes/0.8.1.md)다.

1. 첨부 직전 변경된 요청 차단을 통과했다. 실제 피클·Muse 수신은 별도 검증이 필요하다.
2. 여러 텍스트 중 빈 항목만 [ClipData](https://developer.android.com/reference/android/content/ClipData)로 복구한다. 개수나 나머지 본문이 다르면 합치지 않는다.
3. 프로젝트 삭제 확인 중 [공유](https://developer.android.com/training/sharing/receive)로 새 글이 들어오면 삭제를 중단한다.
4. 초안 삭제 창을 연 뒤 DraftClear80을 추가하고 기존 창의 삭제를 누른다. 새 글이 남고 실행 취소로 원래 초안이 돌아와야 한다.
5. 즐겨찾기나 복사 기록의 교체 메뉴를 연 뒤 Archive81을 추가한다. 기존 메뉴에서 교체해도 새 초안이 유지되어야 한다. 메뉴를 다시 열면 정상 교체가 가능해야 한다.
6. 임시 작업 종료 확인 중 받은 답변이 기존 종료 버튼으로 삭제되지 않는지 검사한다.
7. AI 검토 미리보기 중 초안이 바뀌면 이전 요청이 복사되거나 전달되지 않는지 검사한다.
8. 사용자 추가 AI 삭제 확인 중 다른 프로젝트에 새 답변이 저장되면 삭제를 중단하는지 확인한다.
9. 복원 지점에 저장한 답변과 당시 판단·이유가 함께 복원되는지, 이전 형식의 지점에서 다른 버전의 판단이 섞이지 않는지 확인한다.

[초안 보존 관련 사용자 보고](https://github.com/open-webui/open-webui/issues/29760)를 참고했다. 4번은 Android 13·14·15에서 통과했다. 5번은 Java 모의 검사에서 기존 손실을 재현했고 Android 기기 검증이 남았다.
