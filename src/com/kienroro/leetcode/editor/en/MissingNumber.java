// Given an array nums containing n distinct numbers in the range [0, n], return the only number in the range that is missing from the array.
//
// Example 1:
//
// Input: nums = [3,0,1]
//
// Output: 2
//
// Explanation:
//
// n = 3 since there are 3 numbers, so all numbers are in the range [0,3]. 2 is the missing number in the range since it does not appear in nums.
//
// Example 2:
//
// Input: nums = [0,1]
//
// Output: 2
//
// Explanation:
//
// n = 2 since there are 2 numbers, so all numbers are in the range [0,2]. 2 is the missing number in the range since it does not appear in nums.
//
// Example 3:
//
// Input: nums = [9,6,4,2,3,5,7,0,1]
//
// Output: 8
//
// Explanation:
//
// n = 9 since there are 9 numbers, so all numbers are in the range [0,9]. 8 is the missing number in the range since it does not appear in nums.
//
// Constraints:
//
// - n == nums.length
// - 1 <= n <= 104
// - 0 <= nums[i] <= n
// - All the numbers of nums are unique.
//
// Follow up: Could you implement a solution using only O(1) extra space complexity and O(n) runtime complexity?

package com.kienroro.leetcode.editor.en;

public class MissingNumber {
    public static void main(String[] args) {
        MissingNumber outer = new MissingNumber();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        boolean pass1 = runCase(1, solution, new int[] { 3, 0, 1 }, 2);
        total++;
        if (pass1)
            passed++;

        boolean pass2 = runCase(2, solution, new int[] { 0, 1 }, 2);
        total++;
        if (pass2)
            passed++;

        boolean pass3 = runCase(3, solution, new int[] { 9, 6, 4, 2, 3, 5, 7, 0, 1 }, 8);
        total++;
        if (pass3)
            passed++;

        boolean pass4 = runCase(4, solution, new int[] { 1, 2, 3 }, 0);
        total++;
        if (pass4)
            passed++;

        boolean pass5 = runCase(5, solution, new int[] { 0, 1, 2, 3 }, 4);
        total++;
        if (pass5)
            passed++;

        boolean pass6 = runCase(6, solution, new int[] { 1 }, 0);
        total++;
        if (pass6)
            passed++;

        boolean pass7 = runCase(7, solution, new int[] { 4, 2, 1, 0 }, 3);
        total++;
        if (pass7)
            passed++;

        System.out.println("SUMMARY -> passed: " + passed + "/" + total + ", failed: " + (total - passed));
    }

    private static boolean runCase(int caseNumber, Solution solution, int[] nums, int expected) {
        String originalNums = java.util.Arrays.toString(nums);
        Integer actual = null;
        RuntimeException error = null;
        try {
            actual = solution.missingNumber(nums);
        } catch (RuntimeException e) {
            error = e;
        }

        boolean pass = error == null && actual == expected;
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
        public int missingNumber(int[] nums) {
            int n = nums.length;
            int i = 0;
            while (i < n) {
                if (nums[i] < n && nums[i] != i) {
                    int temp = nums[i];
                    nums[i] = nums[temp];
                    nums[temp] = temp;
                } else {
                    i++;
                }
            }
            for (i = 0; i < n; i++) {
                if (nums[i] != i) {
                    return i;
                }
            }
            return n;
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
