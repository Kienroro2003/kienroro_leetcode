// Given an integer array nums, return true if any value appears at least twice in the array, and return false if every element is distinct.
//
// Example 1:
//
// Input: nums = [1,2,3,1]
//
// Output: true
//
// Explanation:
//
// The element 1 occurs at the indices 0 and 3.
//
// Example 2:
//
// Input: nums = [1,2,3,4]
//
// Output: false
//
// Explanation:
//
// All elements are distinct.
//
// Example 3:
//
// Input: nums = [1,1,1,3,3,4,3,2,4,2]
//
// Output: true
//
// Constraints:
//
// - 1 <= nums.length <= 105
// - -109 <= nums[i] <= 109

package com.kienroro.leetcode.editor.en;

import java.util.Arrays;

public class ContainsDuplicate {
    public static void main(String[] args) {
        ContainsDuplicate outer = new ContainsDuplicate();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        int[] nums1 = { 1, 2, 3, 1 };
        boolean actual1 = solution.containsDuplicate(nums1);
        boolean expected1 = true;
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

        int[] nums2 = { 1, 2, 3, 4 };
        boolean actual2 = solution.containsDuplicate(nums2);
        boolean expected2 = false;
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

        int[] nums3 = { 1, 1, 1, 3, 3, 4, 3, 2, 4, 2 };
        boolean actual3 = solution.containsDuplicate(nums3);
        boolean expected3 = true;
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

        int[] nums4 = { 42 };
        boolean actual4 = solution.containsDuplicate(nums4);
        boolean expected4 = false;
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

        int[] nums5 = { -1, 0, 5, -1 };
        boolean actual5 = solution.containsDuplicate(nums5);
        boolean expected5 = true;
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

        System.out.println("SUMMARY -> passed: " + passed + "/" + total + ", failed: " + (total - passed));
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        public boolean containsDuplicate(int[] nums) {
            return Arrays.stream(nums).distinct().count() != nums.length;

        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
