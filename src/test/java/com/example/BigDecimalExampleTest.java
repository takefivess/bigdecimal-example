package com.example;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.math.RoundingMode;

import static org.junit.jupiter.api.Assertions.*;

/**
 * BigDecimal 단위 테스트
 */
public class BigDecimalExampleTest {

    @Test
    public void testBigDecimalAddition() {
        BigDecimal a = new BigDecimal("10.50");
        BigDecimal b = new BigDecimal("2.25");
        BigDecimal expected = new BigDecimal("12.75");
        
        assertEquals(expected, a.add(b));
    }

    @Test
    public void testBigDecimalSubtraction() {
        BigDecimal a = new BigDecimal("10.50");
        BigDecimal b = new BigDecimal("2.25");
        BigDecimal expected = new BigDecimal("8.25");
        
        assertEquals(expected, a.subtract(b));
    }

    @Test
    public void testBigDecimalMultiplication() {
        BigDecimal a = new BigDecimal("10.50");
        BigDecimal b = new BigDecimal("2.00");
        BigDecimal expected = new BigDecimal("21.00");
        
        assertEquals(expected, a.multiply(b));
    }

    @Test
    public void testBigDecimalDivision() {
        BigDecimal a = new BigDecimal("10.00");
        BigDecimal b = new BigDecimal("2.00");
        BigDecimal expected = new BigDecimal("5.00");
        
        BigDecimal result = a.divide(b, 2, RoundingMode.HALF_UP);
        assertEquals(expected, result);
    }

    @Test
    public void testBigDecimalRounding() {
        BigDecimal value = new BigDecimal("5.125");
        BigDecimal expected = new BigDecimal("5.12");
        
        BigDecimal result = value.setScale(2, RoundingMode.HALF_UP);
        assertEquals(expected, result);
    }

    @Test
    public void testBigDecimalComparison() {
        BigDecimal a = new BigDecimal("100.00");
        BigDecimal b = new BigDecimal("99.99");
        
        assertTrue(a.compareTo(b) > 0);
    }

    @Test
    public void testBigDecimalEqualsVsCompareTo() {
        BigDecimal a = new BigDecimal("10.00");
        BigDecimal b = new BigDecimal("10");
        
        // equals는 scale이 다르므로 false
        assertFalse(a.equals(b));
        
        // compareTo는 값만 비교하므로 0 (같음)
        assertEquals(0, a.compareTo(b));
    }

    @Test
    public void testFinancialCalculation() {
        BigDecimal price = new BigDecimal("100.00");
        BigDecimal taxRate = new BigDecimal("0.10");
        
        BigDecimal tax = price.multiply(taxRate).setScale(2, RoundingMode.HALF_UP);
        BigDecimal total = price.add(tax);
        
        assertEquals(new BigDecimal("110.00"), total);
    }

    @Test
    public void testBigDecimalAbsoluteValue() {
        BigDecimal negative = new BigDecimal("-15.75");
        BigDecimal expected = new BigDecimal("15.75");
        
        assertEquals(expected, negative.abs());
    }

    @Test
    public void testBigDecimalZeroComparison() {
        BigDecimal value = new BigDecimal("0.00");
        
        assertEquals(0, value.compareTo(BigDecimal.ZERO));
    }
}
