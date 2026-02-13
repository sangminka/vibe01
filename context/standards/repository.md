## Scope

- Repository는 **DB 접근만 담당**한다.
- 비즈니스 로직은 Repository에 포함하지 않는다.
- 트랜잭션 관리는 Service 계층에서 수행한다.
- JPA 표준(EntityManager + JPQL)만 사용한다.
- Hibernate Session/unwrap 사용을 금지한다.

---

## Repository Responsibility Policy

- Repository는 조회/저장/삭제만 수행한다.
- 도메인 규칙, 권한 검사, 상태 판단 로직을 포함하지 않는다.
- 트랜잭션 애너테이션(`@Transactional`)을 Repository에 작성하지 않는다.

금지:

- Controller에서 EntityManager 직접 사용
- Repository에서 서비스 규칙 수행
- Repository 내부 try-catch로 예외 은닉

---

## Class Structure Policy

- 위치: 도메인 패키지 하위
- 이름: `{Entity}Repository`
- 어노테이션: `@Repository`
- 의존성 주입: `private final EntityManager em`
- 생성자 주입만 허용 (`@RequiredArgsConstructor` 권장)

---

## Return Type Policy

- 단건 조회: `Optional<T>`
- 다건 조회: `List<T>`
- 저장: `T` 반환
- 삭제: `void`

금지:

- null 반환
- Optional.ofNullable(null) 사용
- getSingleResult() 사용

---

## Persistence Policy

- 신규 저장: `em.persist(entity)`
- 수정: 영속 상태에서 dirty checking 사용
- `em.merge()`는 기본 패턴에서 금지 (특수 케이스 제외)

---

## Delete Policy

- `em.remove()`는 영속 상태 엔티티에만 적용한다.
- ID 기반 삭제는 조회 후 remove 수행한다.
- 대량 삭제는 JPQL bulk delete로 처리한다.

금지:

- 루프 기반 대량 remove
- detached 상태 엔티티 remove 시도

---

## Query Construction Policy

- JPQL만 사용한다.
- named parameter(`:id`)만 허용한다.
- 필요한 연관만 `join fetch` 사용한다.
- 화면/응답에 즉시 필요한 경우에만 fetch join 허용한다.

금지:

- 위치 기반 파라미터(?1)
- 무분별한 fetch join
- N+1 방치

---

## Single Result Handling Policy

- `getSingleResult()` 사용 금지
- `getResultList()` 후 Optional 처리

예시 정책 흐름:

1. `List<T> result = query.getResultList();`
2. `if (result.isEmpty()) return Optional.empty();`
3. `return Optional.of(result.get(0));`

---

## Bulk Operation Policy

- 대량 수정/삭제는 JPQL bulk query 사용
- bulk query 실행 후 영속성 컨텍스트 정합성 확인
- bulk 수행은 Service 계층에서 트랜잭션 경계 내 수행

---

## Exception Policy

- Repository에서 catch(Exception) 금지
- 결과 없음은 Optional.empty로 표현
- 비정상 상황은 그대로 상위로 전파

---

## Separation of Concern Policy

- Repository는 DB 계층
- Service는 트랜잭션/비즈니스 흐름 계층
- Controller는 요청/응답 계층
- 계층 간 역할 침범 금지

---

## Repository Creation Checklist

새 Repository 생성 시 아래 조건을 모두 충족해야 한다:

- [ ] `@Repository` 사용
- [ ] EntityManager 사용
- [ ] `@Transactional` 미사용
- [ ] Optional 반환 규칙 준수
- [ ] getSingleResult 미사용
- [ ] merge 미사용 (기본 패턴)
- [ ] named parameter 사용
- [ ] 비즈니스 로직 없음
- [ ] Hibernate unwrap 미사용
