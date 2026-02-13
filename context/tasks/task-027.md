# Task 027

## Phase
- NORMAL

## Status
DONE

## Objective
- Repository 룰(hibernate 기반 저장소 사용) 기준으로 `ProductRepository`를 재작성해 deprecated API를 제거하고 일관된 저장소 구현으로 정리한다.

## Input
- 기준 문서 (필수):
  - context/RULES.md
  - context/context.md
  - context/summary.md
  - context/tasks/task-026.md
  - src/main/java/com/example/vive01/product/ProductRepository.java
- 추가 요구사항 (선택)
  - 없음

## Expected Output
- src/main/java/com/example/vive01/product/ProductRepository.java
- context/docs/answer/task-027-answer.md
- context/docs/result/task-027-result.md
- context/context.md
- context/summary.md

## Execution Notes
- 작업 시작 전 task 문서를 먼저 기록했다.
- JpaRepository 없이 Hibernate Session 기반 구현을 유지했다.
- deprecated API를 제거하고 테스트로 회귀 확인했다.
- decisions.md / pitfalls.md 기록 필요 여부 검토 완료: 신규 추가 기록 없음.
