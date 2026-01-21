package com.example;

import java.math.BigDecimal;

/**
 * BigDecimal 비교 연산 예제
 * 
 * equals()와 compareTo() 메서드의 차이점과 올바른 사용 방법
 */
public class ComparisonExample {

    public static void main(String[] args) {
        System.out.println("=== BigDecimal 비교 연산 예제 ===\n");
        
        // 1. equals() 메서드의 특성
        demonstrateEqualsMethod();
        
        // 2. compareTo() 메서드
        demonstrateCompareToMethod();
        
        // 3. 다른 비교 메서드들
        demonstrateOtherComparisons();
    }

    /**
     * equals() 메서드의 특성
     * scale(소수점 자릿수)이 다르면 false를 반환함
     */
    private static void demonstrateEqualsMethod() {
        System.out.println("1. equals() 메서드:");
        
        BigDecimal a = new BigDecimal("10.00");
        BigDecimal b = new BigDecimal("10");
        BigDecimal c = new BigDecimal("10.0");
        
        System.out.println("a = new BigDecimal(\"10.00\");");
        System.out.println("b = new BigDecimal(\"10\");");
        System.out.println("c = new BigDecimal(\"10.0\");\n");
        
        System.out.println("a.equals(b) = " + a.equals(b) + " (scale이 다름: 2 vs 0)");
        System.out.println("a.equals(c) = " + a.equals(c) + " (scale이 다름: 2 vs 1)");
        System.out.println("b.equals(c) = " + b.equals(c) + " (scale이 다름: 0 vs 1)");
        
        System.out.println("\nscale 확인:");
        System.out.println("a.scale() = " + a.scale());
        System.out.println("b.scale() = " + b.scale());
        System.out.println("c.scale() = " + c.scale());
        System.out.println();
    }

    /**
     * compareTo() 메서드
     * 수학적 값만 비교하여 scale을 무시함
     */
    private static void demonstrateCompareToMethod() {
        System.out.println("2. compareTo() 메서드:");
        
        BigDecimal a = new BigDecimal("10.00");
        BigDecimal b = new BigDecimal("10");
        BigDecimal c = new BigDecimal("9.99");
        BigDecimal d = new BigDecimal("10.01");
        
        System.out.println("a = new BigDecimal(\"10.00\");");
        System.out.println("b = new BigDecimal(\"10\");");
        System.out.println("c = new BigDecimal(\"9.99\");");
        System.out.println("d = new BigDecimal(\"10.01\");\n");
        
        System.out.println("비교 결과 (0=같음, -1=첫번째가작음, 1=첫번째가큼):");
        System.out.println("a.compareTo(b) = " + a.compareTo(b) + " ✓ 값이 같음");
        System.out.println("a.compareTo(c) = " + a.compareTo(c) + " (a > c)");
        System.out.println("a.compareTo(d) = " + a.compareTo(d) + " (a < d)");
        System.out.println();
    }

    /**
     * 다른 비교 메서드들
     */
    private static void demonstrateOtherComparisons() {
        System.out.println("3. 다른 비교 메서드들:");
        
        BigDecimal price1 = new BigDecimal("100.00");
        BigDecimal price2 = new BigDecimal("99.99");
        BigDecimal price3 = new BigDecimal("100.01");
        
        System.out.println("price1 = " + price1);
        System.out.println("price2 = " + price2);
        System.out.println("price3 = " + price3 + "\n");
        
        // compareTo를 사용한 조건
        System.out.println("price1.compareTo(price2) > 0: " + 
            (price1.compareTo(price2) > 0) + " (price1 > price2)");
        System.out.println("price1.compareTo(price3) < 0: " + 
            (price1.compareTo(price3) < 0) + " (price1 < price3)");
        System.out.println("price1.compareTo(price1) == 0: " + 
            (price1.compareTo(price1) == 0) + " (price1 == price1)");
        
        System.out.println("\n비교 메서드 사용 권장:");
        System.out.println("• 숫자 비교: compareTo() 사용");
        System.out.println("• 동등성 검사: equals() (scale까지 고려)");
        System.out.println("• 금융 계산: compareTo() 필수 (scale 무시)");
        System.out.println();
    }
}
