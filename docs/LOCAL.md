# AIHub 1.1.0 미리보기

PC에서 Ollama를 실행하고 태블릿에서 질문합니다. 기존 ChatGPT·Claude·Gemini 대화와 구독은 사용하지 않습니다. PC를 켜 두세요.

## Windows에서 처음 한 번

1. [Python 3](https://www.python.org/downloads/windows/)과 py 실행기, [Ollama](https://ollama.com/download/windows), [Tailscale](https://tailscale.com/download)을 설치하세요. PC와 태블릿의 Tailscale에 같은 개인 계정으로 로그인하고 연결하세요. 태그가 지정된 기기는 지원하지 않습니다.
2. Ollama에서 클라우드 기능을 끄고 앱을 다시 시작하세요. [로컬 전용 설정](https://docs.ollama.com/faq#how-do-i-disable-ollamas-cloud-features)을 참고하세요.
3. PowerShell에서 `ollama pull qwen3:8b`를 실행하세요. 여러 모델을 비교하려면 `ollama pull gemma3:4b`도 실행하세요. 이미 설치한 로컬 대화 모델도 사용할 수 있습니다.
4. [bridge.py](../bridge/bridge.py)와 [Start-AIHub.cmd](../bridge/Start-AIHub.cmd)를 같은 폴더에 저장하세요.

## 대화 시작

1. Start-AIHub.cmd를 실행하세요. 첫 실행 시 Tailscale에서 Serve와 HTTPS 활성화를 요청하면 안내를 따르세요. 두 창을 열어 두세요. 공개 Funnel이나 공유기 포트 개방은 필요 없습니다.
2. 미리보기 APK를 설치하고 **PC 연결**을 누르세요. PC 창의 Android 항목에 나온 기기 주소만 입력하세요. 주소에 https나 포트 번호를 붙이지 마세요.
3. **모델 찾기**에서 최대 3개를 선택하고 질문을 전송하세요. 예를 들어 “주말 부산 여행 일정을 짜줘”를 보낸 뒤 “둘째 날을 실내 위주로 바꿔줘”로 대화를 이어가세요.
4. 모델들이 순서대로 답하면 처음 성공한 모델이 전체 답변을 정리합니다. 모델 이름을 누르면 원문이 펼쳐집니다. 실패하면 연결과 모델을 확인하고 다시 시도하세요.
5. 사용 후 PC의 두 창을 닫으세요. 새로 연결할 때는 실행 파일만 다시 열면 됩니다.

## 데이터와 제한

- 전송할 때 질문과 최근 3회의 대화가 본인의 PC로 전송됩니다. 모델별로 이전 질문 앞 1,500자와 해당 답변 앞 2,000자까지 참고합니다. 요약에는 답변별 앞 3,500자를 사용합니다.
- 프로젝트별로 마지막 8회가 앱 내부에 저장됩니다. **••• → 대화 지우기**로 삭제하세요. 다른 PC 주소를 연결하면 기존 자동 대화가 지워집니다. 기존 수동 작업 도구는 **•••**에 있습니다.
- 요청 처리 중 앱을 종료하거나 화면을 회전하거나 프로젝트를 바꾸면 답변이 저장되지 않을 수 있습니다. 기존 정식판과 별도 패키지이고 기존 프로젝트를 가져오지 않습니다.
- 연결이 안 되면 두 기기의 Tailscale 로그인과 VPN 활성 상태, PC 창의 오류, Ollama 실행 여부를 확인하세요. 다른 VPN과 동시에 사용할 수 없는 기기가 있습니다.
