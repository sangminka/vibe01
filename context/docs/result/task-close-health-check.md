# Task Close Health Check

## Purpose
- 종료 점검 문서 세트가 운영 가능한 최소 상태인지 빠르게 점검한다.

## When to Run
- 신규 운영 문서 추가 직후
- RULES 변경 직후
- 주간 1회 정기 점검

## Minimum Checks
1. Core Docs 존재 확인
- `context/RULES.md`
- `context/docs/result/task-close-index.md`
- `context/docs/result/task-close-handbook.md`
- `context/docs/result/task-close-checklist.md`
- `context/docs/result/task-close-audit-template.md`
- `context/docs/result/task-close-ops-guide.md`
- `context/docs/result/task-close-faq.md`

2. Policy Alignment 확인
- RULES의 checklist 의무 규정과 handbook/ops-guide 내용이 충돌하지 않는다.
- checklist 항목 수와 audit template 구조가 일치한다.

3. Navigation Alignment 확인
- index의 링크가 현재 문서 경로와 일치한다.
- handbook의 구성요소 설명이 최신 문서 세트를 반영한다.

4. Workflow Readiness 확인
- checklist -> audit template -> verdict -> summary/context 반영 흐름이 문서상 명확하다.
- FAIL 처리 경로(즉시 보완/후속 task 생성)가 문서에 존재한다.

5. Project Pointer 확인
- `context/context.md`의 Next Task와 `context/summary.md`의 Next가 일치한다.

## Health Check Template
- Date: `YYYY-MM-DD`
- Reviewer: `name`
- Result: [ ] PASS / [ ] FAIL
- Failed Checks:
- Action Items:
- Due Date:

## Pass Criteria
- Minimum Checks 1~5 전부 충족

## Fail Handling
- FAIL 발생 시 즉시 동기화 task 생성
- 현재 운영 상태를 `summary.md` Current Focus에 명시
