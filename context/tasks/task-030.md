# Task 030

## Phase
- NORMAL

## Status
DONE

## Objective
- 변경된 Controller 규칙에 맞춰 `ProductController`의 메서드 네이밍과 URL 매핑을 표준으로 정렬한다.

## Input
- 기준 문서 (필수):
  - context/RULES.md
  - context/standards/controller.md
  - context/context.md
  - context/summary.md
  - src/main/java/com/example/vive01/product/ProductController.java
- 추가 요구사항 (선택)
  - 없음

## Expected Output
- src/main/java/com/example/vive01/product/ProductController.java
- src/main/resources/templates/product/list.mustache
- src/main/resources/templates/product/create-form.mustache
- context/docs/answer/task-030-answer.md
- context/docs/result/task-030-result.md
- context/context.md
- context/summary.md

## Execution Notes
- 작업 시작 전에 task 문서를 먼저 기록했다.
- 메서드명을 규칙 표준으로 정렬했다: `list`, `detail`, `createForm`, `create`.
- URL을 규칙 표준으로 정렬했다: `GET /products/create-form`, `POST /products/create`.
- 템플릿 링크/폼 action을 컨트롤러 라우트와 동기화했다.
- `./gradlew test` 실행으로 회귀 검증을 완료했다.
- task-close-checklist 1~9 항목 기준 충족을 확인했다.
- decisions.md / pitfalls.md 기록 필요 여부 검토 완료: 신규 추가 기록 없음.
