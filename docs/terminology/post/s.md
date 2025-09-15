#### **사이드 이펙트(side effect)
- 함수가 반환값 외에 프로그램의 다른 상태를 변경하는 것
- 즉, 함수 호출의 직접적인 결과 외에 추가적으로 일어나는 변화를 의미
- 예제:

```
// - 사이드 이펙트가 없는 경우, 예측 가능
int add(int a, int b) {
    return a + b;
}

// - 사이드 이펙트가 있는 경우
int counter = 0;

int addAndIncrease(int a, int b) {
    counter++; // 외부 변수 변경 → 사이드 이펙트
    System.out.println("Called addAndIncrease"); // 콘솔 출력 → 사이드 이펙트
    return a + b;
}
```