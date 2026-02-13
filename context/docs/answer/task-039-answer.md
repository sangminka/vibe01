# Task 039 - Answer

- 질문: "컨트롤러에 service로 가는 함수가 findProducts 이런데 네이밍 별로인 것 같다. service 함수명에 맞춰서 바꿔"
- 선행 조치:
  - `context/tasks/task-039.md`를 먼저 생성
- 실행 내용:
  - `ProductController` 메서드명을 Service 메서드명에 맞춰 정렬
    - `list` -> `findProducts`
    - `detail` -> `findProductById`
    - `create` -> `createProduct`
    - `update` -> `updateProduct`
  - URL 매핑과 기능 동작은 유지
  - 리팩터링 과정에서 `ProductController.java` BOM 문제를 수정(UTF-8 without BOM)
- 검증:
  - `./gradlew test` 통과
- decisions/pitfalls 검토 결과:
  - 신규 기록 없음
