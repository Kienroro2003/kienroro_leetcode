// Given an array nums of n integers where nums[i] is in the range [1, n], return an array of all the integers in the range [1, n] that do not appear in nums.
//
// Example 1:
//
// Input: nums = [4,3,2,7,8,2,3,1]
// Output: [5,6]
//
// Example 2:
//
// Input: nums = [1,1]
// Output: [2]
//
// Constraints:
//
// - n == nums.length
// - 1 <= n <= 105
// - 1 <= nums[i] <= n
//
// Follow up: Could you do it without extra space and in O(n) runtime? You may assume the returned list does not count as extra space.

package com.kienroro.leetcode.editor.en;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class FindAllNumbersDisappearedInAnArray {
    public static void main(String[] args) {
        FindAllNumbersDisappearedInAnArray outer = new FindAllNumbersDisappearedInAnArray();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        boolean pass1 = runCase(1, solution, new int[] { 4, 3, 2, 7, 8, 2, 3, 1 }, java.util.Arrays.asList(5, 6));
        total++;
        if (pass1)
            passed++;

        boolean pass2 = runCase(2, solution, new int[] { 1, 1 }, java.util.Arrays.asList(2));
        total++;
        if (pass2)
            passed++;

        boolean pass3 = runCase(3, solution, new int[] { 1, 2, 3, 4, 5 }, java.util.Collections.emptyList());
        total++;
        if (pass3)
            passed++;

        boolean pass4 = runCase(4, solution, new int[] { 2, 2, 2, 2 }, java.util.Arrays.asList(1, 3, 4));
        total++;
        if (pass4)
            passed++;

        boolean pass5 = runCase(5, solution, new int[] { 1 }, java.util.Collections.emptyList());
        total++;
        if (pass5)
            passed++;

        boolean pass6 = runCase(6, solution, new int[] { 2, 3, 4, 5, 6, 6 }, java.util.Arrays.asList(1));
        total++;
        if (pass6)
            passed++;

        System.out.println("SUMMARY -> passed: " + passed + "/" + total + ", failed: " + (total - passed));
    }

    private static boolean runCase(int caseNumber, Solution solution, int[] nums, List<Integer> expected) {
        String originalNums = java.util.Arrays.toString(nums);
        List<Integer> actual = null;
        RuntimeException error = null;
        try {
            actual = solution.findDisappearedNumbers(nums);
        } catch (RuntimeException e) {
            error = e;
        }

        boolean pass = error == null && java.util.Objects.equals(actual, expected);
        System.out.println("=== CASE " + caseNumber + " ===");
        System.out.println("Input:");
        System.out.println("  nums=" + originalNums);
        System.out.println("Actual:");
        if (error == null) {
            System.out.println("  " + actual);
        } else {
            System.out.println("  Exception: " + error);
        }
        System.out.println("Expected:");
        System.out.println("  " + expected);
        System.out.println("Pass:");
        System.out.println("  " + pass);
        return pass;
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        public List<Integer> findDisappearedNumbers(int[] nums) {
            int n = nums.length;
            int i = 0;
            List<Integer> result = new java.util.ArrayList<>();
            while (i < nums.length) {
                int correctIndex = nums[i] - 1;
                if (nums[i] != nums[correctIndex]) {
                    swap(nums, i, correctIndex);
                } else {
                    i++;
                }
            }
            System.out.println("Sorted nums: " + java.util.Arrays.toString(nums));
            for (int j = 0; j < n; j++) {
                if (nums[j] != j + 1) {
                    result.add(j + 1);
                }
            }
            return result;

        }

        private void swap(int[] nums, int a, int b) {
            int temp = nums[a];
            nums[a] = nums[b];
            nums[b] = temp;
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
