# Task 039

## Phase
- NORMAL

## Status
- DONE

## Objective
- ProductController 메서드 네이밍을 ProductService 메서드명 기준으로 정렬해 구조 일관성을 맞춘다.

## Input
- 기준 문서 (필수):
  - context/RULES.md
  - context/context.md
  - context/summary.md
  - src/main/java/com/example/vive01/product/ProductController.java
  - src/main/java/com/example/vive01/product/ProductService.java
- 추가 요구사항 (선택)
  - "service 함수명에 맞춰 컨트롤러 네이밍 변경"

## Expected Output
- src/main/java/com/example/vive01/product/ProductController.java
- context/docs/answer/task-039-answer.md
- context/docs/result/task-039-result.md
- context/context.md
- context/summary.md

## Execution Notes
- 작업 시작 전에 task 문서를 먼저 기록했다.
- Controller 메서드명을 Service 메서드명에 맞춰 정렬했다.
  - `list` -> `findProducts`
  - `detail` -> `findProductById`
  - `create` -> `createProduct`
  - `update` -> `updateProduct`
- URL 매핑과 동작은 그대로 유지했다.
- 리팩터링 중 `ProductController.java` BOM 이슈가 발생해 UTF-8 without BOM으로 교정했다.
- `./gradlew test` 실행으로 회귀 검증을 완료했다.
- task-close-checklist 1~9 항목 기준 충족을 확인했다.
- decisions.md / pitfalls.md 기록 필요 여부 검토 완료: 신규 추가 기록 없음.
