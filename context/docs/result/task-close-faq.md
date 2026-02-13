# Task Close FAQ

## Q1. 체크리스트는 언제 적용하나요?
- A. NORMAL Phase task를 `DONE`으로 전환하기 직전에 적용합니다.
- Reference: `context/RULES.md`, `context/docs/result/task-close-checklist.md`

## Q2. 체크리스트 항목 중 하나라도 FAIL이면 DONE 처리 가능한가요?
- A. 불가능합니다. FAIL 항목이 있으면 즉시 보완 후 재점검하거나 후속 task를 생성해야 합니다.
- Reference: `context/docs/result/task-close-ops-guide.md`

## Q3. audit template의 `Overall Verdict`가 왜 필요한가요?
- A. 항목별 점검 결과를 단일 최종 판정(PASS/FAIL)으로 고정해 자동화/추적 시 모호성을 제거하기 위해 필요합니다.
- Reference: `context/docs/result/task-close-audit-template.md`

## Q4. decisions/pitfalls에 항상 새 기록을 남겨야 하나요?
- A. 항상 신규 기록이 필요한 것은 아닙니다. 다만 "검토했고 신규 추가 없음" 여부는 반드시 기록해야 합니다.
- Reference: `context/RULES.md`, `context/docs/result/task-close-checklist.md`

## Q5. checklist/template/ops-guide/handbook 내용이 충돌하면 무엇을 우선하나요?
- A. 우선순위는 `RULES.md` > `task-close-handbook.md` > `task-close-ops-guide.md` > `task-close-checklist.md`/`task-close-audit-template.md`입니다.
- 충돌이 확인되면 별도 task를 만들어 동기화 작업을 수행합니다.

## Q6. summary/context 업데이트를 놓쳤다면 어떻게 하나요?
- A. DONE 확정을 취소하고 `summary.md`, `context.md`를 먼저 최신화한 뒤 checklist를 재점검합니다.
- Reference: `context/RULES.md`, `context/docs/result/task-close-checklist.md`

## Q7. 예외적으로 빠르게 종료해야 할 때 일부 절차를 생략할 수 있나요?
- A. 생략할 수 없습니다. 예외 필요 시에도 별도 task를 생성해 규칙 변경을 먼저 반영해야 합니다.
- Reference: `context/RULES.md`

## Q8. 신규 참여자는 어떤 순서로 문서를 보면 되나요?
- A. `RULES.md` -> `task-close-handbook.md` -> `task-close-checklist.md` -> `task-close-audit-template.md` -> `task-close-audit-sample.md` 순으로 확인하면 됩니다.
- Reference: `context/docs/result/task-close-handbook.md`
