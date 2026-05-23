// Given an array of integers temperatures represents the daily temperatures, return an array answer such that answer[i] is the number of days you have to wait after the ith day to get a warmer temperature. If there is no future day for which this is possible, keep answer[i] == 0 instead.
//
// Example 1:
//
// Input: temperatures = [73,74,75,71,69,72,76,73]
// Output: [1,1,4,2,1,1,0,0]
//
// Example 2:
//
// Input: temperatures = [30,40,50,60]
// Output: [1,1,1,0]
//
// Example 3:
//
// Input: temperatures = [30,60,90]
// Output: [1,1,0]
//
// Constraints:
//
// - 1 <= temperatures.length <= 105
// - 30 <= temperatures[i] <= 100

package com.kienroro.leetcode.editor.en;

import java.util.ArrayDeque;
import java.util.Deque;

public class DailyTemperatures {
    public static void main(String[] args) {
        DailyTemperatures outer = new DailyTemperatures();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        boolean pass1 = runCase(
                1,
                solution,
                new int[] { 73, 74, 75, 71, 69, 72, 76, 73 },
                new int[] { 1, 1, 4, 2, 1, 1, 0, 0 });
        total++;
        if (pass1)
            passed++;

        boolean pass2 = runCase(
                2,
                solution,
                new int[] { 30, 40, 50, 60 },
                new int[] { 1, 1, 1, 0 });
        total++;
        if (pass2)
            passed++;

        boolean pass3 = runCase(
                3,
                solution,
                new int[] { 30, 60, 90 },
                new int[] { 1, 1, 0 });
        total++;
        if (pass3)
            passed++;

        boolean pass4 = runCase(
                4,
                solution,
                new int[] { 90 },
                new int[] { 0 });
        total++;
        if (pass4)
            passed++;

        boolean pass5 = runCase(
                5,
                solution,
                new int[] { 80, 79, 78, 77 },
                new int[] { 0, 0, 0, 0 });
        total++;
        if (pass5)
            passed++;

        boolean pass6 = runCase(
                6,
                solution,
                new int[] { 70, 70, 70, 71 },
                new int[] { 3, 2, 1, 0 });
        total++;
        if (pass6)
            passed++;

        System.out.println("SUMMARY -> passed: " + passed + "/" + total + ", failed: " + (total - passed));
    }

    private static boolean runCase(int caseNumber, Solution solution, int[] temperatures, int[] expected) {
        String input = java.util.Arrays.toString(temperatures);
        int[] actual = null;
        RuntimeException error = null;
        try {
            actual = solution.dailyTemperatures(temperatures);
        } catch (RuntimeException e) {
            error = e;
        }

        boolean pass = error == null && java.util.Arrays.equals(actual, expected);
        System.out.println("=== CASE " + caseNumber + " ===");
        System.out.println("Input:");
        System.out.println("  temperatures=" + input);
        System.out.println("Actual:");
        if (error == null) {
            System.out.println("  " + java.util.Arrays.toString(actual));
        } else {
            System.out.println("  Exception: " + error);
        }
        System.out.println("Expected:");
        System.out.println("  " + java.util.Arrays.toString(expected));
        System.out.println("Pass:");
        System.out.println("  " + pass);
        return pass;
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        public int[] dailyTemperatures(int[] temperatures) {
            int n = temperatures.length;
            int answer[] = new int[n];
            answer[n - 1] = 0;
            Deque<Integer> stack = new ArrayDeque<>();
            stack.push(n - 1);
            for (int i = n - 2; i >= 0; i--) {
                int current = temperatures[i];
                int top = temperatures[stack.peek()];
                if (current >= top) {
                    int days = 1;
                    while (!stack.isEmpty() && current >= top) {
                        days += answer[stack.pop()];
                        if (!stack.isEmpty()) {
                            top = temperatures[stack.peek()];
                        }
                    }
                    if (stack.isEmpty()) {
                        answer[i] = 0;
                    } else {
                        answer[i] = days;
                    }
                } else {
                    answer[i] = 1;
                }
                stack.push(i);
            }
            return answer;
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
