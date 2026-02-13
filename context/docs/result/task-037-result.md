# Task 037 - Result

## Key Concept
- 메서드 시그니처가 자주 바뀐 구간은 기능보다 "이름 일관성"과 "검증 실효성"을 먼저 정리해야 이후 변경 비용이 줄어든다.

## Structure
- Service Naming Refactor
  - `createProduct`
  - `findProducts`
  - `findProductById`
  - `updateProduct`
- Call Site Sync
  - Controller와 통합 테스트의 서비스 호출부를 새 메서드명으로 정렬
- Validation Hardening
  - `ProductCreateRequest`에 `@NotBlank`, `@Min` 적용

## Takeaway
- Task 037로 Product 도메인의 Service/Controller 호출 구조가 일관된 네이밍으로 정리되고, 생성 입력 검증의 실효성이 보강되었다.
