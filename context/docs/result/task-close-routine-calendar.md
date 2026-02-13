# Task Close Routine Calendar

## Purpose
- 종료 점검 문서 세트 운영 루틴을 정기적으로 실행하고 기록 누락을 방지한다.

## Routine Types
- Weekly Routine
  - 주 1회 `task-close-health-check` 실행
  - 결과를 health check sample 형식으로 기록
- Change-triggered Routine
  - RULES/checklist/template/ops-guide 변경 시 즉시 점검
  - changelog 업데이트와 영향 범위 기록

## Monthly Template
### Month: `2026-02`

#### Week 1
- [x] Health Check 실행
- [x] Result 기록
- [x] Failed Checks 조치 확인
- Reviewer: codex
- Date: 2026-02-10

#### Week 2
- [ ] Health Check 실행
- [ ] Result 기록
- [ ] Changelog 반영 여부 확인
- Reviewer:
- Date:

#### Week 3
- [ ] Health Check 실행
- [ ] Result 기록
- [ ] Index/Handbook 링크 정합성 확인
- Reviewer:
- Date:

#### Week 4
- [ ] Health Check 실행
- [ ] Result 기록
- [ ] Next month 개선 task 필요 여부 검토
- Reviewer:
- Date:

## Change-triggered Checklist
- [x] 변경 문서 식별
- [x] 영향 문서 식별
- [x] health check 실행
- [x] changelog 업데이트
- [x] summary/context Next 포인터 재검토
- [x] 후속 task 필요 여부 판단

## Ownership
- 운영 담당: codex
- 백업 담당: ops-backup
- 검토 주기: 주간 + 변경 발생 시

## Completion Rule
- 월간 4회 주간 루틴 완료
- 변경 발생 시 change-triggered checklist 완료
- 미완료 항목은 다음 task로 승계
