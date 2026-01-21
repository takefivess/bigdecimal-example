package com.example;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * BigDecimal 성능 최적화 예제
 * 
 * BigDecimal은 정확하지만 느리므로, 성능 최적화가 필요한 경우들
 */
public class PerformanceExample {

    public static void main(String[] args) {
        System.out.println("=== BigDecimal 성능 최적화 예제 ===\n");
        
        // 1. 상수 재사용
        demonstrateConstantReuse();
        
        // 2. 연산 순서 최적화
        demonstrateOperationOrder();
        
        // 3. 캐싱 활용
        demonstrateCaching();
        
        // 4. 성능 비교
        performanceComparison();
    }

    /**
     * 상수 재사용 - 자주 사용되는 값은 상수로 정의
     */
    private static void demonstrateConstantReuse() {
        System.out.println("1. 상수 재사용:");
        
        // ✓ 좋은 방법: 상수로 정의
        final BigDecimal HUNDRED = new BigDecimal("100");
        final BigDecimal ZERO_POINT_ONE = new BigDecimal("0.1");
        
        BigDecimal price = new BigDecimal("50");
        BigDecimal discountedPrice1 = price.multiply(ZERO_POINT_ONE);
        BigDecimal discountedPrice2 = price.multiply(ZERO_POINT_ONE);
        
        System.out.println("상수로 정의된 값을 재사용하면 매번 새로 생성하지 않음");
        System.out.println("할인된 가격 1: " + discountedPrice1);
        System.out.println("할인된 가격 2: " + discountedPrice2);
        System.out.println();
    }

    /**
     * 연산 순서 최적화
     */
    private static void demonstrateOperationOrder() {
        System.out.println("2. 연산 순서 최적화:");
        
        BigDecimal a = new BigDecimal("100");
        BigDecimal b = new BigDecimal("2");
        BigDecimal c = new BigDecimal("3");
        
        // 방법 1: a * b * c
        long time1 = System.nanoTime();
        BigDecimal result1 = a.multiply(b).multiply(c);
        long elapsed1 = System.nanoTime() - time1;
        
        // 방법 2: a * (b * c) - 사전에 작은 수들을 먼저 계산
        long time2 = System.nanoTime();
        BigDecimal result2 = a.multiply(b.multiply(c));
        long elapsed2 = System.nanoTime() - time2;
        
        System.out.println("결과는 같으나 연산 순서가 성능에 영향: " + result1.equals(result2));
        System.out.println("a * b * c: " + elapsed1 + " ns");
        System.out.println("a * (b * c): " + elapsed2 + " ns");
        System.out.println();
    }

    /**
     * 캐싱 활용 - 반복 계산 시 결과 저장
     */
    private static void demonstrateCaching() {
        System.out.println("3. 캐싱 활용:");
        
        // 캐시 없이 계산
        BigDecimal tax = new BigDecimal("0.1");
        long time1 = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            BigDecimal tmp = new BigDecimal("100").multiply(tax);
        }
        long elapsed1 = System.nanoTime() - time1;
        
        // 캐시 활용
        BigDecimal cachedResult = new BigDecimal("100").multiply(tax);
        long time2 = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            BigDecimal tmp = cachedResult;  // 캐시된 값 재사용
        }
        long elapsed2 = System.nanoTime() - time2;
        
        System.out.println("반복 계산 1000회 비교:");
        System.out.println("캐시 없음: " + elapsed1 + " ns");
        System.out.println("캐시 사용: " + elapsed2 + " ns");
        System.out.println("개선율: " + (elapsed1 / (double)elapsed2) + "배");
        System.out.println();
    }

    /**
     * double과 BigDecimal 성능 비교
     */
    private static void performanceComparison() {
        System.out.println("4. double과 BigDecimal 성능 비교:");
        
        int iterations = 100000;
        
        // double 성능
        long startDouble = System.nanoTime();
        double resultDouble = 100.0;
        for (int i = 0; i < iterations; i++) {
            resultDouble = resultDouble * 1.05;
        }
        long elapsedDouble = System.nanoTime() - startDouble;
        
        // BigDecimal 성능
        long startBigDecimal = System.nanoTime();
        BigDecimal resultBigDecimal = new BigDecimal("100");
        for (int i = 0; i < iterations; i++) {
            resultBigDecimal = resultBigDecimal.multiply(new BigDecimal("1.05"));
        }
        long elapsedBigDecimal = System.nanoTime() - startBigDecimal;
        
        System.out.println(iterations + "회 반복 계산:");
        System.out.println("double: " + elapsedDouble + " ns");
        System.out.println("BigDecimal: " + elapsedBigDecimal + " ns");
        System.out.println("BigDecimal은 약 " + 
            (elapsedBigDecimal / (double)elapsedDouble) + "배 느림");
        
        System.out.println("\n결과 비교:");
        System.out.println("double 결과: " + resultDouble);
        System.out.println("BigDecimal 결과: " + resultBigDecimal);
        
        System.out.println("\n결론:");
        System.out.println("• 정확성이 필요 → BigDecimal 사용");
        System.out.println("• 성능이 중요 → double 고려 (단, 과학 계산용)");
        System.out.println("• 금융 거래 → 반드시 BigDecimal 사용");
        System.out.println();
    }
}
