# Task 028

## Phase
- NORMAL

## Status
DONE

## Objective
- Repository Creation Rules(JPA EntityManager 기준)에 맞게 `ProductRepository`를 재작성한다.

## Input
- 기준 문서 (필수):
  - context/RULES.md
  - context/context.md
  - context/summary.md
  - context/tasks/task-027.md
  - src/main/java/com/example/vive01/product/ProductRepository.java
- 추가 요구사항 (선택)
  - 없음

## Expected Output
- src/main/java/com/example/vive01/product/ProductRepository.java
- src/main/java/com/example/vive01/product/ProductService.java
- src/test/java/com/example/vive01/product/ProductApiIntegrationTest.java
- context/docs/answer/task-028-answer.md
- context/docs/result/task-028-result.md
- context/context.md
- context/summary.md

## Execution Notes
- 작업 시작 전에 task를 먼저 기록했다.
- Repository를 EntityManager + JPQL 기반으로 재작성했다.
- Repository에서 트랜잭션을 제거하고 Service에서 관리하도록 조정했다.
- 테스트(`./gradlew test`) 통과로 회귀 확인했다.
- decisions.md / pitfalls.md 기록 필요 여부 검토 완료: 신규 추가 기록 없음.
