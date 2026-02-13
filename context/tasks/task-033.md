# Task 033

## Phase
- NORMAL

## Status
DONE

## Objective
- 운영 서비스의 위험 메서드(`clearAll`)를 제거하고 테스트 초기화 흐름을 안전한 위치로 이동한다.

## Input
- 기준 문서 (필수):
  - context/RULES.md
  - context/standards/service.md
  - context/context.md
  - context/summary.md
  - src/main/java/com/example/vive01/product/ProductService.java
  - src/test/java/com/example/vive01/product/ProductApiIntegrationTest.java
- 추가 요구사항 (선택)
  - 사용자 피드백: "`clearAll`은 너무 위험"

## Expected Output
- src/main/java/com/example/vive01/product/ProductService.java
- src/test/java/com/example/vive01/product/ProductApiIntegrationTest.java
- context/docs/answer/task-033-answer.md
- context/docs/result/task-033-result.md
- context/context.md
- context/summary.md

## Execution Notes
- 작업 시작 전에 task 문서를 먼저 기록했다.
- 운영 서비스(`ProductService`)에서 전체 삭제 메서드 `clearAll()`을 제거했다.
- 테스트 초기화는 `ProductRepository.deleteAll()` 호출로 이동했다.
- 테스트 초기화 트랜잭션 보장을 위해 테스트 클래스에 `@Transactional`을 적용했다.
- `./gradlew test` 실행으로 회귀 검증을 완료했다.
- task-close-checklist 1~9 항목 기준 충족을 확인했다.
- decisions.md / pitfalls.md 기록 필요 여부 검토 완료: 신규 추가 기록 없음.
