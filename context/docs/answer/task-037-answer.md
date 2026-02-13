# Task 037 - Answer

- 질문: "service repository cotroller 변경하면서 메소드가 바뀌고 메소드가 사라지거나 해서 구조가 변경됨 다시한번 확인하고 리팩토링 해줘"
- 선행 조치:
  - `context/tasks/task-037.md`를 먼저 생성
- 점검 결과:
  - 기능 자체는 동작하지만 Service 메서드 네이밍(`create/findAll/findById/updateProduct`)이 혼재되어 구조 일관성이 낮았음
  - `ProductCreateRequest`는 `@Valid`를 사용하지만 필드 제약 조건이 없어 검증 실효성이 낮았음
- 리팩터링:
  - Service 메서드명 통일
    - `createProduct`, `findProducts`, `findProductById`, `updateProduct`
  - Controller/테스트 호출부 전부 동기화
  - `ProductCreateRequest`에 `@NotBlank`, `@Min` 추가
- 검증:
  - `./gradlew test` 통과
- decisions/pitfalls 검토 결과:
  - 신규 기록 없음
