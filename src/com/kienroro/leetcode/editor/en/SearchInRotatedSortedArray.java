// There is an integer array nums sorted in ascending order (with distinct values).
//
// Prior to being passed to your function, nums is possibly left rotated at an unknown index k (1 <= k < nums.length) such that the resulting array is [nums[k], nums[k+1], ..., nums[n-1], nums[0], nums[1], ..., nums[k-1]] (0-indexed). For example, [0,1,2,4,5,6,7] might be left rotated by 3 indices and become [4,5,6,7,0,1,2].
//
// Given the array nums after the possible rotation and an integer target, return the index oftargetif it is innums, or-1if it is not innums.
//
// You must write an algorithm with O(log n) runtime complexity.
//
// Example 1:
//
// Input: nums = [4,5,6,7,0,1,2], target = 0
// Output: 4
//
// Example 2:
//
// Input: nums = [4,5,6,7,0,1,2], target = 3
// Output: -1
//
// Example 3:
//
// Input: nums = [1], target = 0
// Output: -1
//
// Constraints:
//
// - 1 <= nums.length <= 5000
// - -104 <= nums[i] <= 104
// - All values of nums are unique.
// - nums is an ascending array that is possibly rotated.
// - -104 <= target <= 104

package com.kienroro.leetcode.editor.en;

