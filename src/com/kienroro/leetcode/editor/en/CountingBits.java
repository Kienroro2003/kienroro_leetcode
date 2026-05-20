// Given an integer n, return an arrayansof lengthn + 1such that for eachi(0 <= i <= n),ans[i]is the number of1's in the binary representation ofi.
//
// Example 1:
//
// Input: n = 2
// Output: [0,1,1]
// Explanation:
// 0 --> 0
// 1 --> 1
// 2 --> 10
//
// Example 2:
//
// Input: n = 5
// Output: [0,1,1,2,1,2]
// Explanation:
// 0 --> 0
// 1 --> 1
// 2 --> 10
// 3 --> 11
// 4 --> 100
// 5 --> 101
//
// Constraints:
//
// - 0 <= n <= 105
//
// Follow up:
//
// - It is very easy to come up with a solution with a runtime of O(n log n). Can you do it in linear time O(n) and possibly in a single pass?
// - Can you do it without using any built-in function (i.e., like __builtin_popcount in C++)?

package com.kienroro.leetcode.editor.en;

public class CountingBits {
    public static void main(String[] args) {
        CountingBits outer = new CountingBits();
        Solution solution = outer.new Solution();

        solution.countBits(5);

        int passed = 0;
        int total = 0;

        int n1 = 0;
        int[] actual1 = solution.countBits(n1);
        int[] expected1 = { 0 };
        boolean pass1 = java.util.Arrays.equals(actual1, expected1);
        total++;
        if (pass1)
            passed++;
        System.out.println("=== CASE 1 ===");
        System.out.println("Input:");
        System.out.println("  n=" + n1);
        System.out.println("Actual:");
        System.out.println("  " + java.util.Arrays.toString(actual1));
        System.out.println("Expected:");
        System.out.println("  " + java.util.Arrays.toString(expected1));
        System.out.println("Pass:");
        System.out.println("  " + pass1);

        int n2 = 1;
        int[] actual2 = solution.countBits(n2);
        int[] expected2 = { 0, 1 };
        boolean pass2 = java.util.Arrays.equals(actual2, expected2);
        total++;
        if (pass2)
            passed++;
        System.out.println("=== CASE 2 ===");
        System.out.println("Input:");
        System.out.println("  n=" + n2);
        System.out.println("Actual:");
        System.out.println("  " + java.util.Arrays.toString(actual2));
        System.out.println("Expected:");
        System.out.println("  " + java.util.Arrays.toString(expected2));
        System.out.println("Pass:");
        System.out.println("  " + pass2);

        int n3 = 2;
        int[] actual3 = solution.countBits(n3);
        int[] expected3 = { 0, 1, 1 };
        boolean pass3 = java.util.Arrays.equals(actual3, expected3);
        total++;
        if (pass3)
            passed++;
        System.out.println("=== CASE 3 ===");
        System.out.println("Input:");
        System.out.println("  n=" + n3);
        System.out.println("Actual:");
        System.out.println("  " + java.util.Arrays.toString(actual3));
        System.out.println("Expected:");
        System.out.println("  " + java.util.Arrays.toString(expected3));
        System.out.println("Pass:");
        System.out.println("  " + pass3);

        int n4 = 5;
        int[] actual4 = solution.countBits(n4);
        int[] expected4 = { 0, 1, 1, 2, 1, 2 };
        boolean pass4 = java.util.Arrays.equals(actual4, expected4);
        total++;
        if (pass4)
            passed++;
        System.out.println("=== CASE 4 ===");
        System.out.println("Input:");
        System.out.println("  n=" + n4);
        System.out.println("Actual:");
        System.out.println("  " + java.util.Arrays.toString(actual4));
        System.out.println("Expected:");
        System.out.println("  " + java.util.Arrays.toString(expected4));
        System.out.println("Pass:");
        System.out.println("  " + pass4);

        int n5 = 8;
        int[] actual5 = solution.countBits(n5);
        int[] expected5 = { 0, 1, 1, 2, 1, 2, 2, 3, 1 };
        boolean pass5 = java.util.Arrays.equals(actual5, expected5);
        total++;
        if (pass5)
            passed++;
        System.out.println("=== CASE 5 ===");
        System.out.println("Input:");
        System.out.println("  n=" + n5);
        System.out.println("Actual:");
        System.out.println("  " + java.util.Arrays.toString(actual5));
        System.out.println("Expected:");
        System.out.println("  " + java.util.Arrays.toString(expected5));
        System.out.println("Pass:");
        System.out.println("  " + pass5);

        int n6 = 16;
        int[] actual6 = solution.countBits(n6);
        int[] expected6 = { 0, 1, 1, 2, 1, 2, 2, 3, 1, 2, 2, 3, 2, 3, 3, 4, 1 };
        boolean pass6 = java.util.Arrays.equals(actual6, expected6);
        total++;
        if (pass6)
            passed++;
        System.out.println("=== CASE 6 ===");
        System.out.println("Input:");
        System.out.println("  n=" + n6);
        System.out.println("Actual:");
        System.out.println("  " + java.util.Arrays.toString(actual6));
        System.out.println("Expected:");
        System.out.println("  " + java.util.Arrays.toString(expected6));
        System.out.println("Pass:");
        System.out.println("  " + pass6);

        System.out.println("SUMMARY -> passed: " + passed + "/" + total + ", failed: " + (total - passed));
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        public int[] countBits(int n) {
            int[] ans = new int[n + 1];
            for (int i = 0; i <= n; i++) {
                ans[i] = ans[i >> 1] + (i & 1);
            }
            return ans;

        }

        public int bitCount(int n) {
            int count = 0;
            while (n > 0) {
                count += n & 1;
                n >>= 1;
            }
            return count;
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
