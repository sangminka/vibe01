# Project Initial Template – Vibe Coding Standard

이 문서는 모든 프로젝트의 **초기 템플릿**이며,  
언어·프레임워크·주제와 무관하게 **동일하게 적용된다**.

---

## 📁 기본 디렉터리 구조

```text
project-root/
└─ context/
   ├─ RULES.md
   ├─ context.md
   ├─ summary.md
   ├─ decisions.md
   ├─ pitfalls.md
   ├─ README.md
   ├─ tasks/
   │  ├─ task-001.md
   │  └─ task-002.md
   └─ docs/
      ├─ answer/
      │  └─ task-002-answer.md
      └─ result/
         ├─ project-overview.md
         └─ task-002-result.md
모든 .md 문서는 반드시 context/ 디렉터리에서 시작한다.

1️⃣ RULES.md (절대 규칙)
# Vibe Coding Rules

## Core Principles
1. 모든 작업은 task 단위로 수행한다.
2. task 없는 작업은 수행하지 않는다.
3. 모든 결과물은 문서(.md)로 남긴다.
4. summary.md 업데이트 없이는 작업 완료로 인정하지 않는다.
## Task Execution Rules (중요)
- 동시에 여러 task를 진행하지 않는다.
- 현재 task가 DONE 되기 전까지 다음 task를 생성하지 않는다.
- task는 예측용이 아니라 실행용이다.
- 모든 task는 최소 1개의 실제 생성 또는 수정되는 파일을 가진다.
- Expected Output에 실제 파일 경로가 없으면 해당 task는 실행 불가 상태로 간주한다.
## Task Granularity Rules (작업 쪼개기 기준)
### 기본 원칙
- Task는 하나의 사용자 가치 또는 기능 단위여야 한다.
- 1 Task는 2~6시간 내 완료 가능한 크기를 목표로 한다.
- Task는 설명이 아니라 실행과 완료를 목적으로 한다.

### 반드시 쪼개야 하는 경우
- Acceptance Criteria가 5개를 초과할 때
- API / DB / UI / 인증 로직이 한 task에 섞일 때
- 설계 + 구현 + 테스트를 한 번에 끝내려 할 때
- 선행 의존 Task가 2개 이상일 때
- task 설명이 길어지고 TODO가 늘어날 때

### 쪼개는 우선 기준
1. 사용자 플로우 단위
2. 도메인 단위
3. 기술 리스크 단위
4. 산출물 단위 (ERD, API 계약, 정책 문서 등)
## Bootstrap Phase (초기 1회 실행)
- Task 001은 BOOTSTRAP Phase로 분류한다.
- BOOTSTRAP Phase의 목적은 프로젝트 기준 문서를 최초 1회 생성하는 것이다.
- BOOTSTRAP Phase에서는 answer/result 문서 생성을 생략할 수 있다.
- Task 002부터는 NORMAL Phase 규칙을 따른다.
## Initial Artifacts (Bootstrap Outputs)
- 위 Initial Artifacts는 BOOTSTRAP Phase에서 한 번의 실행으로 생성 가능하다.
프로젝트 시작 시 반드시 생성되는 문서:

- context/context.md
- context/summary.md
- context/docs/result/project-overview.md
## Mandatory Flow
1. task 작성
2. 질문 / 요구사항 답변 생성
3. docs/answer/{task}-answer.md 생성 (NORMAL Phase)
4. docs/result/{task}-result.md로 정제 (NORMAL Phase)
5. summary.md 반영
## Definition of Done (공통)
아래 조건을 모두 만족해야 task는 DONE이다.

- task 상태가 DONE
- (NORMAL Phase) docs/answer 문서 생성 완료
- (NORMAL Phase) docs/result 문서 생성 완료
- summary.md 업데이트 완료
- decisions.md / pitfalls.md 기록 필요 여부 검토 완료
## Rule Violation Protocol
- task 없이 질문 → task 재작성 요구
- summary 미갱신 → 작업 미완료 처리
- 규칙 무시 요청 → 작업 거부 또는 재정렬
## Scope
- 본 규칙은 현재 프로젝트뿐 아니라
  모든 신규 프로젝트에 동일 적용한다.
2️⃣ context.md (컨텍스트 복구 문서)
# Project Context

## Project Goal
- 이 프로젝트의 목적 한 줄 요약

## Current Stage
- 지금 무엇을 진행 중인지

## Tech Stack
- Language:
- Framework:
- Core Concepts:

## Working Rules (Summary)
- Task 기반 작업
- 문서 중심 진행
- summary 기준 컨텍스트 복구

## Next Task
- 다음 task 번호 및 주제
3️⃣ summary.md (최상위 요약, 단일 진실 원천)
# Project Summary

## What is this project?
- 프로젝트 목적 요약

## How we work
- Vibe Coding Rules 기반
- task → answer → result → summary 흐름

## Completed Tasks
- task-001: Bootstrap completed
- task-002: xxx

## Current Focus
- 현재 집중 중인 작업 (항상 1개)

## Next
- 다음 task 번호 및 내용
summary.md는 **프로젝트의 단일 진실 원천(Single Source of Truth)**이다.

4️⃣ task 문서 템플릿 (tasks/task-001.md)
# Task 001

## Phase
- 기본값: NORMAL
- 예외: Task 001은 BOOTSTRAP

## Status
TODO | IN_PROGRESS | DONE | BLOCKED

## Objective
- 이 작업의 목적 (명확하고 단일해야 함)

## Input
- 기준 문서 (필수):
  - 예: context/Template.md
  - 예: context/SKILL.md
- 추가 요구사항 (선택)

## Expected Output
- 반드시 실제 파일 경로를 명시한다.
  - 예: context/docs/result/project-overview.md
  - 예: context/summary.md
5️⃣ answer 문서 템플릿 (docs/answer/task-001-answer.md)
# Task 001 - Answer

- 질문에 대한 원본 답변
- 설명
- 코드
- 판단 근거
6️⃣ result 문서 템플릿 (docs/result/task-001-result.md)
# Task 001 - Result

## Key Concept
- 정제된 핵심 개념

## Structure
- 논리적으로 정리된 내용
- 실무/학습에 바로 사용 가능해야 함

## Takeaway
- 한 줄 요약
7️⃣ decisions.md (의사결정 기록)
# Decisions Log

## [YYYY-MM-DD] 결정 제목
- 선택한 것:
- 이유:
- 버린 대안:
“왜 이렇게 했는지”를 미래의 나에게 설명하기 위한 문서

8️⃣ pitfalls.md (실수 기록)
# Pitfalls & Fixes

## 문제
- 발생한 증상

## 원인
- 실제 원인

## 해결
- 해결 방법

## 교훈
- 다음에 피하는 방법
9️⃣ README.md (외부 공개용)
# Project Name

## Description
- 프로젝트 목적

## Tech Stack
- 사용 기술

## Working Style
- Task 기반
- 문서 중심
```
