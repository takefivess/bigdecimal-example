package com.example;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * 반올림(Rounding) 처리 예제
 * 
 * 다양한 RoundingMode를 사용하여 소수점을 어떻게 처리할지 보여줍니다.
 */
public class RoundingExample {

    public static void main(String[] args) {
        System.out.println("=== 반올림 처리 예제 ===\n");
        
        // 1. 다양한 RoundingMode 비교
        demonstrateRoundingModes();
        
        // 2. 금융 거래에서의 반올림
        demonstrateFinancialRounding();
        
        // 3. 은행원 반올림 (Banker's rounding)
        demonstrateBankersRounding();
    }

    /**
     * 다양한 RoundingMode 비교
     */
    private static void demonstrateRoundingModes() {
        System.out.println("1. 다양한 RoundingMode 비교:");
        System.out.println("원본: 5.125, 2.675, 2.5 (소수점 2자리로 반올림)\n");
        
        BigDecimal[] numbers = {
            new BigDecimal("5.125"),
            new BigDecimal("2.675"),
            new BigDecimal("2.5"),
            new BigDecimal("2.415")
        };
        
        // 모든 RoundingMode 시연
        RoundingMode[] modes = {
            RoundingMode.UP,           // 항상 올림
            RoundingMode.DOWN,         // 항상 내림
            RoundingMode.CEILING,      // 양수는 올림, 음수는 내림
            RoundingMode.FLOOR,        // 양수는 내림, 음수는 올림
            RoundingMode.HALF_UP,      // 반올림 (기본, 0.5 올림)
            RoundingMode.HALF_DOWN,    // 반올림 (0.5 내림)
            RoundingMode.HALF_EVEN,    // 은행원 반올림 (가장 가까운 짝수)
        };
        
        for (BigDecimal number : numbers) {
            System.out.println("\n" + number + " 소수점 2자리로 처리:");
            for (RoundingMode mode : modes) {
                BigDecimal result = number.setScale(2, mode);
                System.out.printf("  %-15s : %s\n", mode, result);
            }
        }
        System.out.println();
    }

    /**
     * 금융 거래에서의 반올림 (가장 일반적인 경우)
     */
    private static void demonstrateFinancialRounding() {
        System.out.println("2. 금융 거래에서의 반올림:");
        System.out.println("(일반적으로 HALF_UP 또는 HALF_EVEN 사용)\n");
        
        BigDecimal price = new BigDecimal("29.99");
        BigDecimal taxRate = new BigDecimal("0.077");  // 7.7% 세금
        
        System.out.println("상품 가격: $" + price);
        System.out.println("세금률: " + taxRate.multiply(new BigDecimal("100")) + "%");
        
        // HALF_UP (일반적인 반올림)
        BigDecimal tax1 = price.multiply(taxRate).setScale(2, RoundingMode.HALF_UP);
        BigDecimal total1 = price.add(tax1);
        System.out.println("\nHALF_UP (일반 반올림):");
        System.out.println("  세금: $" + tax1);
        System.out.println("  총액: $" + total1);
        
        // HALF_EVEN (은행원 반올림 - 정확한 금융 거래)
        BigDecimal tax2 = price.multiply(taxRate).setScale(2, RoundingMode.HALF_EVEN);
        BigDecimal total2 = price.add(tax2);
        System.out.println("\nHALF_EVEN (은행원 반올림):");
        System.out.println("  세금: $" + tax2);
        System.out.println("  총액: $" + total2);
        
        // DOWN (내림 - 보수적 계산)
        BigDecimal tax3 = price.multiply(taxRate).setScale(2, RoundingMode.DOWN);
        BigDecimal total3 = price.add(tax3);
        System.out.println("\nDOWN (내림):");
        System.out.println("  세금: $" + tax3);
        System.out.println("  총액: $" + total3);
        System.out.println();
    }

    /**
     * 은행원 반올림 (Banker's Rounding)
     * 통계적으로 편향을 줄이기 위해 0.5일 때 가장 가까운 짝수로 반올림
     */
    private static void demonstrateBankersRounding() {
        System.out.println("3. 은행원 반올림 (Banker's Rounding):");
        System.out.println("0.5 지점에서 가장 가까운 짝수로 반올림\n");
        
        BigDecimal[] testCases = {
            new BigDecimal("2.5"),   // 올림 (3은 홀수, 2는 짝수 → 2)
            new BigDecimal("3.5"),   // 올림 (4는 짝수 → 4)
            new BigDecimal("4.5"),   // 내림 (4는 짝수 → 4)
            new BigDecimal("5.5"),   // 올림 (6은 짝수 → 6)
        };
        
        for (BigDecimal value : testCases) {
            BigDecimal result = value.setScale(0, RoundingMode.HALF_EVEN);
            System.out.println(value + " → " + result);
        }
        System.out.println();
        
        System.out.println("일반 반올림 (HALF_UP) 비교:");
        for (BigDecimal value : testCases) {
            BigDecimal result = value.setScale(0, RoundingMode.HALF_UP);
            System.out.println(value + " → " + result);
        }
        System.out.println();
    }
}
