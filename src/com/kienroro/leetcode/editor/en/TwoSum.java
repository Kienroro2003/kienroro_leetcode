//Given an array of integers nums and an integer target, return indices of the
//two numbers such that they add up to target. 
//
// You may assume that each input would have exactly one solution, and you may 
//not use the same element twice. 
//
// You can return the answer in any order. 
//
// 
// Example 1: 
//
// 
//Input: nums = [2,7,11,15], target = 9
//Output: [0,1]
//Explanation: Because nums[0] + nums[1] == 9, we return [0, 1].
// 
//
// Example 2: 
//
// 
//Input: nums = [3,2,4], target = 6
//Output: [1,2]
// 
//
// Example 3: 
//
// 
//Input: nums = [3,3], target = 6
//Output: [0,1]
// 
//
// 
// Constraints: 
//
// 
// 2 <= nums.length <= 10⁴ 
// -10⁹ <= nums[i] <= 10⁹ 
// -10⁹ <= target <= 10⁹ 
// Only one valid answer exists. 
// 
//
// 
//Follow-up: Can you come up with an algorithm that is less than 
//O(n²)
// time complexity?
//
// Related Topics Array Hash Table 👍 68664 👎 2569

package com.kienroro.leetcode.editor.en;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public static void main(String[] args) {
        TwoSum outer = new TwoSum();
        Solution solution = outer.new Solution();

        int[] nums = { 2, 7, 11, 15 };
        int target = 9;
        int[] result = solution.twoSum(nums, target);

        System.out.println(Arrays.toString(result));

        int passed = 0;
        int total = 0;

        int[] nums1 = { 2, 7, 11, 15 };
        int target1 = 9;
        int[] actual1 = solution.twoSum(nums1, target1);
        int[] expected1 = { 0, 1 };
        boolean pass1 = actual1.length == 2
                && ((actual1[0] == expected1[0] && actual1[1] == expected1[1])
                        || (actual1[0] == expected1[1] && actual1[1] == expected1[0]))
                && nums1[actual1[0]] + nums1[actual1[1]] == target1
                && actual1[0] != actual1[1];
        total++;
        if (pass1)
            passed++;
        System.out.println("=== CASE 1 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + Arrays.toString(nums1));
        System.out.println("  target=" + target1);
        System.out.println("Actual:");
        System.out.println("  " + Arrays.toString(actual1));
        System.out.println("Expected:");
        System.out.println("  indices " + Arrays.toString(expected1) + " in any order");
        System.out.println("Pass:");
        System.out.println("  " + pass1);

        int[] nums2 = { 3, 2, 4 };
        int target2 = 6;
        int[] actual2 = solution.twoSum(nums2, target2);
        int[] expected2 = { 1, 2 };
        boolean pass2 = actual2.length == 2
                && ((actual2[0] == expected2[0] && actual2[1] == expected2[1])
                        || (actual2[0] == expected2[1] && actual2[1] == expected2[0]))
                && nums2[actual2[0]] + nums2[actual2[1]] == target2
                && actual2[0] != actual2[1];
        total++;
        if (pass2)
            passed++;
        System.out.println("=== CASE 2 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + Arrays.toString(nums2));
        System.out.println("  target=" + target2);
        System.out.println("Actual:");
        System.out.println("  " + Arrays.toString(actual2));
        System.out.println("Expected:");
        System.out.println("  indices " + Arrays.toString(expected2) + " in any order");
        System.out.println("Pass:");
        System.out.println("  " + pass2);

        int[] nums3 = { 3, 3 };
        int target3 = 6;
        int[] actual3 = solution.twoSum(nums3, target3);
        int[] expected3 = { 0, 1 };
        boolean pass3 = actual3.length == 2
                && ((actual3[0] == expected3[0] && actual3[1] == expected3[1])
                        || (actual3[0] == expected3[1] && actual3[1] == expected3[0]))
                && nums3[actual3[0]] + nums3[actual3[1]] == target3
                && actual3[0] != actual3[1];
        total++;
        if (pass3)
            passed++;
        System.out.println("=== CASE 3 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + Arrays.toString(nums3));
        System.out.println("  target=" + target3);
        System.out.println("Actual:");
        System.out.println("  " + Arrays.toString(actual3));
        System.out.println("Expected:");
        System.out.println("  indices " + Arrays.toString(expected3) + " in any order");
        System.out.println("Pass:");
        System.out.println("  " + pass3);

        int[] nums4 = { -3, 4, 3, 90 };
        int target4 = 0;
        int[] actual4 = solution.twoSum(nums4, target4);
        int[] expected4 = { 0, 2 };
        boolean pass4 = actual4.length == 2
                && ((actual4[0] == expected4[0] && actual4[1] == expected4[1])
                        || (actual4[0] == expected4[1] && actual4[1] == expected4[0]))
                && nums4[actual4[0]] + nums4[actual4[1]] == target4
                && actual4[0] != actual4[1];
        total++;
        if (pass4)
            passed++;
        System.out.println("=== CASE 4 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + Arrays.toString(nums4));
        System.out.println("  target=" + target4);
        System.out.println("Actual:");
        System.out.println("  " + Arrays.toString(actual4));
        System.out.println("Expected:");
        System.out.println("  indices " + Arrays.toString(expected4) + " in any order");
        System.out.println("Pass:");
        System.out.println("  " + pass4);

        int[] nums5 = { 0, 4, 3, 0 };
        int target5 = 0;
        int[] actual5 = solution.twoSum(nums5, target5);
        int[] expected5 = { 0, 3 };
        boolean pass5 = actual5.length == 2
                && ((actual5[0] == expected5[0] && actual5[1] == expected5[1])
                        || (actual5[0] == expected5[1] && actual5[1] == expected5[0]))
                && nums5[actual5[0]] + nums5[actual5[1]] == target5
                && actual5[0] != actual5[1];
        total++;
        if (pass5)
            passed++;
        System.out.println("=== CASE 5 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + Arrays.toString(nums5));
        System.out.println("  target=" + target5);
        System.out.println("Actual:");
        System.out.println("  " + Arrays.toString(actual5));
        System.out.println("Expected:");
        System.out.println("  indices " + Arrays.toString(expected5) + " in any order");
        System.out.println("Pass:");
        System.out.println("  " + pass5);

        int[] nums6 = { 1, 5, 1, 5 };
        int target6 = 10;
        int[] actual6 = solution.twoSum(nums6, target6);
        int[] expected6 = { 1, 3 };
        boolean pass6 = actual6.length == 2
                && ((actual6[0] == expected6[0] && actual6[1] == expected6[1])
                        || (actual6[0] == expected6[1] && actual6[1] == expected6[0]))
                && nums6[actual6[0]] + nums6[actual6[1]] == target6
                && actual6[0] != actual6[1];
        total++;
        if (pass6)
            passed++;
        System.out.println("=== CASE 6 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + Arrays.toString(nums6));
        System.out.println("  target=" + target6);
        System.out.println("Actual:");
        System.out.println("  " + Arrays.toString(actual6));
        System.out.println("Expected:");
        System.out.println("  indices " + Arrays.toString(expected6) + " in any order");
        System.out.println("Pass:");
        System.out.println("  " + pass6);

        int[] nums7 = { -1, -2, -3, -4, -5 };
        int target7 = -8;
        int[] actual7 = solution.twoSum(nums7, target7);
        int[] expected7 = { 2, 4 };
        boolean pass7 = actual7.length == 2
                && ((actual7[0] == expected7[0] && actual7[1] == expected7[1])
                        || (actual7[0] == expected7[1] && actual7[1] == expected7[0]))
                && nums7[actual7[0]] + nums7[actual7[1]] == target7
                && actual7[0] != actual7[1];
        total++;
        if (pass7)
            passed++;
        System.out.println("=== CASE 7 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + Arrays.toString(nums7));
        System.out.println("  target=" + target7);
        System.out.println("Actual:");
        System.out.println("  " + Arrays.toString(actual7));
        System.out.println("Expected:");
        System.out.println("  indices " + Arrays.toString(expected7) + " in any order");
        System.out.println("Pass:");
        System.out.println("  " + pass7);

        int[] nums8 = { 1000000000, -1000000000, 7 };
        int target8 = 0;
        int[] actual8 = solution.twoSum(nums8, target8);
        int[] expected8 = { 0, 1 };
        boolean pass8 = actual8.length == 2
                && ((actual8[0] == expected8[0] && actual8[1] == expected8[1])
                        || (actual8[0] == expected8[1] && actual8[1] == expected8[0]))
                && nums8[actual8[0]] + nums8[actual8[1]] == target8
                && actual8[0] != actual8[1];
        total++;
        if (pass8)
            passed++;
        System.out.println("=== CASE 8 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + Arrays.toString(nums8));
        System.out.println("  target=" + target8);
        System.out.println("Actual:");
        System.out.println("  " + Arrays.toString(actual8));
        System.out.println("Expected:");
        System.out.println("  indices " + Arrays.toString(expected8) + " in any order");
        System.out.println("Pass:");
        System.out.println("  " + pass8);

        System.out.println("SUMMARY -> passed: " + passed + "/" + total + ", failed: " + (total - passed));
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        public int[] twoSum(int[] nums, int target) {
            Map<Integer, Integer> map = new HashMap<>();
            for (int i = 0; i < nums.length; i++) {
                int num = nums[i];
                if (map.containsKey(target - num)) {
                    return new int[] { map.get(target - num), i };
                } else {
                    map.put(num, i);
                }
            }
            return new int[0];
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)

}
