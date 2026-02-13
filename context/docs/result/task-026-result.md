# Task 026 - Result

## Key Concept
- 쇼핑몰 조회 기능의 완성도를 높이려면 목록 조회뿐 아니라 단건 조회와 명확한 404 계약이 필요하다.

## Structure
- Repository
  - Hibernate 기반 `findById(Long id)` 추가
- Service
  - `findById` 구현 및 미존재 시 404 예외 처리
- Controller
  - `GET /api/products/{id}` 엔드포인트 추가
- Test
  - 단건 조회 성공/실패(404) 시나리오 검증

## Takeaway
- Task 026으로 상품 조회 API가 목록 + 단건 + 404 처리까지 갖춰졌다.
