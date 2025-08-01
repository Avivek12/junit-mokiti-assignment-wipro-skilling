package com.firstjunit;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class FactorialUtilTest {

    @Test
    void testFactorialOfZero() {
        assertEquals(1, FactorialUtil.factorial(0));
    }

    @Test
    void testFactorialOfPositiveNumber() {
        assertEquals(120, FactorialUtil.factorial(5));
        assertEquals(6, FactorialUtil.factorial(3));
    }

    @Test
    void testFactorialOfNegativeNumber() {
        assertThrows(IllegalArgumentException.class, () -> FactorialUtil.factorial(-4));
    }
}
