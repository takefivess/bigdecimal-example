# BigDecimal 사용 예제

Java 11 기준 BigDecimal의 올바른 사용 방법을 다루는 예제 프로젝트입니다.

## 개요

이 프로젝트는 다음 주제들을 다룹니다:
- BigDecimal 기본 사용법
- 금융 계산 (통화 처리)
- 정확한 소수점 연산
- RoundingMode와 반올림 처리
- 성능 고려사항

## 프로젝트 구조

```
src/
├── main/java/com/example/
│   ├── BasicBigDecimalExample.java       # 기본 사용법
│   ├── FinancialCalculationExample.java  # 금융 계산
│   ├── RoundingExample.java              # 반올림 처리
│   ├── ComparisonExample.java            # 비교 연산
│   └── PerformanceExample.java           # 성능 최적화
└── test/java/com/example/
    └── BigDecimalExampleTest.java        # 단위 테스트
```

## 필요 사항

- Java 11 이상
- Maven 3.6.0 이상

## 빌드 및 실행

### 프로젝트 빌드
```bash
mvn clean compile
```

### 테스트 실행
```bash
mvn test
```

### 모든 예제 실행
```bash
mvn clean compile exec:java -Dexec.mainClass="com.example.BasicBigDecimalExample"
```

## 주요 학습 포인트

### 1. BigDecimal 생성
- String을 사용한 정확한 생성
- 부동소수점을 피해야 하는 이유
- BigDecimal.valueOf() 사용

### 2. 연산
- add(), subtract(), multiply(), divide()
- scale과 precision 관리
- 나눗셈에서의 MathContext 사용

### 3. 반올림 모드
- RoundingMode.HALF_UP (일반적인 반올림)
- RoundingMode.DOWN (버림)
- RoundingMode.HALF_EVEN (은행원 반올림)

### 4. 금융 거래
- 통화 단위 처리
- 세금 계산
- 할인 계산

## 라이선스

MIT License
