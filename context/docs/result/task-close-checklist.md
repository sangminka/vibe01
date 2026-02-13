# Task Close Checklist (Standard)

## Usage
- 대상: 모든 NORMAL Phase task 종료 시점
- 목적: DONE 판정 전 필수 점검 항목을 동일 기준으로 확인

## Checklist
1. [ ] Input 문서 검토 완료
- 판단 기준: task 문서의 `Input`에 명시된 기준 문서를 실제로 확인했고, 핵심 반영 사항을 파악했다.

2. [ ] Task 상태 확인
- 판단 기준: `context/tasks/task-xxx.md`의 `Status`가 `DONE`으로 반영되어 있다.

3. [ ] Expected Output 충족
- 판단 기준: task 문서의 `Expected Output`에 명시된 모든 파일이 생성/갱신되었다.

4. [ ] Answer 문서 생성
- 판단 기준: `context/docs/answer/task-xxx-answer.md`가 존재하고 실행 내용/판단 근거가 포함되어 있다.

5. [ ] Result 문서 생성
- 판단 기준: `context/docs/result/task-xxx-result.md`가 존재하고 핵심 개념/구조/요약이 정리되어 있다.

6. [ ] Summary 반영
- 판단 기준: `context/summary.md`의 Completed Tasks, Current Focus, Next가 최신 상태다.

7. [ ] Context 반영
- 판단 기준: `context/context.md`의 Current Stage와 Next Task가 최신 상태다.

8. [ ] Execution Notes 기록 완료
- 판단 기준: `context/tasks/task-xxx.md`의 `Execution Notes`에 실제 수행 결과와 검토 내역이 반영되어 있다.

9. [ ] Decisions/Pitfalls 검토 결과 기록
- 판단 기준: `Execution Notes` 또는 Answer 문서에 다음 중 하나가 명시되어 있다.
  - 신규 의사결정/실수 기록을 추가함
  - 검토했으나 신규 추가 없음

## Done Rule
- 위 1~9 항목이 모두 충족될 때만 task를 완료로 간주한다.
