# 여러 AI의 답변에서 숫자와 단위 차이 찾기

우선순위 중간 · 구현 난이도 중간 · [조사 기준 f7482e5](https://github.com/WaraGe/AIHub/commit/f7482e5fea0a9a0cb10b684abd90b6fd65a54f33)

긴 답변에서 ‘주기 30초’와 ‘주기 60초’처럼 값 하나만 달라진 부분을 바로 찾아갈 수 있게 한다. 사용자가 원문에서 직접 확인할 후보를 표시한다.

## 현재 동작과 근거

- [ReplyDiff.java L6–34](https://github.com/WaraGe/AIHub/blob/f7482e5fea0a9a0cb10b684abd90b6fd65a54f33/app/src/main/java/com/ukbuild/aihub/ReplyDiff.java#L6-L34) 문장 단위 위치와 공통 문장을 계산한다. 행 변경 비교는 별도의 용도다.
- [MainActivity.java L906–925](https://github.com/WaraGe/AIHub/blob/f7482e5fea0a9a0cb10b684abd90b6fd65a54f33/app/src/main/java/com/ukbuild/aihub/MainActivity.java#L906-L925) 답변을 읽은 프로젝트와 세션이 같은지 확인하는 stillCurrent가 있고 전체 길이 제한도 있다.
- [MainActivity.java L987–998](https://github.com/WaraGe/AIHub/blob/f7482e5fea0a9a0cb10b684abd90b6fd65a54f33/app/src/main/java/com/ukbuild/aihub/MainActivity.java#L987-L998) 문장 구간별 표시 경로에 숫자 강조와 원문 이동을 결합할 수 있다.

로컬 JVM에서 실제 ReplyDiff.common에 ‘주기 30초. 테스트 성공.’과 ‘주기 60초. 테스트 성공.’을 전달했다. 공통 집합에는 ‘테스트 성공.’만 남았다. 수치 강조는 제안 단계다.

## 비교 자료에서 가져올 점

WinMerge의 줄 안에서 바뀐 단어 강조를 숫자 비교에 적용한다. 기존 프로젝트 인수인계 이슈와 분리해 로컬 비교 도구로 한정한다.

## 구현 제안

1. 같은 문맥에 숫자 하나와 같은 단위가 있고 답변당 후보가 하나일 때만 짝을 짓는다. 단위 변환, 가격 사실 확인, 어느 AI가 정답인지 판정하는 기능은 제외한다.
2. ReplyDiff.Piece의 원문 시작·종료 위치로 원문을 잘라 분석한다. 공백이 정리된 key의 오프셋은 원문에 사용하지 않는다. 아래는 양의 정수와 몇 가지 단위만 다루는 첫 단계다. 소수·음수·범위·URL·버전·코드 블록·천 단위 표기는 안전하게 제외하거나 전용 파서에 맡긴다.
3. 비교 상단에 ‘값 차이 2곳’ 목록과 ‘원문으로’ 버튼을 둔다. 새 네트워크 호출과 저장은 없다. 기존 문자·문장 한도를 지키고 프로젝트 변경·잠금·답변 편집 시 결과를 무효화한다.

아래는 검토용 예시다. 실제 적용 전 최신 브랜치의 호출부와 타입을 다시 확인한다.

```java
Pattern quantity = Pattern.compile("(?<![\\p{L}\\d.,+/-])(\\d{1,9})\\s*(초|분|원|%|GB|MB)(?![\\p{L}\\d])");
String raw = answer.substring(part.from, part.to);
Matcher m = quantity.matcher(raw);
if (m.find()) {
  int from = part.from + m.start(1), to = part.from + m.end(1);
  // 원문 기준 [from,to). 두 번째 매치가 있으면 단일 값 비교에서 제외한다.
}
```

## 다음 구현에서 확인할 조건

- [ ] ‘주기 30초.’ 대 ‘주기 60초.’에서 숫자만 이동·강조한다. 같은 값·다른 문맥·다른 단위는 자동 충돌로 표시하지 않는다.
- [ ] 두 개 이상 수치, 코드, 날짜, 이모지, 연속 공백, 10만 자 경계와 800문장 제한을 확인한다.
- [ ] 색 외에 값·단위·답변 이름을 읽어 준다. 잠금이나 프로젝트 변경 뒤 이전 비교 내용이 남지 않는다.

## 참고 자료

- [WinMerge의 줄 내부 강조](https://manual.winmerge.org/en/Compare_files.html)
- [Java Matcher의 원문 위치](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/util/regex/Matcher.html)

이 PR에는 조사 문서 한 개만 포함한다. 예시는 직접 작성했으며 외부 소스나 바이너리를 가져오지 않았다. 제품에 적용하거나 배포하지 않았다.
