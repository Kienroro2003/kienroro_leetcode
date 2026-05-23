// Given a binary array nums, you should delete one element from it.
//
// Return the size of the longest non-empty subarray containing only1's in the resulting array. Return 0 if there is no such subarray.
//
// Example 1:
//
// Input: nums = [1,1,0,1]
// Output: 3
// Explanation: After deleting the number in position 2, [1,1,1] contains 3 numbers with value of 1's.
//
// Example 2:
//
// Input: nums = [0,1,1,1,0,1,1,0,1]
// Output: 5
// Explanation: After deleting the number in position 4, [0,1,1,1,1,1,0,1] longest subarray with value of 1's is [1,1,1,1,1].
//
// Example 3:
//
// Input: nums = [1,1,1]
// Output: 2
// Explanation: You must delete one element.
//
// Constraints:
//
// - 1 <= nums.length <= 105
// - nums[i] is either 0 or 1.

package com.kienroro.leetcode.editor.en;

public class LongestSubarrayOf1sAfterDeletingOneElement {
    public static void main(String[] args) {
        LongestSubarrayOf1sAfterDeletingOneElement outer = new LongestSubarrayOf1sAfterDeletingOneElement();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        int[] nums1 = { 1, 1, 0, 1 };
        int actual1 = solution.longestSubarray(nums1);
        int expected1 = 3;
        boolean pass1 = actual1 == expected1;
        total++;
        if (pass1)
            passed++;
        System.out.println("=== CASE 1 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + java.util.Arrays.toString(nums1));
        System.out.println("Actual:");
        System.out.println("  " + actual1);
        System.out.println("Expected:");
        System.out.println("  " + expected1);
        System.out.println("Pass:");
        System.out.println("  " + pass1);
        System.out.println();

        int[] nums2 = { 0, 1, 1, 1, 0, 1, 1, 0, 1 };
        int actual2 = solution.longestSubarray(nums2);
        int expected2 = 5;
        boolean pass2 = actual2 == expected2;
        total++;
        if (pass2)
            passed++;
        System.out.println("=== CASE 2 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + java.util.Arrays.toString(nums2));
        System.out.println("Actual:");
        System.out.println("  " + actual2);
        System.out.println("Expected:");
        System.out.println("  " + expected2);
        System.out.println("Pass:");
        System.out.println("  " + pass2);
        System.out.println();

        int[] nums3 = { 1, 1, 1 };
        int actual3 = solution.longestSubarray(nums3);
        int expected3 = 2;
        boolean pass3 = actual3 == expected3;
        total++;
        if (pass3)
            passed++;
        System.out.println("=== CASE 3 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + java.util.Arrays.toString(nums3));
        System.out.println("Actual:");
        System.out.println("  " + actual3);
        System.out.println("Expected:");
        System.out.println("  " + expected3);
        System.out.println("Pass:");
        System.out.println("  " + pass3);
        System.out.println();

        int[] nums4 = { 0, 0, 0 };
        int actual4 = solution.longestSubarray(nums4);
        int expected4 = 0;
        boolean pass4 = actual4 == expected4;
        total++;
        if (pass4)
            passed++;
        System.out.println("=== CASE 4 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + java.util.Arrays.toString(nums4));
        System.out.println("Actual:");
        System.out.println("  " + actual4);
        System.out.println("Expected:");
        System.out.println("  " + expected4);
        System.out.println("Pass:");
        System.out.println("  " + pass4);
        System.out.println();

        int[] nums5 = { 1, 0, 1, 1, 0, 1 };
        int actual5 = solution.longestSubarray(nums5);
        int expected5 = 3;
        boolean pass5 = actual5 == expected5;
        total++;
        if (pass5)
            passed++;
        System.out.println("=== CASE 5 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + java.util.Arrays.toString(nums5));
        System.out.println("Actual:");
        System.out.println("  " + actual5);
        System.out.println("Expected:");
        System.out.println("  " + expected5);
        System.out.println("Pass:");
        System.out.println("  " + pass5);
        System.out.println();

        int[] nums6 = { 0, 1, 1, 1 };
        int actual6 = solution.longestSubarray(nums6);
        int expected6 = 3;
        boolean pass6 = actual6 == expected6;
        total++;
        if (pass6)
            passed++;
        System.out.println("=== CASE 6 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + java.util.Arrays.toString(nums6));
        System.out.println("Actual:");
        System.out.println("  " + actual6);
        System.out.println("Expected:");
        System.out.println("  " + expected6);
        System.out.println("Pass:");
        System.out.println("  " + pass6);
        System.out.println();

        int[] nums7 = { 1 };
        int actual7 = solution.longestSubarray(nums7);
        int expected7 = 0;
        boolean pass7 = actual7 == expected7;
        total++;
        if (pass7)
            passed++;
        System.out.println("=== CASE 7 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + java.util.Arrays.toString(nums7));
        System.out.println("Actual:");
        System.out.println("  " + actual7);
        System.out.println("Expected:");
        System.out.println("  " + expected7);
        System.out.println("Pass:");
        System.out.println("  " + pass7);
        System.out.println();

        int[] nums8 = { 0 };
        int actual8 = solution.longestSubarray(nums8);
        int expected8 = 0;
        boolean pass8 = actual8 == expected8;
        total++;
        if (pass8)
            passed++;
        System.out.println("=== CASE 8 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + java.util.Arrays.toString(nums8));
        System.out.println("Actual:");
        System.out.println("  " + actual8);
        System.out.println("Expected:");
        System.out.println("  " + expected8);
        System.out.println("Pass:");
        System.out.println("  " + pass8);
        System.out.println();

        System.out.println("SUMMARY -> passed: " + passed + "/" + total + ", failed: " + (total - passed));
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        public int longestSubarray(int[] nums) {
            int ans = 0;
            int count = 0;
            int prevCount = 0;
            int n = nums.length;
            for (int i = 0; i < n; i++) {
                if (nums[i] == 0) {
                    count -= prevCount;
                    if (count <= 0) {
                        count = 0;
                    }
                    prevCount = count;
                } else {
                    count++;
                }
                ans = Math.max(count, ans);
            }
            return ans == n ? ans - 1 : ans;
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
