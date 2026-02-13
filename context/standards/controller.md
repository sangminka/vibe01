## 1. 기본 원칙

- 본 프로젝트의 기본 Controller는 SSR(Mustache 기반)이다.
- 기본 어노테이션은 `@Controller`를 사용한다.
- `@RestController`는 API 전용 클래스에서만 사용한다.
- 화면 Controller와 API Controller를 혼합하지 않는다.
- Controller는 요청/응답 흐름 제어만 담당한다.
- 비즈니스 로직은 Service에 위임한다.

---

## 2. 인증/권한 분리 정책

- 인증(Authentication)은 **Interceptor**에서 처리한다.
- 권한(Authorization)은 **Service 계층**에서 처리한다.
- Controller에는 인증/권한 로직을 작성하지 않는다.
- Controller는 `sessionUserId` 또는 `sessionUser`를 Service로 전달만 한다.

---

## 3. 클래스 구조 규칙

- 클래스명: `{Entity}Controller`
- 생성자 주입 사용 (`@RequiredArgsConstructor` 권장)
- 필드 주입 금지
- 기본 경로는 `@RequestMapping("/{entityPlural}")` 사용

예:

```java
@Controller@RequiredArgsConstructor@RequestMapping("/products")publicclassProductController {privatefinal ProductService productService;
}
```

---

## 4. 메서드 네이밍 규칙

### 4.1 메인 페이지 전용

- `index()`는 `/` 경로에서만 사용한다.

```java
@GetMapping("/")public Stringindex() { ... }
```

---

### 4.2 엔티티 Controller 표준 네이밍

| 기능      | 메서드명       |
| --------- | -------------- |
| 목록      | `list()`       |
| 상세      | `detail()`     |
| 등록 폼   | `createForm()` |
| 등록 처리 | `create()`     |
| 수정 폼   | `updateForm()` |
| 수정 처리 | `update()`     |
| 삭제      | `delete()`     |

---

## 5. URL 매핑 규칙 (SSR Standard)

### 허용 패턴

- `GET /{entity}`
- `GET /{entity}/{id}`
- `GET /{entity}/create-form`
- `POST /{entity}/create`
- `GET /{entity}/{id}/update-form`
- `POST /{entity}/{id}/update`
- `POST /{entity}/{id}/delete`

### 금지

- `/api/**` 경로를 SSR Controller에서 사용 금지
- 동사 기반 URL (`/createProduct`) 금지
- GET 요청에서 데이터 변경 처리 금지

---

## 6. View 반환 규칙

- 반환 형식: `"entity/page"`
- 템플릿 위치: `templates/{entity}/`
- 확장자 명시 금지

예:

```java
return"product/list";return"product/detail";return"product/create-form";
```

---

## 7. 데이터 전달 규칙

- `HttpServletRequest.setAttribute()` 사용
- 목록 데이터는 `"models"` 사용
- 단건 데이터는 `"model"` 사용
- Entity 직접 노출 지양 (View 전용 DTO 사용 권장)

---

## 8. 폼 처리 규칙

- `@RequestBody` 사용 금지 (SSR Controller)
- DTO 파라미터 방식 사용
- `@Valid` 사용 가능
- Validation 처리 방식은 프로젝트 전체에서 통일
- POST 처리 후 반드시 Redirect (PRG 패턴)
- Controller 내부에서 비즈니스 로직 수행 금지

---

## 9. 계층 분리 원칙

- Controller → Service만 호출
- Service → Repository 호출
- Controller에서 Repository 직접 호출 금지
- 트랜잭션은 Service 계층에서 관리한다.
