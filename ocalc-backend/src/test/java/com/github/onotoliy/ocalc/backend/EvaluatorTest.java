package com.github.onotoliy.ocalc.backend;

import com.github.onotoliy.ocalc.frontend.IrParser;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EvaluatorTest {

    private Evaluator evaluator;

    @BeforeEach
    void setUp() {
        evaluator = new Evaluator();
    }

    private BigDecimal evaluate(String input) {
        return evaluator.evaluate(new IrParser().parse(input));
    }

    @Test
    void testFails() {
        try {
            evaluate("a+5");
            Assertions.fail();
        } catch (Exception e) {
            System.out.println(e.getMessage());
            Assertions.assertTrue(true);
        }
        try {
            evaluate("5&5");
            Assertions.fail();
        } catch (Exception e) {
            System.out.println(e.getMessage());
            Assertions.assertTrue(true);
        }
    }

    @Test
    void testAddition() {
        assertEquals(new BigDecimal(8L), evaluate("3+5"));
    }

    @Test
    void testMultiplication() {
        assertEquals(new BigDecimal(15L), evaluate("3*5"));
    }

    @Test
    void testParentheses() {
        assertEquals(new BigDecimal(16L), evaluate("(3+5)*2"));
    }

    @Test
    void testComplexExpression() {
        assertEquals(new BigDecimal(42L), evaluate("6*7"));
    }

    @Test
    void testSubtractionAndDivision() {
        assertEquals(new BigDecimal(2L), evaluate("(10-2)/4"));
    }
}