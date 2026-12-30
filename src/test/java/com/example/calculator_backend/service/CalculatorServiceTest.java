package com.example.calculator_backend.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculatorServiceTest {

    private final CalculatorService service = new CalculatorService();

    @Test
    void evaluatesBasicOperations() {
        assertEquals("7", service.calculate("3+4"));
        assertEquals("5", service.calculate("9-4"));
        assertEquals("56", service.calculate("7*8"));
        assertEquals("2.5", service.calculate("5/2"));
    }

    @Test
    void respectsOperatorPrecedenceAndParentheses() {
        assertEquals("14", service.calculate("2+3*4"));
        assertEquals("20", service.calculate("(2+3)*4"));
    }

    @Test
    void handlesNegativeNumbersAndErrors() {
        assertEquals("-3", service.calculate("-5+2"));
        assertEquals("E", service.calculate("10/0"));
        assertEquals("E", service.calculate(""));
        assertEquals("E", service.calculate(null));
    }
}
