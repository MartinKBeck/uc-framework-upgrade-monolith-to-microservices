# Upgrade Guide: Java 11 + Spring Boot 2.6.3 → Java 17 + Spring Boot 3.2.5

This document lists every breaking change introduced by the upgrade and how it was resolved.

---

## 1. Java Version

| Before | After |
|--------|-------|
| Java 11 | Java 17 |

- `.java-version` updated from `11` to `17`.
- `sourceCompatibility` and `targetCompatibility` in `build.gradle` changed from `'11'` to `'17'`.

---

## 2. Gradle Wrapper

| Before | After |
|--------|-------|
| Gradle 7.4 | Gradle 8.7 |

Spring Boot 3.2 requires Gradle 7.6.3+ or 8.4+. Updated `gradle-wrapper.properties` to Gradle 8.7.

---

## 3. Spring Boot & Dependency Management Plugins

| Dependency | Before | After |
|------------|--------|-------|
| `org.springframework.boot` | 2.6.3 | 3.2.5 |
| `io.spring.dependency-management` | 1.0.11.RELEASE | 1.1.5 |

---

## 4. Jakarta EE Namespace Migration (`javax.*` → `jakarta.*`)

Spring Boot 3.x requires Jakarta EE 9+ APIs. All `javax.validation.*` and `javax.servlet.*` imports were migrated to `jakarta.validation.*` and `jakarta.servlet.*` respectively.

**Exception:** `javax.crypto.*` is part of the JDK (not Jakarta EE) and remains unchanged.

### Files changed (19 files)

| File | Change |
|------|--------|
| `JwtTokenFilter.java` | `javax.servlet.*` → `jakarta.servlet.*` |
| `CustomizeExceptionHandler.java` | `javax.validation.*` → `jakarta.validation.*` |
| `ArticlesApi.java` | `javax.validation.Valid` → `jakarta.validation.Valid` |
| `ArticleApi.java` | `javax.validation.Valid` → `jakarta.validation.Valid` |
| `UsersApi.java` | `javax.validation.*` → `jakarta.validation.*` |
| `CommentsApi.java` | `javax.validation.*` → `jakarta.validation.*` |
| `CurrentUserApi.java` | `javax.validation.Valid` → `jakarta.validation.Valid` |
| `NewArticleParam.java` | `javax.validation.constraints.*` → `jakarta.validation.constraints.*` |
| `ArticleCommandService.java` | `javax.validation.Valid` → `jakarta.validation.Valid` |
| `DuplicatedArticleConstraint.java` | `javax.validation.*` → `jakarta.validation.*` |
| `DuplicatedArticleValidator.java` | `javax.validation.*` → `jakarta.validation.*` |
| `UserService.java` | `javax.validation.*` → `jakarta.validation.*` |
| `RegisterParam.java` | `javax.validation.*` → `jakarta.validation.*` |
| `UpdateUserParam.java` | `javax.validation.constraints.*` → `jakarta.validation.constraints.*` |
| `DuplicatedUsernameConstraint.java` | `javax.validation.*` → `jakarta.validation.*` |
| `DuplicatedUsernameValidator.java` | `javax.validation.*` → `jakarta.validation.*` |
| `DuplicatedEmailConstraint.java` | `javax.validation.*` → `jakarta.validation.*` |
| `DuplicatedEmailValidator.java` | `javax.validation.*` → `jakarta.validation.*` |
| `UserMutation.java` | `javax.validation.ConstraintViolationException` → `jakarta.validation.ConstraintViolationException` |
| `GraphQLCustomizeExceptionHandler.java` | `javax.validation.*` → `jakarta.validation.*` |

---

## 5. Spring Security (WebSecurityConfig.java)

`WebSecurityConfigurerAdapter` was removed in Spring Security 6.x.

### Breaking changes

