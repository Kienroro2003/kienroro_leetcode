// You are given two 0-indexedintegerpermutations A and B of length n.
//
// A prefix common array of A and B is an array C such that C[i] is equal to the count of numbers that are present at or before the index i in both A and B.
//
// Return the prefix common array ofAandB.
//
// A sequence of n integers is called a permutation if it contains all integers from 1 to n exactly once.
//
// Example 1:
//
// Input: A = [1,3,2,4], B = [3,1,2,4]
// Output: [0,2,3,4]
// Explanation: At i = 0: no number is common, so C[0] = 0.
// At i = 1: 1 and 3 are common in A and B, so C[1] = 2.
// At i = 2: 1, 2, and 3 are common in A and B, so C[2] = 3.
// At i = 3: 1, 2, 3, and 4 are common in A and B, so C[3] = 4.
//
// Example 2:
//
// Input: A = [2,3,1], B = [3,1,2]
// Output: [0,1,3]
// Explanation: At i = 0: no number is common, so C[0] = 0.
// At i = 1: only 3 is common in A and B, so C[1] = 1.
// At i = 2: 1, 2, and 3 are common in A and B, so C[2] = 3.
//
// Constraints:
//
// - 1 <= A.length == B.length == n <= 50
// - 1 <= A[i], B[i] <= n
// - It is guaranteed that A and B are both a permutation of n integers.

package com.kienroro.leetcode.editor.en;

public class FindThePrefixCommonArrayOfTwoArrays {
    public static void main(String[] args) {
        FindThePrefixCommonArrayOfTwoArrays outer = new FindThePrefixCommonArrayOfTwoArrays();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        int[] A1 = { 1, 3, 2, 4 };
        int[] B1 = { 3, 1, 2, 4 };
        int[] actual1 = solution.findThePrefixCommonArray(A1, B1);
        int[] expected1 = { 0, 2, 3, 4 };
        boolean pass1 = java.util.Arrays.equals(actual1, expected1);
        total++;
        if (pass1)
            passed++;
        System.out.println("=== CASE 1 ===");
        System.out.println("Input:");
        System.out.println("  A=" + java.util.Arrays.toString(A1));
        System.out.println("  B=" + java.util.Arrays.toString(B1));
        System.out.println("Actual:");
        System.out.println("  " + java.util.Arrays.toString(actual1));
        System.out.println("Expected:");
        System.out.println("  " + java.util.Arrays.toString(expected1));
        System.out.println("Pass:");
        System.out.println("  " + pass1);

        int[] A2 = { 2, 3, 1 };
        int[] B2 = { 3, 1, 2 };
        int[] actual2 = solution.findThePrefixCommonArray(A2, B2);
        int[] expected2 = { 0, 1, 3 };
        boolean pass2 = java.util.Arrays.equals(actual2, expected2);
        total++;
        if (pass2)
            passed++;
        System.out.println("=== CASE 2 ===");
        System.out.println("Input:");
        System.out.println("  A=" + java.util.Arrays.toString(A2));
        System.out.println("  B=" + java.util.Arrays.toString(B2));
        System.out.println("Actual:");
        System.out.println("  " + java.util.Arrays.toString(actual2));
        System.out.println("Expected:");
        System.out.println("  " + java.util.Arrays.toString(expected2));
        System.out.println("Pass:");
        System.out.println("  " + pass2);

        int[] A3 = { 1 };
        int[] B3 = { 1 };
        int[] actual3 = solution.findThePrefixCommonArray(A3, B3);
        int[] expected3 = { 1 };
        boolean pass3 = java.util.Arrays.equals(actual3, expected3);
        total++;
        if (pass3)
            passed++;
        System.out.println("=== CASE 3 ===");
        System.out.println("Input:");
        System.out.println("  A=" + java.util.Arrays.toString(A3));
        System.out.println("  B=" + java.util.Arrays.toString(B3));
        System.out.println("Actual:");
        System.out.println("  " + java.util.Arrays.toString(actual3));
        System.out.println("Expected:");
        System.out.println("  " + java.util.Arrays.toString(expected3));
        System.out.println("Pass:");
        System.out.println("  " + pass3);

        int[] A4 = { 1, 2, 3, 4, 5 };
        int[] B4 = { 1, 2, 3, 4, 5 };
        int[] actual4 = solution.findThePrefixCommonArray(A4, B4);
        int[] expected4 = { 1, 2, 3, 4, 5 };
        boolean pass4 = java.util.Arrays.equals(actual4, expected4);
        total++;
        if (pass4)
            passed++;
        System.out.println("=== CASE 4 ===");
        System.out.println("Input:");
        System.out.println("  A=" + java.util.Arrays.toString(A4));
        System.out.println("  B=" + java.util.Arrays.toString(B4));
        System.out.println("Actual:");
        System.out.println("  " + java.util.Arrays.toString(actual4));
        System.out.println("Expected:");
        System.out.println("  " + java.util.Arrays.toString(expected4));
        System.out.println("Pass:");
        System.out.println("  " + pass4);

        int[] A5 = { 1, 2, 3, 4, 5 };
        int[] B5 = { 5, 4, 3, 2, 1 };
        int[] actual5 = solution.findThePrefixCommonArray(A5, B5);
        int[] expected5 = { 0, 0, 1, 3, 5 };
        boolean pass5 = java.util.Arrays.equals(actual5, expected5);
        total++;
        if (pass5)
            passed++;
        System.out.println("=== CASE 5 ===");
        System.out.println("Input:");
        System.out.println("  A=" + java.util.Arrays.toString(A5));
        System.out.println("  B=" + java.util.Arrays.toString(B5));
        System.out.println("Actual:");
        System.out.println("  " + java.util.Arrays.toString(actual5));
        System.out.println("Expected:");
        System.out.println("  " + java.util.Arrays.toString(expected5));
        System.out.println("Pass:");
        System.out.println("  " + pass5);

        int[] A6 = { 1, 2, 3, 4, 5, 6 };
        int[] B6 = { 4, 5, 6, 1, 2, 3 };
        int[] actual6 = solution.findThePrefixCommonArray(A6, B6);
        int[] expected6 = { 0, 0, 0, 2, 4, 6 };
        boolean pass6 = java.util.Arrays.equals(actual6, expected6);
        total++;
        if (pass6)
            passed++;
        System.out.println("=== CASE 6 ===");
        System.out.println("Input:");
        System.out.println("  A=" + java.util.Arrays.toString(A6));
        System.out.println("  B=" + java.util.Arrays.toString(B6));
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
        public int[] findThePrefixCommonArray(int[] A, int[] B) {
            int n = A.length;
            boolean[] presentInA = new boolean[n];
            boolean[] presentInB = new boolean[n];
            presentInA[A[0] - 1] = true;
            presentInB[B[0] - 1] = true;
            int[] ans = new int[n];
            if (A[0] == B[0]) {
                ans[0] = 1;
            }
            for (int i = 1; i < n; i++) {
                presentInA[A[i] - 1] = true;
                presentInB[B[i] - 1] = true;
                ans[i] += ans[i - 1];
                if (B[i] == A[i]) {
                    ans[i]++;
                    continue;
                }
                if (presentInA[B[i] - 1]) {
                    ans[i]++;
                }
                if (presentInB[A[i] - 1]) {
                    ans[i]++;
                }
            }
            return ans;
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
