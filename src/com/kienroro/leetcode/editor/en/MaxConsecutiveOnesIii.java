// Given a binary array nums and an integer k, return the maximum number of consecutive1's in the array if you can flip at most k 0's.
//
// Example 1:
//
// Input: nums = [1,1,1,0,0,0,1,1,1,1,0], k = 2
// Output: 6
// Explanation: [1,1,1,0,0,1,1,1,1,1,1]
// Bolded numbers were flipped from 0 to 1. The longest subarray is underlined.
//
// Example 2:
//
// Input: nums = [0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1], k = 3
// Output: 10
// Explanation: [0,0,1,1,1,1,1,1,1,1,1,1,0,0,0,1,1,1,1]
// Bolded numbers were flipped from 0 to 1. The longest subarray is underlined.
//
// Constraints:
//
// - 1 <= nums.length <= 105
// - nums[i] is either 0 or 1.
// - 0 <= k <= nums.length

package com.kienroro.leetcode.editor.en;

public class MaxConsecutiveOnesIii {
    public static void main(String[] args) {
        MaxConsecutiveOnesIii outer = new MaxConsecutiveOnesIii();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        int[] nums1 = { 1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0 };
        int k1 = 2;
        int actual1 = solution.longestOnes(nums1, k1);
        int expected1 = 6;
        boolean pass1 = actual1 == expected1;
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

        int[] nums2 = { 0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1 };
        int k2 = 3;
        int actual2 = solution.longestOnes(nums2, k2);
        int expected2 = 10;
        boolean pass2 = actual2 == expected2;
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

        int[] nums3 = { 1, 1, 1, 1 };
        int k3 = 0;
        int actual3 = solution.longestOnes(nums3, k3);
        int expected3 = 4;
        boolean pass3 = actual3 == expected3;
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

        int[] nums4 = { 0, 0, 0, 0 };
        int k4 = 2;
        int actual4 = solution.longestOnes(nums4, k4);
        int expected4 = 2;
        boolean pass4 = actual4 == expected4;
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

        int[] nums5 = { 1, 0, 1, 0, 1 };
        int k5 = 1;
        int actual5 = solution.longestOnes(nums5, k5);
        int expected5 = 3;
        boolean pass5 = actual5 == expected5;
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

        int[] nums6 = { 0 };
        int k6 = 0;
        int actual6 = solution.longestOnes(nums6, k6);
        int expected6 = 0;
        boolean pass6 = actual6 == expected6;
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
        public int longestOnes(int[] nums, int k) {
            int count = 0;
            int ans = 0;
            int n = nums.length;
            for (int i = 0; i < n; i++) {
                int current = nums[i];
                if (current == 1) {
                    count++;
                } else {
                    if (k != 0) {
                        count++;
                        k--;
                    } else {
                        if (nums[i - count] == 1) {
                            while (nums[i - count] == 1) {
                                count--;
                            }
                        }
                    }
                }
                ans = Math.max(count, ans);
            }
            return ans;
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
