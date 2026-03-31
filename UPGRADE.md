# Upgrade Guide: Spring Boot 2.6.3 → 3.2.5 (Java 17)

## Overview

This document describes all breaking changes addressed during the upgrade from Spring Boot 2.6.3 (Java 11) to Spring Boot 3.2.5 (Java 17).

## Build Infrastructure

| Component | Before | After |
|---|---|---|
| Java | 11 | 17 |
| Spring Boot | 2.6.3 | 3.2.5 |
| Gradle Wrapper | 7.4 | 8.5 |
| spring-dependency-management | 1.0.11.RELEASE | 1.1.5 |
| DGS Codegen Plugin | 5.0.6 | 6.0.3 |
| Spotless Plugin | 6.2.1 | 6.25.0 |
| JaCoCo | 0.8.7 | 0.8.11 |

## Dependency Upgrades

| Dependency | Before | After | Notes |
|---|---|---|---|
| MyBatis Spring Boot | 2.2.2 | 3.0.3 | Jakarta EE 9+ compatible |
| Netflix DGS | 4.9.21 (`graphql-dgs-spring-boot-starter`) | 8.5.0 (`graphql-dgs-spring-graphql-starter`) | New Spring GraphQL integration starter |
| jjwt | 0.11.2 | 0.12.5 | Breaking API changes |
| joda-time | 2.10.13 | 2.12.7 | |
| SQLite JDBC | 3.36.0.3 | 3.45.3.0 | |
| Rest Assured | 4.5.1 | 5.4.0 | |
| Mockito | 4.0.0 | 5.2.0 | |

## Breaking Changes

### 1. Jakarta EE 9+ Namespace Migration (`javax.*` → `jakarta.*`)

All non-JDK `javax.*` imports were migrated to `jakarta.*`:

- `javax.servlet.*` → `jakarta.servlet.*` (JwtTokenFilter)
- `javax.validation.*` → `jakarta.validation.*` (20+ files)

**Not migrated** (JDK packages): `javax.crypto.*`, `javax.net.*`, `javax.sql.*`

### 2. Spring Security Rewrite

`WebSecurityConfigurerAdapter` was removed in Spring Security 6. The security configuration was completely rewritten:

- Removed `extends WebSecurityConfigurerAdapter`
- `configure(HttpSecurity)` → `@Bean SecurityFilterChain securityFilterChain(HttpSecurity)`
- `.csrf().disable().and()` → `.csrf(AbstractHttpConfigurer::disable)`
- `.cors().and()` → `.cors(cors -> cors.configurationSource(...))`
- `.authorizeRequests()` → `.authorizeHttpRequests()`
- `.antMatchers()` → `.requestMatchers()`
- `.and()` chaining → lambda DSL
- `setAllowedOrigins(["*"])` → `setAllowedOriginPatterns(["*"])`

### 3. JWT Library (jjwt 0.11.2 → 0.12.5)

The jjwt API underwent significant changes:

- `SignatureAlgorithm` enum removed; `Keys.hmacShaKeyFor()` auto-selects algorithm by key length
- `Jwts.builder().setSubject()/.setExpiration()` → `.subject()/.expiration()`
- `Jwts.parserBuilder().setSigningKey().build().parseClaimsJws()` → `Jwts.parser().verifyWith().build().parseSignedClaims()`
- `.getBody()` → `.getPayload()`

### 4. Netflix DGS 4.x → 8.x

- Starter artifact changed: `graphql-dgs-spring-boot-starter` → `graphql-dgs-spring-graphql-starter`
- `DataFetcherExceptionHandler.onException()` → `handleException()` returning `CompletableFuture<DataFetcherExceptionHandlerResult>`
- `graphql.relay.PageInfo` no longer compatible with generated `io.spring.graphql.types.PageInfo`; switched to using the generated type builders directly
- Added `spring.graphql.schema.inspection.enabled=false` to disable Spring GraphQL's Connection type inspection (DGS handles connections natively)

### 5. Spring Framework 6 API Changes

- `ResponseEntityExceptionHandler.handleMethodArgumentNotValid()` signature changed: `HttpStatus` → `HttpStatusCode`

### 6. Selenium WebDriverWait

- `new WebDriverWait(driver, long)` → `new WebDriverWait(driver, Duration.ofSeconds(long))`

## Configuration Changes

Added to `application.properties`:
```properties
# Disable Spring GraphQL schema inspection (DGS handles connections natively)
spring.graphql.schema.inspection.enabled=false
```

## Verification

- ✓ `./gradlew compileJava` — all sources compile with Java 17
- ✓ `./gradlew compileTestJava` — all test sources compile
- ✓ `./gradlew spotlessCheck` — code formatting passes
- ✓ `./gradlew test` — all 68 unit/integration tests pass
