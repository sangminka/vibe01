# Task 037

## Phase
- NORMAL

## Status
- DONE

## Objective
- Service/Controller/Repository 메서드 구조를 다시 점검하고 일관된 네이밍/검증 규칙으로 리팩터링한다.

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
  - 메서드 변경/삭제 이후 구조 재점검 및 리팩터링

## Expected Output
- src/main/java/com/example/vive01/product/ProductController.java
- src/main/java/com/example/vive01/product/ProductService.java
- src/main/java/com/example/vive01/product/dto/ProductCreateRequest.java
- src/test/java/com/example/vive01/product/ProductApiIntegrationTest.java
- context/docs/answer/task-037-answer.md
- context/docs/result/task-037-result.md
- context/context.md
- context/summary.md

## Execution Notes
- 작업 시작 전에 task 문서를 먼저 기록했다.
- Service 메서드 네이밍을 도메인 중심으로 통일했다.
  - `create` -> `createProduct`
  - `findAll` -> `findProducts`
  - `findById` -> `findProductById`
- Controller와 테스트에서 서비스 메서드 참조를 새 이름으로 정렬했다.
- `ProductCreateRequest`에 검증 애너테이션(`@NotBlank`, `@Min`)을 추가해 `@Valid`가 실제 검증을 수행하도록 보강했다.
- `./gradlew test` 실행으로 회귀 검증을 완료했다.
- task-close-checklist 1~9 항목 기준 충족을 확인했다.
- decisions.md / pitfalls.md 기록 필요 여부 검토 완료: 신규 추가 기록 없음.