public class SearchInRotatedSortedArray {
    public static void main(String[] args) {
        SearchInRotatedSortedArray outer = new SearchInRotatedSortedArray();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        int[] nums1 = { 4, 5, 6, 7, 0, 1, 2 };
        int target1 = 0;
        int actual1 = solution.search(nums1, target1);
        int expected1 = 4;
        boolean pass1 = actual1 == expected1;
        total++;
        if (pass1)
            passed++;
        System.out.println("=== CASE 1 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + java.util.Arrays.toString(nums1));
        System.out.println("  target=" + target1);
        System.out.println("Actual:");
        System.out.println("  " + actual1);
        System.out.println("Expected:");
        System.out.println("  " + expected1);
        System.out.println("Pass:");
        System.out.println("  " + pass1);

        int[] nums2 = { 4, 5, 6, 7, 0, 1, 2 };
        int target2 = 3;
        int actual2 = solution.search(nums2, target2);
        int expected2 = -1;
        boolean pass2 = actual2 == expected2;
        total++;
        if (pass2)
            passed++;
        System.out.println("=== CASE 2 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + java.util.Arrays.toString(nums2));
        System.out.println("  target=" + target2);
        System.out.println("Actual:");
        System.out.println("  " + actual2);
        System.out.println("Expected:");
        System.out.println("  " + expected2);
        System.out.println("Pass:");
        System.out.println("  " + pass2);

        int[] nums3 = { 1 };
        int target3 = 0;
        int actual3 = solution.search(nums3, target3);
        int expected3 = -1;
        boolean pass3 = actual3 == expected3;
        total++;
        if (pass3)
            passed++;
        System.out.println("=== CASE 3 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + java.util.Arrays.toString(nums3));
        System.out.println("  target=" + target3);
        System.out.println("Actual:");
        System.out.println("  " + actual3);
        System.out.println("Expected:");
        System.out.println("  " + expected3);
        System.out.println("Pass:");
        System.out.println("  " + pass3);

        int[] nums4 = { 1 };
        int target4 = 1;
        int actual4 = solution.search(nums4, target4);
        int expected4 = 0;
        boolean pass4 = actual4 == expected4;
        total++;
        if (pass4)
            passed++;
        System.out.println("=== CASE 4 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + java.util.Arrays.toString(nums4));
        System.out.println("  target=" + target4);
        System.out.println("Actual:");
        System.out.println("  " + actual4);
        System.out.println("Expected:");
        System.out.println("  " + expected4);
        System.out.println("Pass:");
        System.out.println("  " + pass4);

        int[] nums5 = { 1, 3 };
        int target5 = 3;
        int actual5 = solution.search(nums5, target5);
        int expected5 = 1;
        boolean pass5 = actual5 == expected5;
        total++;
        if (pass5)
            passed++;
        System.out.println("=== CASE 5 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + java.util.Arrays.toString(nums5));
        System.out.println("  target=" + target5);
        System.out.println("Actual:");
        System.out.println("  " + actual5);
        System.out.println("Expected:");
        System.out.println("  " + expected5);
        System.out.println("Pass:");
        System.out.println("  " + pass5);

        int[] nums6 = { 3, 1 };
        int target6 = 1;
        int actual6 = solution.search(nums6, target6);
        int expected6 = 1;
        boolean pass6 = actual6 == expected6;
        total++;
        if (pass6)
            passed++;
        System.out.println("=== CASE 6 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + java.util.Arrays.toString(nums6));
        System.out.println("  target=" + target6);
        System.out.println("Actual:");
        System.out.println("  " + actual6);
        System.out.println("Expected:");
        System.out.println("  " + expected6);
        System.out.println("Pass:");
        System.out.println("  " + pass6);

        int[] nums7 = { 5, 1, 2, 3, 4 };
        int target7 = 5;
        int actual7 = solution.search(nums7, target7);
        int expected7 = 0;
        boolean pass7 = actual7 == expected7;
        total++;
        if (pass7)
            passed++;
        System.out.println("=== CASE 7 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + java.util.Arrays.toString(nums7));
        System.out.println("  target=" + target7);
        System.out.println("Actual:");
        System.out.println("  " + actual7);
        System.out.println("Expected:");
        System.out.println("  " + expected7);
        System.out.println("Pass:");
        System.out.println("  " + pass7);

        int[] nums8 = { 6, 7, 8, 1, 2, 3, 4, 5 };
        int target8 = 4;
        int actual8 = solution.search(nums8, target8);
        int expected8 = 6;
        boolean pass8 = actual8 == expected8;
        total++;
        if (pass8)
            passed++;
        System.out.println("=== CASE 8 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + java.util.Arrays.toString(nums8));
        System.out.println("  target=" + target8);
        System.out.println("Actual:");
        System.out.println("  " + actual8);
        System.out.println("Expected:");
        System.out.println("  " + expected8);
        System.out.println("Pass:");
        System.out.println("  " + pass8);

        int[] nums9 = { 1, 2, 3, 4, 5, 6 };
        int target9 = 6;
        int actual9 = solution.search(nums9, target9);
        int expected9 = 5;
        boolean pass9 = actual9 == expected9;
        total++;
        if (pass9)
            passed++;
        System.out.println("=== CASE 9 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + java.util.Arrays.toString(nums9));
        System.out.println("  target=" + target9);
        System.out.println("Actual:");
        System.out.println("  " + actual9);
        System.out.println("Expected:");
        System.out.println("  " + expected9);
        System.out.println("Pass:");
        System.out.println("  " + pass9);

        int[] nums10 = { -9, -5, -2, 0, 3, 7 };
        int target10 = -9;
        int actual10 = solution.search(nums10, target10);
        int expected10 = 0;
        boolean pass10 = actual10 == expected10;
        total++;
        if (pass10)
            passed++;
        System.out.println("=== CASE 10 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + java.util.Arrays.toString(nums10));
        System.out.println("  target=" + target10);
        System.out.println("Actual:");
        System.out.println("  " + actual10);
        System.out.println("Expected:");
        System.out.println("  " + expected10);
        System.out.println("Pass:");
        System.out.println("  " + pass10);

        System.out.println("SUMMARY -> passed: " + passed + "/" + total + ", failed: " + (total - passed));
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        public int search(int[] nums, int target) {
            int left = 0;
            int right = nums.length - 1;

            while (left <= right) {
                int mid = left + (right - left) / 2;

                if (nums[mid] == target) {
                    return mid;
                }

                // Left half is sorted
                if (nums[left] <= nums[mid]) {

                    // Target is inside left half
                    if (nums[left] <= target && target < nums[mid]) {
                        right = mid - 1;
                    } else {
                        left = mid + 1;
                    }

                }
                // Right half is sorted
                else {

                    // Target is inside right half
                    if (nums[mid] < target && target <= nums[right]) {
                        left = mid + 1;
                    } else {
                        right = mid - 1;
                    }
                }
            }

            return -1;
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
