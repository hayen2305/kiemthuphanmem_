package com.sqa;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class NumberProcessorTest {
    private final NumberProcessor processor = new NumberProcessor();

    // --- Issue #1: Statement Coverage ---
    @Test
    public void testNullArray_Statement() {
        assertEquals(0, processor.sumPositiveEvens(null));
    }

    @Test
    public void testMixedNumbers_Statement() {
        assertEquals(2, processor.sumPositiveEvens(new int[]{2, 3}));
    }
}