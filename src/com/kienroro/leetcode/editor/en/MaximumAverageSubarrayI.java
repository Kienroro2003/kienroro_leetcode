// You are given an integer array nums consisting of n elements, and an integer k.
//
// Find a contiguous subarray whose length is equal to k that has the maximum average value and return this value. Any answer with a calculation error less than 10-5 will be accepted.
//
// Example 1:
//
// Input: nums = [1,12,-5,-6,50,3], k = 4
// Output: 12.75000
// Explanation: Maximum average is (12 - 5 - 6 + 50) / 4 = 51 / 4 = 12.75
//
// Example 2:
//
// Input: nums = [5], k = 1
// Output: 5.00000
//
// Constraints:
//
// - n == nums.length
// - 1 <= k <= n <= 105
// - -104 <= nums[i] <= 104

package com.kienroro.leetcode.editor.en;

import java.util.Arrays;

public class MaximumAverageSubarrayI {
    public static void main(String[] args) {
        MaximumAverageSubarrayI outer = new MaximumAverageSubarrayI();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        int[] nums1 = { 1, 12, -5, -6, 50, 3 };
        int k1 = 4;
        double actual1 = solution.findMaxAverage(nums1, k1);
        double expected1 = 12.75;
        boolean pass1 = Math.abs(actual1 - expected1) <= 1e-5;
        total++;
        if (pass1)
            passed++;
        System.out.println("=== CASE 1 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + java.util.Arrays.toString(nums1));
        System.out.println("  k=" + k1);
        System.out.println("Actual:");
        System.out.println("  " + actual1);
        System.out.println("Expected:");
        System.out.println("  " + expected1);
        System.out.println("Pass:");
        System.out.println("  " + pass1);

        int[] nums2 = { 5 };
        int k2 = 1;
        double actual2 = solution.findMaxAverage(nums2, k2);
        double expected2 = 5.0;
        boolean pass2 = Math.abs(actual2 - expected2) <= 1e-5;
        total++;
        if (pass2)
            passed++;
        System.out.println("=== CASE 2 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + java.util.Arrays.toString(nums2));
        System.out.println("  k=" + k2);
        System.out.println("Actual:");
        System.out.println("  " + actual2);
        System.out.println("Expected:");
        System.out.println("  " + expected2);
        System.out.println("Pass:");
        System.out.println("  " + pass2);

        int[] nums3 = { -1, -12, -5, -6, -50, -3 };
        int k3 = 2;
        double actual3 = solution.findMaxAverage(nums3, k3);
        double expected3 = -5.5;
        boolean pass3 = Math.abs(actual3 - expected3) <= 1e-5;
        total++;
        if (pass3)
            passed++;
        System.out.println("=== CASE 3 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + java.util.Arrays.toString(nums3));
        System.out.println("  k=" + k3);
        System.out.println("Actual:");
        System.out.println("  " + actual3);
        System.out.println("Expected:");
        System.out.println("  " + expected3);
        System.out.println("Pass:");
        System.out.println("  " + pass3);

        int[] nums4 = { 0, 4, 0, 3, 2 };
        int k4 = 1;
        double actual4 = solution.findMaxAverage(nums4, k4);
        double expected4 = 4.0;
        boolean pass4 = Math.abs(actual4 - expected4) <= 1e-5;
        total++;
        if (pass4)
            passed++;
        System.out.println("=== CASE 4 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + java.util.Arrays.toString(nums4));
        System.out.println("  k=" + k4);
        System.out.println("Actual:");
        System.out.println("  " + actual4);
        System.out.println("Expected:");
        System.out.println("  " + expected4);
        System.out.println("Pass:");
        System.out.println("  " + pass4);

        int[] nums5 = { 3, 3, 4, 3, 0 };
        int k5 = 5;
        double actual5 = solution.findMaxAverage(nums5, k5);
        double expected5 = 2.6;
        boolean pass5 = Math.abs(actual5 - expected5) <= 1e-5;
        total++;
        if (pass5)
            passed++;
        System.out.println("=== CASE 5 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + java.util.Arrays.toString(nums5));
        System.out.println("  k=" + k5);
        System.out.println("Actual:");
        System.out.println("  " + actual5);
        System.out.println("Expected:");
        System.out.println("  " + expected5);
        System.out.println("Pass:");
        System.out.println("  " + pass5);

        int[] nums6 = { 9, 7, 3, 5, 6, 2 };
        int k6 = 3;
        double actual6 = solution.findMaxAverage(nums6, k6);
        double expected6 = 19.0 / 3.0;
        boolean pass6 = Math.abs(actual6 - expected6) <= 1e-5;
        total++;
        if (pass6)
            passed++;
        System.out.println("=== CASE 6 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + java.util.Arrays.toString(nums6));
        System.out.println("  k=" + k6);
        System.out.println("Actual:");
        System.out.println("  " + actual6);
        System.out.println("Expected:");
        System.out.println("  " + expected6);
        System.out.println("Pass:");
        System.out.println("  " + pass6);

        System.out.println("SUMMARY -> passed: " + passed + "/" + total + ", failed: " + (total - passed));
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        public double findMaxAverage(int[] nums, int k) {
            int sumK = Arrays.stream(nums).limit(k).sum();
            double ans = sumK / (double) k;
            for (int i = k; i < nums.length; i++) {
                sumK = sumK - nums[i - k] + nums[i];
                ans = Math.max(ans, sumK / (double) k);
            }
            return ans;
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
