# Task 027 - Answer

- 질문: "레파지토리 룰보고 레파지토리 다시작성해서 작업하기전에 task에 기록해줘"
- 선행 조치:
  - 작업 시작 전 `context/tasks/task-027.md`를 TODO 상태로 먼저 기록
- 실행 내용:
  - `ProductRepository`를 Hibernate Session 기반으로 재작성
  - `JpaRepository` 의존 없이 `save/findAll/findById/deleteAll` 메서드 유지
  - deprecated API 제거(`session.find` 사용)
  - 테스트 실행으로 회귀 확인
- 결과:
  - repository 룰(JPA Repository 미사용, Hibernate 기반) 충족
  - 테스트 통과
- decisions/pitfalls 검토 결과:
  - 신규 기록 없음
