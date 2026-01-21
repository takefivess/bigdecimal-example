package com.example;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * 금융 계산 예제
 * 
 * 금리, 세금, 할인, 환율 등 실제 금융 거래에서 BigDecimal을 사용하는 방법
 */
public class FinancialCalculationExample {

    public static void main(String[] args) {
        System.out.println("=== 금융 계산 예제 ===\n");
        
        // 1. 상품 가격 계산
        calculateProductPrice();
        
        // 2. 이자 계산
        calculateInterest();
        
        // 3. 환율 계산
        calculateExchangeRate();
        
        // 4. 정산 계산
        calculateSettlement();
    }

    /**
     * 상품 가격 계산 (세금, 할인 포함)
     */
    private static void calculateProductPrice() {
        System.out.println("1. 상품 가격 계산:");
        
        BigDecimal originalPrice = new BigDecimal("100.00");  // 원가
        BigDecimal taxRate = new BigDecimal("0.10");  // 세금률 10%
        BigDecimal discountRate = new BigDecimal("0.05");  // 할인율 5%
        
        // 세금 계산
        BigDecimal tax = originalPrice.multiply(taxRate).setScale(2, RoundingMode.HALF_UP);
        System.out.println("원가: " + originalPrice);
        System.out.println("세금 (10%): " + tax);
        
        // 할인 계산
        BigDecimal discount = originalPrice.multiply(discountRate).setScale(2, RoundingMode.HALF_UP);
        System.out.println("할인 (5%): " + discount);
        
        // 최종 가격 = 원가 + 세금 - 할인
        BigDecimal finalPrice = originalPrice
            .add(tax)
            .subtract(discount)
            .setScale(2, RoundingMode.HALF_UP);
        System.out.println("최종 가격: " + finalPrice);
        System.out.println();
    }

    /**
     * 복리 이자 계산
     */
    private static void calculateInterest() {
        System.out.println("2. 복리 이자 계산:");
        
        BigDecimal principal = new BigDecimal("10000");  // 원금 10,000원
        BigDecimal annualRate = new BigDecimal("0.05");  // 연 5% 이자율
        int years = 3;  // 3년
        
        System.out.println("원금: " + principal + "원");
        System.out.println("연 이자율: " + annualRate.multiply(new BigDecimal("100")) + "%");
        System.out.println("기간: " + years + "년\n");
        
        BigDecimal amount = principal;
        for (int year = 1; year <= years; year++) {
            BigDecimal interest = amount.multiply(annualRate).setScale(0, RoundingMode.HALF_UP);
            amount = amount.add(interest);
            System.out.println("Year " + year + ": 이자 = " + interest + "원, 누적 = " + amount + "원");
        }
        
        BigDecimal totalInterest = amount.subtract(principal);
        System.out.println("\n총 이자: " + totalInterest + "원");
        System.out.println("최종 금액: " + amount + "원\n");
    }

    /**
     * 환율 계산
     */
    private static void calculateExchangeRate() {
        System.out.println("3. 환율 계산:");
        
        BigDecimal amountUSD = new BigDecimal("100.00");  // $100
        BigDecimal exchangeRate = new BigDecimal("1200.50");  // 1달러 = 1,200.50원
        BigDecimal commissionRate = new BigDecimal("0.01");  // 수수료 1%
        
        System.out.println("달러: $" + amountUSD);
        System.out.println("환율: " + exchangeRate + "원/$");
        
        // KRW로 환전
        BigDecimal amountKRW = amountUSD.multiply(exchangeRate).setScale(2, RoundingMode.HALF_UP);
        System.out.println("환전액 (수수료 전): " + amountKRW + "원");
        
        // 수수료 계산
        BigDecimal commission = amountKRW.multiply(commissionRate).setScale(2, RoundingMode.HALF_UP);
        System.out.println("수수료 (1%): " + commission + "원");
        
        // 최종 금액
        BigDecimal finalAmount = amountKRW.subtract(commission).setScale(2, RoundingMode.HALF_UP);
        System.out.println("최종 수령액: " + finalAmount + "원\n");
    }

    /**
     * 정산 계산 (여러 항목의 합계 및 평균)
     */
    private static void calculateSettlement() {
        System.out.println("4. 정산 계산:");
        
        BigDecimal[] expenses = {
            new BigDecimal("15.50"),
            new BigDecimal("27.99"),
            new BigDecimal("9.00"),
            new BigDecimal("45.75")
        };
        
        System.out.println("지출 내역:");
        BigDecimal total = BigDecimal.ZERO;
        for (int i = 0; i < expenses.length; i++) {
            System.out.println("  " + (i + 1) + ". $" + expenses[i]);
            total = total.add(expenses[i]);
        }
        
        System.out.println("\n총 지출: $" + total);
        
        // 평균
        int count = expenses.length;
        BigDecimal average = total.divide(new BigDecimal(count), 2, RoundingMode.HALF_UP);
        System.out.println("평균: $" + average);
        
        // 1인당 정산액 (균등 배분)
        BigDecimal perPerson = total.divide(new BigDecimal(count), 2, RoundingMode.HALF_UP);
        System.out.println("1인당 정산액: $" + perPerson + "\n");
    }
}
