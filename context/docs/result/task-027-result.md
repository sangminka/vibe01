# Task 027 - Result

## Key Concept
- 저장소 구현 규칙을 명확히 지키려면 인터페이스 기반 자동 저장소보다 명시적 Hibernate DAO 구현이 유리하다.

## Structure
- Repository Rewrite
  - `ProductRepository`를 Hibernate Session 기반 구현으로 유지
  - `findById`를 `session.find`로 정리해 deprecated 사용 제거
- Process Compliance
  - 작업 전에 task 문서 먼저 기록
  - 코드 변경 후 테스트로 회귀 검증

## Takeaway
- Task 027로 repository 구현이 학습 기준(Hibernate 중심)과 프로젝트 실행 규칙을 동시에 충족하게 정리되었다.
