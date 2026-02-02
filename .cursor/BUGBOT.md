# Bugbot 리뷰 규칙

## 프로젝트 개요
- **스택**: Kotlin 2.x + Spring Boot 4.x
- **보안**: Spring Security + OAuth2 Client (Google 로그인)
- **구조**: `src/main/kotlin/com/example/demo/` 하위 단일 모듈

## 검토 시 유의사항

### Kotlin
- Kotlin 코딩 컨벤션 준수 (네이밍, 들여쓰기)
- `@AuthenticationPrincipal` 사용 시 null 가능성 검토
- JSR-305 strict 모드 활용 (`@Nullable`, `@Nonnull`)

### Spring Security
- 인증/인가 경로 설정 검토 (`permitAll`, `authenticated`)
- OAuth2 콜백 경로 (`/oauth2/**`, `/login/**`) 보안 처리
- 로그아웃 흐름: `logoutSuccessUrl`, CSRF 처리 여부

### API·컨트롤러
- `/user` 등 인증 필수 엔드포인트에 `@AuthenticationPrincipal` 적용 여부
- principal null 체크 (OAuth2User 미인증 시 NPE 방지)
- 민감 정보 노출 여부 (에러 메시지, 스택 트레이스 등)

### 설정·환경
- `application.yml`에 민감 정보 하드코딩 여부 (환경 변수/시크릿 사용 권장)
- OAuth2 `client-id`, `client-secret` 노출 위험

### 일반
- 의존성 버전 호환성
- 테스트 커버리지 및 시나리오 검증
- 예외 처리 및 로깅 방식
