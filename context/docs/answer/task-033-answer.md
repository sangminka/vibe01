# Task 033 - Answer

- 질문: "1"
- 선행 조치:
  - `context/tasks/task-033.md`를 먼저 기록
- 실행 내용:
  - `ProductService`에서 위험 메서드 `clearAll()` 제거
  - 통합 테스트 초기화에서 `productService.clearAll()` 제거
  - 테스트는 `ProductRepository`를 주입받아 `deleteAll()`로 정리
  - 테스트 데이터 정리 트랜잭션을 위해 테스트 클래스에 `@Transactional` 적용
- 기대 효과:
  - 운영 서비스에서 대량 삭제 오용 위험 제거
  - 테스트 데이터 초기화 책임을 테스트 계층으로 이동
- 검증:
  - `./gradlew test` 통과
- decisions/pitfalls 검토 결과:
  - 신규 기록 없음
