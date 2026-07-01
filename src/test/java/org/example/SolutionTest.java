package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class SolutionTest {
    Solution solution = new Solution();

    @Test
    void backspaceCompareStack() {
        Assertions.assertTrue(solution.backspaceCompareStack("ab#c","ad#c"));
        Assertions.assertTrue(solution.backspaceCompareStack("y#fo##f","y#f#o##f"));
    }


    @Test
    void backspaceCompare() {
        Assertions.assertTrue(solution.backspaceCompareStack("ab#c","ad#c"));
        Assertions.assertTrue(solution.backspaceCompareStack("y#fo##f","y#f#o##f"));
    }
}