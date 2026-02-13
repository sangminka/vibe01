# Task Close Handbook

## Purpose
- task 종료 검증 체계의 핵심 문서를 하나로 묶어 운영 진입점과 참조 순서를 단일화한다.

## Components
- Rules Anchor
  - `context/RULES.md`
  - 체크리스트 적용 의무, DONE 판정 규칙, 기록 의무의 최상위 기준
- Checklist
  - `context/docs/result/task-close-checklist.md`
  - 종료 직전 9개 필수 항목 점검 기준
- Audit Template
  - `context/docs/result/task-close-audit-template.md`
  - 항목별 PASS/FAIL, 근거, Overall Verdict 기록 포맷
- Ops Guide
  - `context/docs/result/task-close-ops-guide.md`
  - 실행 순서, FAIL 처리, 후속 task 생성 기준
- Audit Sample
  - `context/docs/result/task-close-audit-sample.md`
  - PASS 사례 기반 실전 작성 예시

## Standard Workflow
1. 현재 task `Input` 문서 검토
2. Checklist 9항목 점검
3. Audit Template 작성 및 Overall Verdict 기록
4. FAIL 항목 처리(즉시 보완 또는 후속 task 생성)
5. answer/result/summary/context/task 문서 반영
6. 최종 DONE 판정

## Pass/Fail Policy
- PASS 조건
  - checklist 9개 항목 전부 충족
  - audit template의 Overall Verdict = PASS
  - RULES Definition of Done 전부 충족
- FAIL 조건
  - checklist 미충족 항목 존재
  - Overall Verdict 미기록 또는 FAIL
  - decisions/pitfalls 검토 결과 누락

## Document Update Rule
- RULES 변경 시 checklist/ops-guide/handbook 동기화 필수
- checklist 항목 변경 시 audit template/samples 동기화 필수
- 동기화 작업은 별도 task로 수행하고 answer/result/summary에 변경 근거를 남긴다.

## Onboarding Quick Start
1. `context/RULES.md` 읽기
2. `context/docs/result/task-close-checklist.md` 확인
3. `context/docs/result/task-close-audit-template.md` 복사해 현재 task 기준 작성
4. `context/docs/result/task-close-ops-guide.md` 절차대로 완료 처리
5. 필요 시 `context/docs/result/task-close-audit-sample.md`를 참조해 작성 품질 점검
