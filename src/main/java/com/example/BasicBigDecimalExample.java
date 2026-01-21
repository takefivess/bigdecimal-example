package com.example;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * BigDecimal 기본 사용법
 * 
 * BigDecimal은 금융 계산이나 정밀한 소수점 연산이 필요할 때 사용합니다.
 * double이나 float는 반올림 오류가 발생할 수 있으므로 권장되지 않습니다.
 */
public class BasicBigDecimalExample {

    public static void main(String[] args) {
        System.out.println("=== BigDecimal 기본 사용법 ===\n");
        
        // 1. BigDecimal 생성 방법
        demonstrateCreation();
        
        // 2. 기본 연산
        demonstrateBasicOperations();
        
        // 3. 문제: double 사용 시 발생하는 오류
        demonstrateDoubleProblems();
        
        // 4. 비교 연산
        demonstrateComparison();
    }

    /**
     * BigDecimal 생성 방법들
     */
    private static void demonstrateCreation() {
        System.out.println("1. BigDecimal 생성 방법:");
        
        // ✅ 권장: String을 사용한 생성
        BigDecimal bd1 = new BigDecimal("123.45");
        System.out.println("new BigDecimal(\"123.45\") = " + bd1);
        
        // ✅ 권장: valueOf() 메서드
        BigDecimal bd2 = BigDecimal.valueOf(123.45);
        System.out.println("BigDecimal.valueOf(123.45) = " + bd2);
        
        // ✅ 정수값 생성
        BigDecimal bd3 = BigDecimal.valueOf(100);
        System.out.println("BigDecimal.valueOf(100) = " + bd3);
        
        // ⚠️ 비권장: double을 직접 사용
        // BigDecimal bd4 = new BigDecimal(123.45);  // 부정확할 수 있음
        // System.out.println("new BigDecimal(123.45) = " + bd4);
        
        // 특수 값들
        System.out.println("\n특수 값들:");
        System.out.println("BigDecimal.ZERO = " + BigDecimal.ZERO);
        System.out.println("BigDecimal.ONE = " + BigDecimal.ONE);
        System.out.println("BigDecimal.TEN = " + BigDecimal.TEN);
        System.out.println();
    }

    /**
     * 기본 연산 (덧셈, 뺄셈, 곱셈, 나눗셈)
     */
    private static void demonstrateBasicOperations() {
        System.out.println("2. 기본 연산:");
        
        BigDecimal a = new BigDecimal("10.50");
        BigDecimal b = new BigDecimal("2.25");
        
        // 덧셈
        BigDecimal sum = a.add(b);
        System.out.println(a + " + " + b + " = " + sum);
        
        // 뺄셈
        BigDecimal difference = a.subtract(b);
        System.out.println(a + " - " + b + " = " + difference);
        
        // 곱셈
        BigDecimal product = a.multiply(b);
        System.out.println(a + " * " + b + " = " + product);
        
        // 나눗셈 (정확도 지정 필요)
        BigDecimal quotient = a.divide(b, 2, RoundingMode.HALF_UP);
        System.out.println(a + " / " + b + " = " + quotient);
        
        // 절댓값
        BigDecimal negative = new BigDecimal("-15.75");
        BigDecimal absolute = negative.abs();
        System.out.println("abs(" + negative + ") = " + absolute);
        
        // 나머지
        BigDecimal remainder = a.remainder(b);
        System.out.println(a + " % " + b + " = " + remainder);
        System.out.println();
    }

    /**
     * double 사용 시 발생하는 문제점
     */
    private static void demonstrateDoubleProblems() {
        System.out.println("3. double 사용 시 문제점:");
        
        // double을 사용한 계산 (부정확함)
        double d1 = 0.1;
        double d2 = 0.2;
        double doubleResult = d1 + d2;
        System.out.println("double: 0.1 + 0.2 = " + doubleResult);
        System.out.println("double: 0.1 + 0.2 == 0.3 ? " + (doubleResult == 0.3));
        
        // BigDecimal을 사용한 계산 (정확함)
        BigDecimal bd1 = new BigDecimal("0.1");
        BigDecimal bd2 = new BigDecimal("0.2");
        BigDecimal bdResult = bd1.add(bd2);
        System.out.println("BigDecimal: 0.1 + 0.2 = " + bdResult);
        System.out.println("BigDecimal: 0.1 + 0.2 == 0.3 ? " + bdResult.equals(new BigDecimal("0.3")));
        System.out.println();
    }

    /**
     * 비교 연산
     */
    private static void demonstrateComparison() {
        System.out.println("4. 비교 연산:");
        
        BigDecimal a = new BigDecimal("100.00");
        BigDecimal b = new BigDecimal("100");
        BigDecimal c = new BigDecimal("99.99");
        
        // compareTo() 메서드
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);
        System.out.println();
        
        int comparisonAB = a.compareTo(b);
        System.out.println("a.compareTo(b) = " + comparisonAB + 
            " (0: 같음, -1: a < b, 1: a > b)");
        
        int comparisonAC = a.compareTo(c);
        System.out.println("a.compareTo(c) = " + comparisonAC);
        
        // equals() vs compareTo()
        System.out.println("\nequals() vs compareTo() 주의:");
        System.out.println("a.equals(b) = " + a.equals(b) + " (scale이 다르면 false)");
        System.out.println("a.compareTo(b) == 0 ? " + (a.compareTo(b) == 0) + " (값만 비교)");
        System.out.println();
    }
}
