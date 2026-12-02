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

    // --- Issue #2: Path Coverage ---
    @Test
    public void testEmptyArray_Path() {
        assertEquals(0, processor.sumPositiveEvens(new int[]{}));
    }

    @Test
    public void testSingleValid_Path() {
        assertEquals(4, processor.sumPositiveEvens(new int[]{4}));
    }

    @Test
    public void testSingleInvalid_Path() {
        assertEquals(0, processor.sumPositiveEvens(new int[]{-2}));
        assertEquals(0, processor.sumPositiveEvens(new int[]{3}));
    }

    @Test
    public void testMultipleAllPaths_Path() {
        assertEquals(8, processor.sumPositiveEvens(new int[]{2, -4, 5, 6}));
    }
}