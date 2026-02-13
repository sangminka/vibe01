# Task 029 - Answer

- 질문: "컨트롤러를 룰을보고 규칙대로 수정해줘"
- 선행 조치:
  - 작업 시작 전에 `context/tasks/task-029.md`를 먼저 기록
- 적용 기준:
  - `context/standards/controller.md`의 SSR 기본 원칙
  - `@Controller` 기본 사용
  - View 경로 규칙(`{entity}/{page}`)
  - 목록=`models`, 단건=`model` 전달
  - 폼 입력에서 `@RequestBody` 미사용
  - POST 이후 Redirect(PRG)
- 실행 내용:
  - `ProductController`를 SSR 컨트롤러로 변경
  - 라우트 구성: `GET /products`, `GET /products/{id}`, `GET /products/new`, `POST /products`
  - `HttpServletRequest` attribute로 `models`/`model` 전달
  - 템플릿 파일 3종 생성: list/detail/create-form
  - `@Valid` 컴파일을 위해 `build.gradle`에 `spring-boot-starter-validation` 추가
- decisions/pitfalls 검토 결과:
  - 신규 기록 없음
