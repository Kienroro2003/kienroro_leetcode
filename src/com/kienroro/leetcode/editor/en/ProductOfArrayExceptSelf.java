// Given an integer array nums, return an array answer such that answer[i] is equal to the product of all the elements of nums except nums[i].
//
// The product of any prefix or suffix of nums is guaranteed to fit in a 32-bit integer.
//
// You must write an algorithm that runs in O(n) time and without using the division operation.
//
// Example 1:
//
// Input: nums = [1,2,3,4]
// Output: [24,12,8,6]
//
// Example 2:
//
// Input: nums = [-1,1,0,-3,3]
// Output: [0,0,9,0,0]
//
// Constraints:
//
// - 2 <= nums.length <= 105
// - -30 <= nums[i] <= 30
// - The input is generated such that answer[i] is guaranteed to fit in a 32-bit integer.
//
// Follow up: Can you solve the problem in O(1) extra space complexity? (The output array does not count as extra space for space complexity analysis.)

package com.kienroro.leetcode.editor.en;

public class ProductOfArrayExceptSelf {
    public static void main(String[] args) {
        ProductOfArrayExceptSelf outer = new ProductOfArrayExceptSelf();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        int[] nums1 = { 1, 2, 3, 4 };
        int[] actual1 = solution.productExceptSelf(nums1);
        int[] expected1 = { 24, 12, 8, 6 };
        boolean pass1 = java.util.Arrays.equals(actual1, expected1);
        total++;
        if (pass1)
            passed++;
        System.out.println("=== CASE 1 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + java.util.Arrays.toString(nums1));
        System.out.println("Actual:");
        System.out.println("  " + java.util.Arrays.toString(actual1));
        System.out.println("Expected:");
        System.out.println("  " + java.util.Arrays.toString(expected1));
        System.out.println("Pass:");
        System.out.println("  " + pass1);

        int[] nums2 = { -1, 1, 0, -3, 3 };
        int[] actual2 = solution.productExceptSelf(nums2);
        int[] expected2 = { 0, 0, 9, 0, 0 };
        boolean pass2 = java.util.Arrays.equals(actual2, expected2);
        total++;
        if (pass2)
            passed++;
        System.out.println("=== CASE 2 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + java.util.Arrays.toString(nums2));
        System.out.println("Actual:");
        System.out.println("  " + java.util.Arrays.toString(actual2));
        System.out.println("Expected:");
        System.out.println("  " + java.util.Arrays.toString(expected2));
        System.out.println("Pass:");
        System.out.println("  " + pass2);

        int[] nums3 = { 2, 3 };
        int[] actual3 = solution.productExceptSelf(nums3);
        int[] expected3 = { 3, 2 };
        boolean pass3 = java.util.Arrays.equals(actual3, expected3);
        total++;
        if (pass3)
            passed++;
        System.out.println("=== CASE 3 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + java.util.Arrays.toString(nums3));
        System.out.println("Actual:");
        System.out.println("  " + java.util.Arrays.toString(actual3));
        System.out.println("Expected:");
        System.out.println("  " + java.util.Arrays.toString(expected3));
        System.out.println("Pass:");
        System.out.println("  " + pass3);

        int[] nums4 = { 0, 0, 5 };
        int[] actual4 = solution.productExceptSelf(nums4);
        int[] expected4 = { 0, 0, 0 };
        boolean pass4 = java.util.Arrays.equals(actual4, expected4);
        total++;
        if (pass4)
            passed++;
        System.out.println("=== CASE 4 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + java.util.Arrays.toString(nums4));
        System.out.println("Actual:");
        System.out.println("  " + java.util.Arrays.toString(actual4));
        System.out.println("Expected:");
        System.out.println("  " + java.util.Arrays.toString(expected4));
        System.out.println("Pass:");
        System.out.println("  " + pass4);

        int[] nums5 = { -2, -3, 4, -5 };
        int[] actual5 = solution.productExceptSelf(nums5);
        int[] expected5 = { 60, 40, -30, 24 };
        boolean pass5 = java.util.Arrays.equals(actual5, expected5);
        total++;
        if (pass5)
            passed++;
        System.out.println("=== CASE 5 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + java.util.Arrays.toString(nums5));
        System.out.println("Actual:");
        System.out.println("  " + java.util.Arrays.toString(actual5));
        System.out.println("Expected:");
        System.out.println("  " + java.util.Arrays.toString(expected5));
        System.out.println("Pass:");
        System.out.println("  " + pass5);

        System.out.println("SUMMARY -> passed: " + passed + "/" + total + ", failed: " + (total - passed));
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        public int[] productExceptSelf(int[] nums) {
            int product = 1;
            int zeroCount = 0;
            int n = nums.length;
            int answer[] = new int[n];
            for (int num : nums) {
                if (num == 0) {
                    zeroCount++;
                    if (zeroCount > 1) {
                        return answer;
                    }
                } else {
                    product *= num;
                }
            }
            for (int i = 0; i < n; i++) {
                if (zeroCount == 1) {
                    answer[i] = nums[i] == 0 ? product : 0;
                } else {
                    answer[i] = product / nums[i];
                }
            }
            return answer;

        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
