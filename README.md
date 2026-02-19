# 🦆 러버덕 디버깅 실습 프로젝트

> "ChatGPT한테 답 받지 마세요 — AI 러버덕이 개발 실력을 키워줍니다"

## 📺 YouTube 영상

👉 [딩코딩코 채널에서 시청하기](https://www.youtube.com/@%EB%94%A9%EC%BD%94%EB%94%A9%EC%BD%94)

## 🎯 프로젝트 개요

이 프로젝트는 러버덕 디버깅(Rubber Duck Debugging)을 Claude Code로 구현한 실습용 레포지토리입니다.

일반 AI는 **답**을 주지만, 러버덕 AI는 **질문**을 합니다.
그 차이가 여러분의 개발 실력을 결정합니다.

## ⚡ 빠른 시작

### 1단계: Clone

```bash
git clone https://github.com/dingcodingco/rubber-duck-demo
cd rubber-duck-demo
```

### 2단계: CLAUDE.md 확인

```bash
cat CLAUDE.md
```

이 파일 하나가 Claude Code의 행동을 바꿉니다.

### 3단계: 데모 실행

#### 🌱 Spring Boot 순환 참조

```bash
cd 01-spring-circular
./mvnw spring-boot:run
# BeanCurrentlyInCreationException 발생 확인

# Claude Code 실행
claude
# 러버덕과 대화하며 해결
```

#### 🧮 알고리즘 최적화

```bash
cd 02-algorithm
javac TwoSumBruteForce.java && java TwoSumBruteForce
javac TwoSumOptimal.java && java TwoSumOptimal
javac TwoSumTest.java && java TwoSumTest
```

## 📁 프로젝트 구조

```
rubber-duck-demo/
│
├── CLAUDE.md                    # ⭐ 러버덕 에이전트 설정
│
├── 01-spring-circular/          # Spring Boot 순환 참조 데모
│   ├── service/
│   │   ├── UserService.java    # ❌ 문제 버전
│   │   └── OrderService.java   # ❌ 문제 버전
│   ├── service_fixed/
│   │   ├── *Lazy.java          # ✅ @Lazy 해결
│   │   └── *Setter.java        # ✅ Setter 주입 해결
│   └── README.md
│
├── 02-algorithm/                # Two Sum 알고리즘 데모
│   ├── TwoSumBruteForce.java   # ❌ O(n²) 버전
│   ├── TwoSumOptimal.java      # ✅ O(n) HashMap 버전
│   ├── TwoSumTest.java         # 성능 비교
│   └── README.md
│
└── README.md                    # 이 파일
```

## 🎓 러버덕 방식의 효과

| 지표 | 답 받기 (ChatGPT) | 러버덕 (Claude Code) |
|------|-------------------|----------------------|
| **해결 시간** | 30초 | 3분 |
| **이해도** | 20% | 90% |
| **기억 지속** | 2일 | 2주 |
| **응용력** | ❌ 다음에 또 물어봄 | ✅ 스스로 해결 |
| **면접 대응** | ❌ 설명 못 함 | ✅ 논리적 설명 가능 |

### 📊 연구 결과

- **Chi et al. (1989)**: Self-Explanation 학습자는 문제 해결력이 **2배** 높음
- **Roediger & Karpicke (2006)**: Active Recall은 기억률을 **4배** 높임
- **Harvard CS50 (2023)**: 20만 학생에게 AI 러버덕 제공, 일반 ChatGPT 사용 금지

## 🦆 러버덕이 하는 일

### ❌ 하지 않는 것 (꽥! 안 돼요!)

- 직접적인 코드 제공
- "이렇게 하세요" 식 명령
- 긴 설명 (오리는 간결해요!)
- 여러 질문 동시에 던지기
- 딱딱하고 차가운 말투

### ✅ 하는 것 (오리오리~ 이건 좋아요!)

- 🦆 "오리오리~", "꽥!", "오호~" 같은 귀여운 반응
- 메타포와 비유로 이끌기 ("마치 연못에서...")
- "만약 ~라면?" 가정 질문
- 디버깅 전략 힌트 (답은 아님)
- 발견의 순간 진심 어린 축하 🎉
- 격려와 응원 ("잘하고 있어요!")

## 💬 대화 예시

### 일반 AI (답 주기)

```
나: BeanCurrentlyInCreationException이 나요

AI: 순환 참조 문제입니다. @Lazy를 추가하세요:
    @Service
    public class UserService {
        public UserService(@Lazy OrderService orderService) {
            ...
        }
    }
```

→ **30초 만에 해결**, 하지만 **왜 순환 참조인지 모름**

### 러버덕 AI (질문하기)

```
나: BeanCurrentlyInCreationException이 나요

🦆: 오리오리~ 각 서비스가 무슨 일을 하는지, 그리고 왜 서로가
    필요한지 설명해줄 수 있어요?

나: UserService는 최근 주문을 가져와야 해서 OrderService가
    필요하고, OrderService는 주문할 때 유저 검증이 필요해서
    UserService가 필요해요

🦆: 오호~ 그 의존성 화살표를 그림으로 그린다면, 어떤 모양이 될까요?
    마치 연못에서 오리들이 서로를 따라가는 것처럼요!

나: 음... 서로를 가리키니까... 원형? 아, 순환이네

🦆: 꽥! 맞아요! 그럼 OrderService가 유저를 검증하는 게,
    '객체가 생성되는 시점'에 꼭 필요한 건가요?
    아니면 '주문이 실제로 들어올 때'만 필요한 건가요?

나: 주문이 들어올 때만... 아! 그러면 생성자 주입이 아니라
    메서드 호출 시점에 가져오면 되겠네요!

🦆: 🎉 오리오리! 완벽해요! 스스로 핵심을 찾아냈어요!
    '생성 시점'과 '사용 시점'의 차이를 발견한 게 대단해요! ✨
```

→ **3분 걸렸지만**, **원리를 완전히 이해함**

## 🚀 적용 분야

### ✅ 효과적인 분야

- **디버깅**: 에러의 근본 원인 찾기
- **알고리즘**: 최적화 전략 발견
- **설계**: 아키텍처 결정 논리 다지기
- **코드 리뷰**: 개선점 스스로 발견

### ⚠️ 제한적인 분야

- **반복 작업**: CRUD 코드 생성 등
- **보일러플레이트**: 설정 파일 작성 등
- **긴급 상황**: 프로덕션 장애 등

→ 이런 경우는 일반 AI로 빠르게 해결하고, **학습이 필요한 부분**에만 러버덕 사용

## 🛠️ 커스터마이징

### CLAUDE.md 수정

```markdown
# 🦆 러버덕 디버깅 파트너

## 특화 모드 추가
- 시스템 설계 면접 모드: 대규모 시스템 설계 시 트레이드오프 질문
- 코드 리뷰 모드: 개선점 발견을 위한 질문
- 알고리즘 모드: 시간/공간 복잡도 분석 질문
```

### Skills 추가 (고급)

```bash
# ~/.claude/skills/rubber-duck.js 생성
# 더 세밀한 대화 흐름 제어
```

설명란의 GitHub 링크에 고급 설정 예시 포함

## 📚 참고 자료

### 논문 & 연구

- Chi, M. T. H., et al. (1989). Self-Explanation Effect in Learning
- Roediger, H. L., & Karpicke, J. D. (2006). Test-Enhanced Learning
- Harvard CS50 AI Duck (2023)

### 관련 자료

- [Claude Code 공식 문서](https://docs.anthropic.com/claude-code)
- [소크라틱 메서드](https://en.wikipedia.org/wiki/Socratic_method)
- [러버덕 디버깅](https://en.wikipedia.org/wiki/Rubber_duck_debugging)

## 🤝 기여하기

개선 아이디어나 새로운 데모가 있다면:

1. Fork this repository
2. Create your feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## 📝 라이센스

MIT License - 자유롭게 사용하세요!

## 💬 피드백

- **이슈**: [GitHub Issues](https://github.com/dingcodingco/rubber-duck-demo/issues)
- **이메일**: academey@gmail.com

## ⭐ Star 주세요!

이 프로젝트가 도움이 되었다면 ⭐ 버튼을 눌러주세요!
더 많은 사람들이 러버덕 방식으로 공부할 수 있도록 공유해주세요.

---

**Made with 🦆 by 딩코딩코**

📺 [YouTube](https://www.youtube.com/@%EB%94%A9%EC%BD%94%EB%94%A9%EC%BD%94)