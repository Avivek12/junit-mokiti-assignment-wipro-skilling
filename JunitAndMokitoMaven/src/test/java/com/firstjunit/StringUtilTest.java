package com.firstjunit;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class StringUtilTest {

    @Test
    void testReverseRegularString() {
        assertEquals("dcba", StringUtil.reverse("abcd"));
    }

    @Test
    void testReverseEmptyString() {
        assertEquals("", StringUtil.reverse(""));
    }

    @Test
    void testReverseNullInput() {
        assertNull(StringUtil.reverse(null));
    }
}

