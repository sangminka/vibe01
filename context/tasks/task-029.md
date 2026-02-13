# Task 029

## Phase
- NORMAL

## Status
DONE

## Objective
- Controller 생성 룰(SSR + Mustache 표준)에 맞게 `ProductController`를 재구성한다.

## Input
- 기준 문서 (필수):
  - context/RULES.md
  - context/standards/controller.md
  - context/standards/repository.md
  - context/context.md
  - context/summary.md
  - src/main/java/com/example/vive01/product/ProductController.java
- 추가 요구사항 (선택)
  - 없음

## Expected Output
- build.gradle
- src/main/java/com/example/vive01/product/ProductController.java
- src/main/resources/templates/product/list.mustache
- src/main/resources/templates/product/detail.mustache
- src/main/resources/templates/product/create-form.mustache
- context/docs/answer/task-029-answer.md
- context/docs/result/task-029-result.md
- context/context.md
- context/summary.md

## Execution Notes
- 작업 시작 전에 task 문서를 먼저 기록했다.
- Controller를 `@RestController` 기반 JSON 응답 구조에서 SSR View 반환 구조(`@Controller`)로 전환했다.
- URL을 `/api/products`에서 `/products`로 변경하고 목록/상세/등록폼/등록처리 라우트를 정리했다.
- `@RequestBody`를 제거하고 폼 바인딩 + `@Valid` + `Errors` 처리로 변경했다.
- POST 이후 `redirect:/products`로 PRG 패턴을 적용했다.
- View 템플릿(`product/list`, `product/detail`, `product/create-form`)을 추가했다.
- `@Valid` 적용을 위해 `spring-boot-starter-validation` 의존성을 추가했다.
- task-close-checklist 1~9 항목 기준 충족을 확인했다.
- decisions.md / pitfalls.md 기록 필요 여부 검토 완료: 신규 추가 기록 없음.
