# Task 028 - Answer

- 질문: "레파지토리룰 보고 다시 작성해줘 또한 task에 기록"
- 선행 조치:
  - 작업 시작 전에 `context/tasks/task-028.md`를 먼저 기록(TODO)
- RULES 반영 포인트:
  - Repository는 `EntityManager + JPQL` 사용
  - Repository에서 `@Transactional` 제거
  - Service에서 트랜잭션 관리
  - 반환 타입 규칙(Optional/List/T) 유지
- 실행 내용:
  - `ProductRepository`를 RULES 규격으로 재작성
  - `ProductService`에 `clearAll()` 트랜잭션 메서드 추가(테스트용 정리 흐름)
  - 테스트 초기화 흐름을 `productService.clearAll()`로 변경
  - `./gradlew test` 실행 및 통과
- decisions/pitfalls 검토 결과:
  - 신규 기록 없음
