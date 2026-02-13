# Decisions Log

## [2026-02-10] 의사결정/실수 기록 체계 도입

- 선택한 것:
  - `context/decisions.md`와 `context/pitfalls.md`를 프로젝트 기본 운영 문서로 채택
- 이유:
  - task 수행 중 판단 근거와 재발 방지 지식을 누적해 컨텍스트 복구 품질을 높이기 위해
- 버린 대안:
  - summary.md에 단문으로만 기록하는 방식 (검색성과 추적성이 떨어짐)

## [2026-02-10] task-015 baseline 고정 및 Execution Mode 전환

- 선택한 것:
  - 운영 기준 baseline을 `task-015` 시점으로 고정
  - 프로젝트를 Execution Mode로 전환
  - 다음 task부터 실행 task만 허용
- 이유:
  - 운영 프레임워크는 `task-015` 기준으로 충분히 안정화되었고, 이후에는 실제 실행 가치에 집중하기 위해
- 버린 대안:
  - 운영 문서 확장 task를 계속 누적하는 방식
