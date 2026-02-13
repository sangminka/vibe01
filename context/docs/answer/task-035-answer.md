# Task 035 - Answer

- 질문/요청: Execution Mode로 task를 생성하면서 진행
- 선행 조치:
  - `context/tasks/task-035.md`를 먼저 생성하고 `IN_PROGRESS`로 시작
- 실행 내용:
  - 가격/재고 수정 DTO(`ProductUpdateRequest`) 추가
  - 엔티티 수정 메서드(`updatePriceAndStock`) 추가
  - 서비스 수정 메서드(`updateProduct`) 추가
  - SSR 라우트 추가
    - `GET /products/{id}/update-form`
    - `POST /products/{id}/update`
  - 수정 폼 템플릿(`product/update-form`) 추가
  - 상세 페이지에서 수정 폼으로 이동 링크 추가
  - 통합 테스트에 수정 검증 케이스 추가
- 검증:
  - `./gradlew test` 통과
- decisions/pitfalls 검토 결과:
  - 신규 기록 없음
