# Task 040 - Answer

- 질문 요지: "Approval Handling Policy가 있는데도 계속 팝업이 떠서 적용 안 되는 것 같다"
- 선행 조치:
  - `context/tasks/task-040.md`를 먼저 생성
- 원인 정리:
  - 정책은 "승인 요청 자동 발행"까지 자동화하고, 팝업의 최종 승인 클릭은 사용자 액션이 필요하다.
  - 승인 캐시는 prefix/명령 세그먼트 단위라 실행 포맷이 달라지면 다시 팝업이 발생할 수 있다.
  - 파일 수정을 여러 번 나눠 수행하면 `Do you want to make these changes?` 팝업이 반복된다.
- 조치:
  - `RULES.md`에 팝업 최소화 실행 규칙 추가
    - 재사용 가능한 `prefix_rule` 선확보
    - 명령 포맷 고정
    - 파일 수정 배치 수행
    - 재시도 시 동일 명령 포맷 유지
- decisions/pitfalls 검토 결과:
  - 신규 기록 없음
