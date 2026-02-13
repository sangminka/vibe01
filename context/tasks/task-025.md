# Task 025

## Phase
- NORMAL

## Status
DONE

## Objective
- Execution Mode 기준 첫 쇼핑몰 실행 task로 상품 등록/조회 API를 구현하고 동작을 검증한다.

## Input
- 기준 문서 (필수):
  - context/RULES.md
  - context/context.md
  - context/summary.md
  - context/tasks/task-024.md
- 추가 요구사항 (선택)
  - 없음

## Expected Output
- src/main/java/com/example/vive01/product/Product.java
- src/main/java/com/example/vive01/product/ProductRepository.java
- src/main/java/com/example/vive01/product/ProductService.java
- src/main/java/com/example/vive01/product/ProductController.java
- src/main/java/com/example/vive01/product/dto/ProductCreateRequest.java
- src/main/java/com/example/vive01/product/dto/ProductResponse.java
- src/test/java/com/example/vive01/product/ProductApiIntegrationTest.java
- context/docs/answer/task-025-answer.md
- context/docs/result/task-025-result.md
- context/context.md
- context/summary.md

## Execution Notes
- execution-only 원칙에 맞춰 문서 프레임워크 확장 없이 실제 API 구현/검증에 집중.
- 상품 등록(POST)과 목록 조회(GET) 최소 기능을 구현.
- 통합 테스트로 API 동작을 검증.
- decisions.md / pitfalls.md 기록 필요 여부 검토 완료: 신규 추가 기록 없음.
