# Task 032 - Answer

- 질문: "서비스 채크하고 규칙 대로 리펙토링 해줘"
- 선행 조치:
  - `context/tasks/task-032.md`를 먼저 기록
- 점검 결과:
  - `ProductService`는 트랜잭션/DTO 책임은 규칙과 일치
  - 단건 조회에서 `ResponseStatusException` 사용이 Service 규칙과 불일치
- 리팩터링:
  - `ResponseStatusException` 제거
  - `Exception404` 커스텀 예외 추가 및 Service 적용
  - `getProductOrThrow(Long id)` 메서드로 조회 + 예외 흐름 통일
  - 통합 테스트를 `Exception404` 기준으로 수정
- 검증:
  - `./gradlew test` 통과
- decisions/pitfalls 검토 결과:
  - 신규 기록 없음
