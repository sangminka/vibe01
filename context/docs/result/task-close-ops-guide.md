# Task Close Ops Guide

## Purpose
- `task-close-checklist`와 `task-close-audit-template`를 연계해 task 종료 품질 검증을 일관되게 수행한다.

## Scope
- 대상: 모든 NORMAL Phase task
- 적용 시점: task를 `DONE`으로 전환하기 직전

## Step-by-Step Flow
1. Input 확인
- 현재 task의 `Input` 문서를 검토하고 주요 반영 포인트를 정리한다.

2. Checklist 실행
- `context/docs/result/task-close-checklist.md` 1~9 항목을 순서대로 점검한다.
- 항목별 충족 여부는 Evidence(근거 파일/내용) 기준으로 판단한다.

3. Audit Template 기록
- `context/docs/result/task-close-audit-template.md`를 복사해 현재 task 기준으로 작성한다.
- 9개 항목 PASS/FAIL, 근거, Failed Items, Follow-up, Decision/Pitfall Review Summary를 기입한다.
- `Overall Verdict`를 반드시 기록한다.

4. 미충족 항목 처리
- FAIL 항목이 하나라도 있으면 `DONE` 처리 금지.
- 즉시 조치 가능하면 보완 후 재점검한다.
- 즉시 해결 불가하면 후속 task를 생성하고 현재 task 상태를 `BLOCKED` 또는 `IN_PROGRESS`로 유지한다.

5. 문서 반영
- `docs/answer/task-xxx-answer.md`, `docs/result/task-xxx-result.md`, `summary.md`, `context.md`, `tasks/task-xxx.md`를 최신 상태로 갱신한다.

## Pass Criteria
- Checklist 9개 항목 전부 충족
- Audit Template의 `Overall Verdict = PASS`
- DoD 조건 충족(Answer/Result/Summary/기록 검토)

## Fail Criteria
- Checklist 항목 1개 이상 미충족
- `Overall Verdict` 미기록 또는 FAIL
- decisions/pitfalls 검토 결과 누락

## Operational Notes
- 가이드는 RULES와 충돌할 수 없으며, RULES 변경 시 본 가이드를 동기화한다.
- 가이드 보완 필요 시 별도 task를 생성해 변경 이력을 남긴다.
