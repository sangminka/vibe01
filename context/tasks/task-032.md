# Task 032

## Phase
- NORMAL

## Status
DONE

## Objective
- Service Final Standard 기준으로 `ProductService`를 점검하고, HTTP 종속 예외를 제거해 규칙에 맞게 리팩터링한다.

## Input
- 기준 문서 (필수):
  - context/RULES.md
  - context/standards/service.md
  - context/context.md
  - context/summary.md
  - src/main/java/com/example/vive01/product/ProductService.java
- 추가 요구사항 (선택)
  - 없음

## Expected Output
- src/main/java/com/example/vive01/product/ProductService.java
- src/main/java/com/example/vive01/global/exception/Exception404.java
- src/test/java/com/example/vive01/product/ProductApiIntegrationTest.java
- context/docs/answer/task-032-answer.md
- context/docs/result/task-032-result.md
- context/context.md
- context/summary.md

## Execution Notes
- 작업 시작 전에 task 문서를 먼저 기록했다.
- Service 규칙 점검 결과 `ResponseStatusException` 사용이 불일치 항목으로 확인되었다.
- `ProductService`의 not found 예외를 `Exception404`로 교체했다.
- `getProductOrThrow` 헬퍼 메서드로 단건 조회 예외 흐름을 통일했다.
- `Exception404` 커스텀 예외를 추가하고 테스트 기대값을 함께 갱신했다.
- `./gradlew test` 실행으로 회귀 검증을 완료했다.
- task-close-checklist 1~9 항목 기준 충족을 확인했다.
- decisions.md / pitfalls.md 기록 필요 여부 검토 완료: 신규 추가 기록 없음.
