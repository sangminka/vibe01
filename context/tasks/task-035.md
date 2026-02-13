# Task 035

## Phase
- NORMAL

## Status
- DONE

## Objective
- Execution task로 상품 가격/재고 수정 흐름(서비스 + SSR 컨트롤러 + 뷰)을 구현하고 검증한다.

## Input
- 기준 문서 (필수):
  - context/RULES.md
  - context/standards/controller.md
  - context/standards/repository.md
  - context/standards/service.md
  - context/context.md
  - context/summary.md
  - src/main/java/com/example/vive01/product/ProductController.java
  - src/main/java/com/example/vive01/product/ProductService.java
  - src/main/java/com/example/vive01/product/ProductRepository.java
- 추가 요구사항 (선택)
  - 없음

## Expected Output
- src/main/java/com/example/vive01/product/dto/ProductUpdateRequest.java
- src/main/java/com/example/vive01/product/Product.java
- src/main/java/com/example/vive01/product/ProductService.java
- src/main/java/com/example/vive01/product/ProductController.java
- src/main/resources/templates/product/update-form.mustache
- src/main/resources/templates/product/detail.mustache
- src/test/java/com/example/vive01/product/ProductApiIntegrationTest.java
- context/docs/answer/task-035-answer.md
- context/docs/result/task-035-result.md
- context/context.md
- context/summary.md

## Execution Notes
- 작업 시작 전에 task 문서를 먼저 기록했다.
- `ProductUpdateRequest` DTO를 추가해 가격/재고 수정 입력을 분리했다.
- `Product` 엔티티에 `updatePriceAndStock` 메서드를 추가했다.
- `ProductService`에 `updateProduct`를 추가해 수정 트랜잭션 흐름을 구현했다.
- `ProductController`에 `GET /products/{id}/update-form`, `POST /products/{id}/update`를 추가했다.
- `product/update-form.mustache` 템플릿을 추가하고 상세 페이지에 수정 링크를 연결했다.
- 통합 테스트에 수정 시나리오(`updatePriceAndStock`)를 추가했다.
- `./gradlew test` 실행으로 회귀 검증을 완료했다.
- task-close-checklist 1~9 항목 기준 충족을 확인했다.
- decisions.md / pitfalls.md 기록 필요 여부 검토 완료: 신규 추가 기록 없음.
