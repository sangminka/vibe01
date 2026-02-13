# Service 생성 룰 (Final Standard)

## 1. 기본 원칙

- Service는 비즈니스 규칙과 흐름을 담당한다.
- Service는 트랜잭션 경계를 담당한다.
- Controller는 Service를 호출만 하며, 비즈니스 로직을 가지지 않는다.
- Repository는 DB 접근만 담당하며, 비즈니스 로직을 가지지 않는다.

## 2. 인증/권한 분리 정책

- 인증(Authentication)은 Interceptor에서 처리한다.
- 권한(Authorization)은 Service에서 처리한다.
- Service는 `sessionUserId` 또는 `sessionUser`를 입력으로 받아 권한을 검증한다.
- Controller에는 권한 체크 로직을 작성하지 않는다.

## 3. 트랜잭션 규칙

- Service에서만 `@Transactional`을 사용한다.
- 조회 메서드는 `@Transactional(readOnly = true)`를 기본으로 한다.
- 생성/수정/삭제 메서드는 `@Transactional`을 사용한다.
- Repository에 `@Transactional`을 작성하지 않는다.

## 4. 예외 처리 규칙 (SSR 표준)

- Service는 HTTP 스펙에 종속된 예외를 던지지 않는다.
- `ResponseStatusException` 사용 금지 (API 전용일 때만 허용)
- Service는 프로젝트 표준 커스텀 예외를 사용한다.
- 예: `Exception404`, `Exception403`, `Exception400`, `Exception500`
- "없음"은 `Exception404`
- "권한 없음"은 `Exception403`
- "입력/도메인 규칙 위반"은 `Exception400`
- 예외 메시지는 사용자에게 보여질 수 있으므로 명확하고 짧게 작성한다.

## 5. 책임 분리 규칙

- Service가 담당하는 것:
  - 트랜잭션 관리
  - 권한 체크
  - 도메인 규칙 적용(상태 변경, 정책 검증)
  - 도메인 객체 생성/수정/삭제 흐름
  - DTO 조립(필요 시)
- Service가 담당하지 않는 것:
  - HTTP/세션 접근 (`HttpServletRequest`, `HttpSession`) 직접 사용 금지
  - 단, Controller에서 받은 `sessionUserId`/`sessionUser`를 파라미터로 받는 건 허용
  - DB 쿼리 작성(Repository 책임)
  - 화면 렌더링/템플릿 처리(뷰 책임)
  - HTML 변환/템플릿 문자열 조작 금지
  - 전체 삭제(`deleteAll`/bulk delete)를 운영 Service의 일반 공개 메서드로 노출 금지
    - 테스트 정리/관리 작업일 때만 테스트 코드 또는 별도 관리 경로에서 제한적으로 사용

## 6. DTO 처리 규칙

- Controller ↔ Service 간에는 DTO를 사용한다.
- Service는 필요 시 Response DTO를 조립해 반환한다.
- Entity를 Controller로 직접 반환하는 것을 지양한다.
- DTO 변환은 다음 중 하나로 통일한다:
  - Service 내부의 `toDto()` 메서드
  - DTO 생성자/팩토리 메서드

## 7. 메서드 네이밍 규칙

- Service는 행동/도메인 의미 중심으로 네이밍한다.
- 권장:
  - `createXxx(...)`
  - `updateXxx(...)`
  - `deleteXxx(...)`
  - `findXxx(...)`
  - `getXxxOrThrow(...)` (Optional을 숨기고 예외 흐름 통일 시)
- 금지:
  - 의미 없는 축약어
  - HTTP 중심 네이밍 (`get`, `post` 의미로 네이밍)

## 8. 표준 흐름 패턴 (권장)

### 조회(단건)

1. Repository 조회
2. 없으면 `Exception404`
3. 권한이 필요하면 `Exception403`
4. DTO 반환

### 수정/삭제

1. Repository 조회(영속 상태 확보)
2. 없으면 `Exception404`
3. 권한 체크 → `Exception403`
4. 상태 변경(dirty checking) 또는 삭제
5. 반환/리다이렉트는 Controller 책임

## 9. Service 생성 체크 (task-close-checklist에 흡수)

- [ ] 조회는 readOnly 트랜잭션 적용
- [ ] CUD는 일반 트랜잭션 적용
- [ ] 권한 체크는 Service에서 수행
- [ ] `ResponseStatusException` 등 HTTP 예외 미사용(SSR 기준)
- [ ] Controller/Repository 책임 침범 없음
- [ ] 전체 삭제 메서드 공개 범위(운영/테스트) 분리
