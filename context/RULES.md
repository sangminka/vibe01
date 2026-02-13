# Vibe Coding Rules

## Core Principles

1. 모든 작업은 task 단위로 수행한다.
2. task 없는 작업은 수행하지 않는다.
3. 모든 결과물은 문서(.md)로 남긴다.
4. summary.md 업데이트 없이는 작업 완료로 인정하지 않는다.

## Task Execution Rules

- 동시에 여러 task를 진행하지 않는다.
- 현재 task가 DONE 되기 전까지 다음 task를 생성하지 않는다.
- task는 예측용이 아니라 실행용이다.
- 모든 task는 최소 1개의 실제 생성 또는 수정되는 파일을 가진다.
- Expected Output에 실제 파일 경로가 없으면 해당 task는 실행 불가 상태로 간주한다.

## Execution Mode Policy

- 운영 기준 baseline은 `task-015`로 고정한다.
- 현재 프로젝트는 Execution Mode를 기본 모드로 사용한다.
- `task-016` 이후 문서는 reference 성격으로 유지하며, 운영 확장의 기본 근거는 `task-015` baseline을 따른다.
- 다음 task부터는 실행 task(실제 실행 가치/산출물 중심)만 허용한다.

## Approval Handling Policy

- 사용자 승인/인증이 필요한 작업은 에이전트가 먼저 자동으로 승인 요청 흐름을 실행한다.
- 승인 필요 작업에서 사용자에게 먼저 설명만 하고 대기하지 않는다.
- 권한/승인 오류가 발생하면 같은 작업을 승인 요청 포함 형태로 즉시 재시도한다.
- 승인된 범위 내에서 작업을 끝까지 진행하고 결과를 문서에 반영한다.
- 플랫폼 보안 정책상 `Do you want to run this command?` / `Do you want to make these changes?` 확인 버튼 클릭은 사용자 액션이 필요하며, 에이전트가 대리 클릭할 수 없다.
- 에이전트는 위 팝업 자체를 자동으로 "승인"할 수는 없고, 승인 요청을 자동 발행하는 것까지가 자동 처리 범위다.
- 반복되는 명령 유형은 `prefix_rule` 사전 승인을 우선 확보해 승인 팝업 발생을 최소화한다.
- 동일 작업을 여러 번 실행할 가능성이 있으면 첫 승인 요청에서 재사용 가능한 `prefix_rule`을 함께 요청한다.
- 명령 prefix가 달라지면(예: `powershell` vs 절대경로 `powershell.exe`, 다른 인자 조합) 별도 승인으로 인식될 수 있으므로 실행 포맷을 고정한다.
- 파일 수정은 가능한 한 배치해서 수행해 `Do you want to make these changes?` 팝업 횟수를 최소화한다.
- 승인 실패 후 재시도 시에는 기존과 동일 명령 세그먼트/포맷을 유지해 중복 승인 요청을 줄인다.

## Task Granularity Rules

- Task는 하나의 사용자 가치 또는 기능 단위여야 한다.
- 1 Task는 2~6시간 내 완료 가능한 크기를 목표로 한다.
- Task는 설명이 아니라 실행과 완료를 목적으로 한다.

## Standards

- Controller 규칙: `context/standards/controller.md`
- Repository 규칙: `context/standards/repository.md`
- Service 규칙: `context/standards/service.md`

## Mandatory Flow

1. task 작성
2. 질문/요구사항 답변 생성
3. docs/answer/{task}-answer.md 생성 (NORMAL Phase)
4. docs/result/{task}-result.md로 정제 (NORMAL Phase)
5. summary.md 반영

## Task Close Checklist Integration

- NORMAL Phase task를 DONE으로 전환하기 직전에 `context/docs/result/task-close-checklist.md`를 반드시 적용한다.
- 체크리스트의 모든 항목(현재 9개)을 충족하지 못하면 해당 task는 DONE 처리할 수 없다.
- 체크리스트 적용 결과는 `context/tasks/task-xxx.md`의 `Execution Notes` 또는 `docs/answer/task-xxx-answer.md`에 남겨야 한다.
- 체크리스트는 운영 표준 문서이며, 보완이 필요하면 별도 task를 생성해 갱신한다.

## Definition of Done

- task 상태가 DONE
- (NORMAL Phase) docs/answer 문서 생성 완료
- (NORMAL Phase) docs/result 문서 생성 완료
- summary.md 업데이트 완료
- decisions.md / pitfalls.md 기록 필요 여부 검토 완료
- task-close-checklist 적용 결과 기록 완료

