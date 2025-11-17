package ru.chepaksov;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class AbsSortedArrayTest {

    @Test
    void testExample() {
        int[] nums = {-3, -2, 0, 1, 3, 5};
        int[] expected = {0, 1, 2, 3, 3, 5};
        assertArrayEquals(expected, AbsSortedArray.sortedAbs(nums));
    }

    @Test
    void testAllPositive() {
        int[] nums = {1, 2, 3, 4};
        int[] expected = {1, 2, 3, 4};
        assertArrayEquals(expected, AbsSortedArray.sortedAbs(nums));
    }

    @Test
    void testAllNegative() {
        int[] nums = {-7, -5, -3, -1};
        int[] expected = {1, 3, 5, 7};
        assertArrayEquals(expected, AbsSortedArray.sortedAbs(nums));
    }

    @Test
    void testMixed() {
        int[] nums = {-10, -5, 0, 2, 9};
        int[] expected = {0, 2, 5, 9, 10};
        assertArrayEquals(expected, AbsSortedArray.sortedAbs(nums));
    }

    @Test
    void testSingleElement() {
        int[] nums = {-8};
        int[] expected = {8};
        assertArrayEquals(expected, AbsSortedArray.sortedAbs(nums));
    }

    @Test
    void testEmptyArray() {
        int[] nums = {};
        int[] expected = {};
        assertArrayEquals(expected, AbsSortedArray.sortedAbs(nums));
    }
}