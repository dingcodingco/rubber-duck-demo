# 🦆 Two Sum 알고리즘 데모

## 📋 개요

코딩 테스트의 대표 문제인 **Two Sum**을 러버덕 디버깅 방식으로 최적화하는 프로젝트입니다.

## ❓ 문제

정수 배열 `nums`와 정수 `target`이 주어졌을 때,
`nums[i] + nums[j] == target`이 되는 두 인덱스 `[i, j]`를 반환하시오.

**제약조건**:
- 같은 요소를 두 번 사용할 수 없음
- 정확히 하나의 해답만 존재함

**예시**:
```
Input: nums = [2, 7, 11, 15], target = 9
Output: [0, 1]
설명: nums[0] + nums[1] = 2 + 7 = 9
```

## 🚀 실행 방법

### 1️⃣ 비효율적 버전 실행

```bash
javac TwoSumBruteForce.java
java TwoSumBruteForce
```

**결과**: 작은 배열은 괜찮지만, 큰 배열에서 느림 ❌

### 2️⃣ 최적화 버전 실행

```bash
javac TwoSumOptimal.java
java TwoSumOptimal
```

**결과**: 모든 크기에서 빠름 ✅

### 3️⃣ 성능 비교 테스트

```bash
javac TwoSumBruteForce.java TwoSumOptimal.java TwoSumTest.java
java TwoSumTest
```

**결과**: 배열 크기별 성능 차이 확인

## 🎯 러버덕 디버깅 실습

### 단계 1: Claude Code 실행

```bash
# 프로젝트 루트에서
claude
```

### 단계 2: 문제 공유

```
Two Sum 문제를 이중 for문으로 풀었는데 시간 초과가 나요.
어떻게 최적화하면 될까요?
```

### 단계 3: 러버덕과 대화

러버덕은 **답을 주지 않습니다**. 대신 생각을 이끕니다:

```
🦆: 오리오리~ 지금 코드는 각 숫자마다 다른 모든 숫자를 확인하고 있네요?
    그럼 이 문제의 핵심은 뭘까요? "특정 값이 존재하는지"
    빠르게 확인할 수 있는 방법이 있을까요?

나: 음... 배열을 정렬하면? 아니면... 어디 저장해두면?

🦆: 오호~ 좋은 생각이에요! "어디 저장"이라는 아이디어를 더 구체화해볼까요?
    프로그래밍에서 "특정 값이 있는지 빠르게 확인"하는 자료구조가 뭐가 있죠?

나: 아! HashMap! O(1)로 검색할 수 있잖아요!

🦆: 꽥! 정확해요! 그럼 HashMap에 뭘 저장하면 될까요?
    각 숫자 x를 볼 때, 우리가 찾아야 하는 건 뭔가요?

나: target - x... 아! complement를 HashMap에서 찾으면 되는구나!

🦆: 🎉 오리오리! 완벽해요! 배열을 한 번만 순회하면서 HashMap에 {값: 인덱스}를
    저장하고, 동시에 complement가 있는지 확인하면 O(n)이에요!
    이중 루프가 필요 없다는 걸 스스로 발견했어요! ✨
```

## 💡 해결 방법 비교

### ❌ Brute Force (이중 루프)

```java
for (int i = 0; i < nums.length; i++) {
    for (int j = i + 1; j < nums.length; j++) {
        if (nums[i] + nums[j] == target) {
            return new int[]{i, j};
        }
    }
}
```

- **시간 복잡도**: O(n²)
- **공간 복잡도**: O(1)
- **문제**: 배열이 커지면 급격히 느려짐

### ✅ HashMap (최적화)

```java
Map<Integer, Integer> map = new HashMap<>();
for (int i = 0; i < nums.length; i++) {
    int complement = target - nums[i];
    if (map.containsKey(complement)) {
        return new int[]{map.get(complement), i};
    }
    map.put(nums[i], i);
}
```

- **시간 복잡도**: O(n)
- **공간 복잡도**: O(n)
- **장점**: 배열을 한 번만 순회

## 📊 성능 비교

| 배열 크기 | Brute Force | HashMap | 속도 향상 |
|-----------|-------------|---------|-----------|
| 100 | ~0.1ms | ~0.05ms | 2배 |
| 1,000 | ~2ms | ~0.1ms | 20배 |
| 5,000 | ~50ms | ~0.3ms | 166배 |
| 10,000 | ~200ms | ~0.5ms | 400배 |

## 🧠 학습 포인트

### 1. 시간-공간 트레이드오프

```
시간: O(n²) → O(n)    (200배 개선)
공간: O(1)  → O(n)    (n배 증가)
```

메모리를 조금 쓰면 시간을 크게 절약할 수 있습니다.

### 2. 자료구조의 중요성

- **배열**: 순차 검색 O(n)
- **HashMap**: 키 검색 O(1)
- 문제에 맞는 자료구조 선택이 핵심

### 3. 패턴 인식

"특정 값 찾기" → HashMap
"최댓값/최솟값" → Heap
"정렬된 데이터" → Binary Search

### 4. 면접 대비

면접관이 물어볼 질문들:

```
Q: 왜 HashMap을 선택했나요?
A: O(1) 검색으로 O(n²)를 O(n)으로 개선하기 위해서입니다.

Q: 공간 복잡도가 늘어나는데 괜찮나요?
A: 시간이 더 중요한 경우가 많고, O(n) 공간은 허용 가능한 수준입니다.

Q: HashMap 충돌은 어떻게 되나요?
A: 최악의 경우 O(n)이지만, 평균적으로 O(1)입니다.
```

## 🎓 러버덕 효과

| 항목 | 답 받기 | 러버덕 |
|------|---------|--------|
| 시간 | 30초 | 3분 |
| 이해도 | "HashMap 쓰면 돼" | "왜 HashMap인지 알아" |
| 면접 | 설명 못 함 | 논리적으로 설명 가능 |
| 응용 | 외운 대로만 | 비슷한 문제 스스로 해결 |

## 🔗 참고 자료

- [LeetCode: Two Sum](https://leetcode.com/problems/two-sum/)
- [Big-O Cheat Sheet](https://www.bigocheatsheet.com/)
- [HashMap 시간 복잡도 분석](https://stackoverflow.com/questions/4553624/hashmap-get-put-complexity)

## ▶️ 다음 단계

다른 코딩 테스트 문제에도 러버덕 방식을 적용해보세요:
- Three Sum (순환 참조 응용)
- Valid Parentheses (스택 자료구조)
- LRU Cache (HashMap + Doubly Linked List)

이 방식으로 공부하면 문제 풀이 능력이 2배 빨리 늡니다. 🚀
