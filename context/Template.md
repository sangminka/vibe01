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
      │  └─ task-001-answer.md
      └─ result/
         └─ task-001-result.md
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

## Mandatory Flow
1. task 작성
2. 질문/요구사항 답변 생성
3. answer.md 생성
4. result.md로 정제
5. summary.md 반영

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
대화 히스토리가 사라져도
이 파일 하나로 현재 상태를 즉시 파악할 수 있어야 한다.

3️⃣ summary.md (최상위 요약, 단일 진실 원천)
# Project Summary

## What is this project?
- 프로젝트 목적 요약

## How we work
- Vibe Coding Rules 기반
- task → answer → result → summary 흐름

## Completed Tasks
- task-001: xxx
- task-002: xxx

## Current Focus
- 현재 집중 중인 작업 (항상 1개)

## Next
- 다음 task 번호 및 내용
summary.md는 **프로젝트의 단일 진실 원천(Single Source of Truth)**이다.

4️⃣ task 문서 템플릿 (tasks/task-001.md)
# Task 001

## Status
TODO | IN_PROGRESS | DONE | BLOCKED

## Objective
- 이 작업의 목적

## Input
- 질문 / 요구사항

## Expected Output
- 생성되어야 할 result 문서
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
```
