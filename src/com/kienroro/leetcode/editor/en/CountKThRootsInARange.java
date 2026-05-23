// You are given three integers l, r, and k.
//
// An integer y is said to be a perfect kth power if there exists an integer x such that y = xk.
//
// Return the number of integers y in the range [l, r] (inclusive) that are perfect kth powers.
//
// Example 1:
//
// Input: l = 1, r = 9, k = 3
//
// Output: 2
//
// Explanation:
//
// The perfect cubes in the range [1, 9] are:
//
// - 1 = 13
// - 8 = 23
//
// Hence, the answer is 2.
//
// Example 2:
//
// Input: l = 8, r = 30, k = 2
//
// Output: 3
//
// Explanation:
//
// The perfect squares in the range [8, 30] are:
//
// - 9 = 32
// - 16 = 42
// - 25 = 52
//
// Hence, the answer is 3.
//
// Constraints:
//
// - 0 <= l <= r <= 109
// - 1 <= k <= 30

package com.kienroro.leetcode.editor.en;

public class CountKThRootsInARange {
    public static void main(String[] args) {
        CountKThRootsInARange outer = new CountKThRootsInARange();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        int l1 = 1;
        int r1 = 9;
        int k1 = 3;
        int actual1 = solution.countKthRoots(l1, r1, k1);
        int expected1 = 2;
        boolean pass1 = actual1 == expected1;
        total++;
        if (pass1)
            passed++;
        System.out.println("=== CASE 1 ===");
        System.out.println("Input:");
        System.out.println("  l=" + l1 + ", r=" + r1 + ", k=" + k1);
        System.out.println("Actual:");
        System.out.println("  " + actual1);
        System.out.println("Expected:");
        System.out.println("  " + expected1);
        System.out.println("Pass:");
        System.out.println("  " + pass1);

        int l2 = 8;
        int r2 = 30;
        int k2 = 2;
        int actual2 = solution.countKthRoots(l2, r2, k2);
        int expected2 = 3;
        boolean pass2 = actual2 == expected2;
        total++;
        if (pass2)
            passed++;
        System.out.println("=== CASE 2 ===");
        System.out.println("Input:");
        System.out.println("  l=" + l2 + ", r=" + r2 + ", k=" + k2);
        System.out.println("Actual:");
        System.out.println("  " + actual2);
        System.out.println("Expected:");
        System.out.println("  " + expected2);
        System.out.println("Pass:");
        System.out.println("  " + pass2);

        int l3 = 0;
        int r3 = 10;
        int k3 = 2;
        int actual3 = solution.countKthRoots(l3, r3, k3);
        int expected3 = 4;
        boolean pass3 = actual3 == expected3;
        total++;
        if (pass3)
            passed++;
        System.out.println("=== CASE 3 ===");
        System.out.println("Input:");
        System.out.println("  l=" + l3 + ", r=" + r3 + ", k=" + k3);
        System.out.println("Actual:");
        System.out.println("  " + actual3);
        System.out.println("Expected:");
        System.out.println("  " + expected3);
        System.out.println("Pass:");
        System.out.println("  " + pass3);

        int l4 = 5;
        int r4 = 8;
        int k4 = 1;
        int actual4 = solution.countKthRoots(l4, r4, k4);
        int expected4 = 4;
        boolean pass4 = actual4 == expected4;
        total++;
        if (pass4)
            passed++;
        System.out.println("=== CASE 4 ===");
        System.out.println("Input:");
        System.out.println("  l=" + l4 + ", r=" + r4 + ", k=" + k4);
        System.out.println("Actual:");
        System.out.println("  " + actual4);
        System.out.println("Expected:");
        System.out.println("  " + expected4);
        System.out.println("Pass:");
        System.out.println("  " + pass4);

        int l5 = 15;
        int r5 = 80;
        int k5 = 3;
        int actual5 = solution.countKthRoots(l5, r5, k5);
        int expected5 = 2;
        boolean pass5 = actual5 == expected5;
        total++;
        if (pass5)
            passed++;
        System.out.println("=== CASE 5 ===");
        System.out.println("Input:");
        System.out.println("  l=" + l5 + ", r=" + r5 + ", k=" + k5);
        System.out.println("Actual:");
        System.out.println("  " + actual5);
        System.out.println("Expected:");
        System.out.println("  " + expected5);
        System.out.println("Pass:");
        System.out.println("  " + pass5);

        int l6 = 2;
        int r6 = 7;
        int k6 = 2;
        int actual6 = solution.countKthRoots(l6, r6, k6);
        int expected6 = 1;
        boolean pass6 = actual6 == expected6;
        total++;
        if (pass6)
            passed++;
        System.out.println("=== CASE 6 ===");
        System.out.println("Input:");
        System.out.println("  l=" + l6 + ", r=" + r6 + ", k=" + k6);
        System.out.println("Actual:");
        System.out.println("  " + actual6);
        System.out.println("Expected:");
        System.out.println("  " + expected6);
        System.out.println("Pass:");
        System.out.println("  " + pass6);

        int l7 = 1;
        int r7 = 1_000_000_000;
        int k7 = 30;
        int actual7 = solution.countKthRoots(l7, r7, k7);
        int expected7 = 1;
        boolean pass7 = actual7 == expected7;
        total++;
        if (pass7)
            passed++;
        System.out.println("=== CASE 7 ===");
        System.out.println("Input:");
        System.out.println("  l=" + l7 + ", r=" + r7 + ", k=" + k7);
        System.out.println("Actual:");
        System.out.println("  " + actual7);
        System.out.println("Expected:");
        System.out.println("  " + expected7);
        System.out.println("Pass:");
        System.out.println("  " + pass7);

        System.out.println("SUMMARY -> passed: " + passed + "/" + total + ", failed: " + (total - passed));
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        public int countKthRoots(int l, int r, int k) {
            l = (int) Math.ceil(Math.pow(l, 1.0 / k));
            r = (int) Math.floor(Math.pow(r, 1.0 / k) + 1e-9);
            return r - l + 1;

        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
