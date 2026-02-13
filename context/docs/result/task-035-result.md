# Task 035 - Result

## Key Concept
- 수정 기능은 Service 트랜잭션 경계에서 엔티티 상태를 변경하고, Controller는 SSR 흐름(폼/리다이렉트)만 담당하도록 분리해야 안정적이다.

## Structure
- Domain Update Path
  - `Product.updatePriceAndStock(...)`로 변경 책임을 엔티티에 위치
  - `ProductService.updateProduct(...)`로 트랜잭션 내 수정 처리
- SSR Update Flow
  - `GET /products/{id}/update-form`
  - `POST /products/{id}/update` 후 `redirect:/products/{id}`
  - 템플릿: `product/update-form.mustache`
- Verification
  - 통합 테스트 `updatePriceAndStock` 추가 및 전체 테스트 통과

## Takeaway
- Task 035로 상품 가격/재고 수정 기능이 현재 Controller/Service/Repository 표준을 유지한 상태로 추가되었다.
