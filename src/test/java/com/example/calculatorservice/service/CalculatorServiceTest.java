package com.example.calculatorservice.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorServiceTest {

    private CalculatorService calculatorService;

    @BeforeEach
    void setup(){
        calculatorService = new CalculatorService();
    }
    @Test
    public void testAddPositiveNumber(){
        int result = calculatorService.add(3, 5);
        assertEquals(8, result);
    }

    @Test
    public void testAddNegativeNumber(){
        int result = calculatorService.add(-3, 5);
        assertEquals(2, result);
    }

    @Test
    public void testAddNegativeResult(){
        int result = calculatorService.add(-3, -5);
        assertEquals(-8, result);
    }

    @Test
    public void testSubPositiveResult(){
        int result = calculatorService.sub(5, 4);
        assertEquals(1, result);
    }

    @Test
    public void testSubNegativeResult(){
        int result = calculatorService.sub(5, 6);
        assertEquals(-1, result);
    }

    @Test
    public void testSubEqualNumber(){
        int result = calculatorService.sub(5, 5);
        assertEquals(0, result);
    }

    @Test
    public void testMultiPositiveResult(){
        int result = calculatorService.multi(5, 5);
        assertEquals(25, result);
    }

    @Test
    public void testMultiNegativeResult(){
        int result = calculatorService.multi(-5, -5);
        assertEquals(25, result);
    }

    @Test
    public void testMultiZeroResult(){
        int result = calculatorService.multi(5, 0);
        assertEquals(0, result);
    }

    @Test
    public void testDivPositiveNumber(){
       float result = calculatorService.divide(5, 1);
        assertEquals(5.0, result);
    }

    @Test
    public void testDivNegativeNumber(){
        float result = calculatorService.divide(-5, 1);
        assertEquals(-5.0, result);
    }

    @Test
    public void testDivEqualNumber(){
        float result = calculatorService.divide(-5, -5);
        assertEquals(1, result);
    }

    @Test
    void testDivideByZero() {
        IllegalArgumentException exception =
                assertThrows(IllegalArgumentException.class, () -> calculatorService.divide(10, 0));

        assertEquals("Cannot divide by zero", exception.getMessage()
        );
    }

}
