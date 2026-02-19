# 🦆 Spring Boot 순환 참조 데모

## 📋 개요

Spring Boot에서 가장 흔한 에러 중 하나인 **순환 참조(Circular Dependency)**를 체험하고 해결하는 프로젝트입니다.

## ⚠️ 문제 상황

```
BeanCurrentlyInCreationException: Error creating bean with name 'userService':
Requested bean is currently in creation: Is there an unresolvable circular reference?
```

### 왜 발생할까?

```
UserService 생성 시작
  ↓
OrderService 필요 → OrderService 생성 시작
  ↓
UserService 필요 → 🔄 무한 루프!
```

## 🚀 실행 방법

### 1️⃣ 에러 재현하기

```bash
# 프로젝트 디렉토리로 이동
cd 01-spring-circular

# Maven 빌드 및 실행
./mvnw spring-boot:run

# 또는
mvn spring-boot:run
```

**결과**: `BeanCurrentlyInCreationException` 발생 ❌

### 2️⃣ 해결 버전 테스트하기

`DemoApplication.java`에서 import를 변경:

```java
// ❌ 문제 버전 (기본)
import com.example.demo.service.UserService;
import com.example.demo.service.OrderService;

// ✅ 해결 버전 1: @Lazy
import com.example.demo.service_fixed.UserServiceLazy;
import com.example.demo.service_fixed.OrderServiceLazy;

// ✅ 해결 버전 2: Setter 주입
import com.example.demo.service_fixed.UserServiceSetter;
import com.example.demo.service_fixed.OrderServiceSetter;
```

## 🎯 러버덕 디버깅 실습

### 단계 1: Claude Code 실행

```bash
# 프로젝트 루트에서
claude
```

### 단계 2: 에러 공유

```
BeanCurrentlyInCreationException이 발생했어요.
UserService와 OrderService를 만들었는데 실행이 안 돼요.
```

### 단계 3: 러버덕과 대화

러버덕은 **답을 주지 않습니다**. 대신 질문으로 이끕니다:

```
🦆: 오리오리~ 각 서비스가 무슨 일을 하는지, 그리고 왜 서로가 필요한지
    설명해줄 수 있어요?

나: UserService는 최근 주문을 가져와야 해서 OrderService가 필요하고,
    OrderService는 주문할 때 유저 검증이 필요해서 UserService가 필요해요

🦆: 오호~ 그 의존성 화살표를 그림으로 그린다면, 어떤 모양이 될까요?
    마치 연못에서 오리들이 서로를 따라가는 것처럼요!

나: 음... 서로를 가리키니까... 원형? 아, 순환이네!

🦆: 꽥! 맞아요! 그럼 OrderService가 유저를 검증하는 게,
    '객체가 생성되는 시점'에 꼭 필요한 건가요?
    아니면 '주문이 실제로 들어올 때'만 필요한 건가요?

나: 주문이 들어올 때만... 아! 그러면 생성자 주입이 아니라
    메서드 호출 시점에 가져오면 되겠네요!

🦆: 🎉 오리오리! 완벽해요! 스스로 핵심을 찾아냈어요!
    '생성 시점'과 '사용 시점'의 차이를 발견한 게 대단해요! ✨
```

## 💡 해결 방법

### 방법 1: @Lazy (빠른 수정)

```java
@Service
public class UserService {
    public UserService(@Lazy OrderService orderService) {
        // ...
    }
}
```

**장점**: 코드 변경 최소
**단점**: 근본 해결 아님

### 방법 2: Setter 주입 (Spring 허용)

```java
@Service
public class UserService {
    private OrderService orderService;

    @Autowired
    public void setOrderService(OrderService orderService) {
        this.orderService = orderService;
    }
}
```

**장점**: Spring이 자동 처리
**단점**: 불변성 포기

### 방법 3: 설계 개선 (권장) ⭐

```java
// UserService → OrderQueryService (읽기 전용)
// OrderService → UserValidator (검증 전용)
```

**장점**: 단방향 의존성
**단점**: 리팩토링 필요

## 📊 학습 포인트

| 항목 | ChatGPT 방식 | 러버덕 방식 |
|------|--------------|-------------|
| 소요 시간 | 30초 | 3분 |
| 이해도 | 낮음 | 높음 |
| 다음 에러 | 또 물어봄 | 스스로 해결 |
| 설계 개선 | 생각 안 함 | 자연스럽게 고민 |

## 🔗 참고 자료

- [Spring Framework 공식 문서: Circular Dependencies](https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html#beans-constructor-injection-circular)
- [Baeldung: Circular Dependencies in Spring](https://www.baeldung.com/circular-dependencies-in-spring)

## ▶️ 다음 단계

알고리즘 문제에도 러버덕 방식을 적용해보세요:
👉 `../02-algorithm/README.md`
