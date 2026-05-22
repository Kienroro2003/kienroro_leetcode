// You are given an integer array nums of length n.
//
// Assume arrk to be an array obtained by rotating nums by k positions clock-wise. We define the rotation function F on nums as follow:
//
// - F(k) = 0 * arrk[0] + 1 * arrk[1] + ... + (n - 1) * arrk[n - 1].
//
// Return the maximum value of F(0), F(1), ..., F(n-1).
//
// The test cases are generated so that the answer fits in a 32-bit integer.
//
// Example 1:
//
// Input: nums = [4,3,2,6]
// Output: 26
// Explanation:
// F(0) = (0 * 4) + (1 * 3) + (2 * 2) + (3 * 6) = 0 + 3 + 4 + 18 = 25
// F(1) = (0 * 6) + (1 * 4) + (2 * 3) + (3 * 2) = 0 + 4 + 6 + 6 = 16
// F(2) = (0 * 2) + (1 * 6) + (2 * 4) + (3 * 3) = 0 + 6 + 8 + 9 = 23
// F(3) = (0 * 3) + (1 * 2) + (2 * 6) + (3 * 4) = 0 + 2 + 12 + 12 = 26
// So the maximum value of F(0), F(1), F(2), F(3) is F(3) = 26.
//
// Example 2:
//
// Input: nums = [100]
// Output: 0
//
// Constraints:
//
// - n == nums.length
// - 1 <= n <= 105
// - -100 <= nums[i] <= 100

package com.kienroro.leetcode.editor.en;

public class RotateFunction {
    public static void main(String[] args) {
        RotateFunction outer = new RotateFunction();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        int[] numsCase1 = { 4, 3, 2, 6 };
        String numsCase1Text = java.util.Arrays.toString(numsCase1);
        int actual1 = solution.maxRotateFunction(numsCase1);
        int expected1 = 26;
        boolean pass1 = actual1 == expected1;
        total++;
        if (pass1)
            passed++;
        System.out.println("=== CASE 1 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + numsCase1Text);
        System.out.println("Actual:");
        System.out.println("  " + actual1);
        System.out.println("Expected:");
        System.out.println("  " + expected1);
        System.out.println("Pass:");
        System.out.println("  " + pass1);

        int[] numsCase2 = { 100 };
        String numsCase2Text = java.util.Arrays.toString(numsCase2);
        int actual2 = solution.maxRotateFunction(numsCase2);
        int expected2 = 0;
        boolean pass2 = actual2 == expected2;
        total++;
        if (pass2)
            passed++;
        System.out.println("=== CASE 2 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + numsCase2Text);
        System.out.println("Actual:");
        System.out.println("  " + actual2);
        System.out.println("Expected:");
        System.out.println("  " + expected2);
        System.out.println("Pass:");
        System.out.println("  " + pass2);

        int[] numsCase3 = { 1, 2, 3, 4, 5 };
        String numsCase3Text = java.util.Arrays.toString(numsCase3);
        int actual3 = solution.maxRotateFunction(numsCase3);
        int expected3 = 40;
        boolean pass3 = actual3 == expected3;
        total++;
        if (pass3)
            passed++;
        System.out.println("=== CASE 3 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + numsCase3Text);
        System.out.println("Actual:");
        System.out.println("  " + actual3);
        System.out.println("Expected:");
        System.out.println("  " + expected3);
        System.out.println("Pass:");
        System.out.println("  " + pass3);

        int[] numsCase4 = { -1, -2, -3 };
        String numsCase4Text = java.util.Arrays.toString(numsCase4);
        int actual4 = solution.maxRotateFunction(numsCase4);
        int expected4 = -5;
        boolean pass4 = actual4 == expected4;
        total++;
        if (pass4)
            passed++;
        System.out.println("=== CASE 4 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + numsCase4Text);
        System.out.println("Actual:");
        System.out.println("  " + actual4);
        System.out.println("Expected:");
        System.out.println("  " + expected4);
        System.out.println("Pass:");
        System.out.println("  " + pass4);

        int[] numsCase5 = { 0, 0, 0 };
        String numsCase5Text = java.util.Arrays.toString(numsCase5);
        int actual5 = solution.maxRotateFunction(numsCase5);
        int expected5 = 0;
        boolean pass5 = actual5 == expected5;
        total++;
        if (pass5)
            passed++;
        System.out.println("=== CASE 5 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + numsCase5Text);
        System.out.println("Actual:");
        System.out.println("  " + actual5);
        System.out.println("Expected:");
        System.out.println("  " + expected5);
        System.out.println("Pass:");
        System.out.println("  " + pass5);

        int[] numsCase6 = { 10, -10, 5 };
        String numsCase6Text = java.util.Arrays.toString(numsCase6);
        int actual6 = solution.maxRotateFunction(numsCase6);
        int expected6 = 25;
        boolean pass6 = actual6 == expected6;
        total++;
        if (pass6)
            passed++;
        System.out.println("=== CASE 6 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + numsCase6Text);
        System.out.println("Actual:");
        System.out.println("  " + actual6);
        System.out.println("Expected:");
        System.out.println("  " + expected6);
        System.out.println("Pass:");
        System.out.println("  " + pass6);

        int[] numsCase7 = { 8, 3, 1, 2 };
        String numsCase7Text = java.util.Arrays.toString(numsCase7);
        int actual7 = solution.maxRotateFunction(numsCase7);
        int expected7 = 29;
        boolean pass7 = actual7 == expected7;
        total++;
        if (pass7)
            passed++;
        System.out.println("=== CASE 7 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + numsCase7Text);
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
        public int maxRotateFunction(int[] nums) {
            int n = nums.length;
            int sum = 0;
            for (int num : nums) {
                sum += num;
            }
            int k = 0;
            for (int i = 0; i < n; i++) {
                k += i * nums[i];
            }
            int ans = k;
            for (int i = 1; i < n; i++) {
                k = k - ((n - 1) * nums[n - i]) + (sum - nums[n - i]);
                ans = Math.max(ans, k);
            }
            return ans;
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
