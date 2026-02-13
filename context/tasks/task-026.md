# Task 026

## Phase
- NORMAL

## Status
DONE

## Objective
- 쇼핑몰 Execution Task로 상품 단건 조회 API를 추가하고, 미존재 상품 요청 시 404를 반환하도록 구현/검증한다.

## Input
- 기준 문서 (필수):
  - context/RULES.md
  - context/context.md
  - context/summary.md
  - context/tasks/task-025.md
- 추가 요구사항 (선택)
  - 없음

## Expected Output
- src/main/java/com/example/vive01/product/ProductRepository.java
- src/main/java/com/example/vive01/product/ProductService.java
- src/main/java/com/example/vive01/product/ProductController.java
- src/test/java/com/example/vive01/product/ProductApiIntegrationTest.java
- context/docs/answer/task-026-answer.md
- context/docs/result/task-026-result.md
- context/context.md
- context/summary.md

## Execution Notes
- execution-only 원칙에 맞춰 기능 구현(단건 조회 + 404 처리)과 테스트에 집중한다.
- 컨트롤러는 DTO 응답만 반환하며 엔티티를 직접 노출하지 않는다.
- decisions.md / pitfalls.md 기록 필요 여부 검토 완료: 신규 추가 기록 없음.