| Before (Spring Security 5.x) | After (Spring Security 6.x) |
|-------------------------------|-------------------------------|
| `extends WebSecurityConfigurerAdapter` | Removed; use `@Bean SecurityFilterChain` |
| `@Override configure(HttpSecurity)` | `@Bean SecurityFilterChain securityFilterChain(HttpSecurity)` |
| `http.cors()` | `http.cors(Customizer.withDefaults())` |
| `http.csrf().disable()` | `http.csrf(csrf -> csrf.disable())` |
| `.authorizeRequests()` | `.authorizeHttpRequests()` |
| `.antMatchers(...)` | `.requestMatchers(...)` |
| `CorsConfiguration.setAllowedOrigins(asList("*"))` | `CorsConfiguration.setAllowedOriginPatterns(asList("*"))` |

---

## 6. JWT Library (jjwt)

| Before | After |
|--------|-------|
| jjwt 0.11.2 | jjwt 0.12.5 |

### Breaking API changes in `DefaultJwtService.java`

| Before (0.11.x) | After (0.12.x) |
|------------------|-----------------|
| `SignatureAlgorithm.HS512` | Removed; `signWith(key)` auto-detects algorithm |
| `new SecretKeySpec(bytes, algo)` | `Keys.hmacShaKeyFor(bytes)` |
| `Jwts.builder().setSubject(...)` | `Jwts.builder().subject(...)` |
| `Jwts.builder().setExpiration(...)` | `Jwts.builder().expiration(...)` |
| `Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token)` | `Jwts.parser().verifyWith(key).build().parseSignedClaims(token)` |
| `claimsJws.getBody().getSubject()` | `claimsJws.getPayload().getSubject()` |

---

## 7. Spring MVC Exception Handler

In `CustomizeExceptionHandler.java`, the `handleMethodArgumentNotValid` override signature changed:

| Before | After |
|--------|-------|
| `HttpStatus status` parameter | `HttpStatusCode status` parameter |

Import changed from `org.springframework.http.HttpStatus` to `org.springframework.http.HttpStatusCode`.

---

## 8. Netflix DGS Framework

| Before | After |
|--------|-------|
| `graphql-dgs-spring-boot-starter:4.9.21` | `graphql-dgs-spring-boot-starter:8.5.6` |
| `com.netflix.dgs.codegen` plugin 5.1.17 | `com.netflix.dgs.codegen` plugin 6.2.1 |

### Breaking changes

| Change | Details |
|--------|---------|
| `DataFetcherExceptionHandler.onException()` removed | Replaced with `handleException()` returning `CompletableFuture<DataFetcherExceptionHandlerResult>` |
| `graphql.relay.DefaultPageInfo` type mismatch | DGS codegen now generates its own `PageInfo` type; switched to `io.spring.graphql.types.PageInfo` with builder pattern |
| `graphql.relay.DefaultConnectionCursor` no longer needed | Cursor values set directly as `String` on the generated `PageInfo` builder |

---

## 9. Other Dependency Upgrades

| Dependency | Before | After |
|------------|--------|-------|
| MyBatis Spring Boot Starter | 2.2.2 | 3.0.3 |
| Joda-Time | 2.10.13 | 2.12.7 |
| SQLite JDBC | 3.36.0.3 | 3.45.3.0 |
| Rest Assured | 4.5.1 | 5.4.0 |
| Mockito | 4.3.1 | 5.11.0 |
| Jacoco | 0.8.7 | 0.8.11 |
| Spotless | 6.2.1 | 6.25.0 |

---

## 10. Selenium / WebDriver (Test Only)

In `BasePage.java`, the `WebDriverWait` constructor changed:

| Before | After |
|--------|-------|
| `new WebDriverWait(driver, long)` | `new WebDriverWait(driver, Duration.ofSeconds(long))` |

This is due to Selenium 4.x requiring `java.time.Duration` instead of a raw `long`.

---

## Pre-existing Issues (Not Caused by Upgrade)

- **Jacoco coverage threshold**: The project enforces 80% instruction coverage but only achieves ~33%. This was already failing before the upgrade and is unrelated to these changes.
