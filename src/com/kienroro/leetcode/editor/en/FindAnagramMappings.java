// You are given two integer arrays nums1 and nums2 where nums2 is an anagram of nums1.
// Both arrays may contain duplicates.
//
// Return an index mapping array mapping from nums1 to nums2 where mapping[i] = j means
// nums1[i] appears in nums2 at index j. If there are multiple valid answers, return any of them.
//
// Example 1:
//
// Input: nums1 = [12,28,46,32,50], nums2 = [50,12,32,46,28]
// Output: [1,4,3,2,0]
//
// Example 2:
//
// Input: nums1 = [84,46], nums2 = [84,46]
// Output: [0,1]
//
// Constraints:
//
// - 1 <= nums1.length <= 100
// - nums2.length == nums1.length
// - 0 <= nums1[i], nums2[i] <= 100000
// - nums2 is an anagram of nums1.

package com.kienroro.leetcode.editor.en;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

public class FindAnagramMappings {
    public static void main(String[] args) {
        FindAnagramMappings outer = new FindAnagramMappings();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        boolean pass1 = runCase(1, solution, new int[] { 12, 28, 46, 32, 50 },
                new int[] { 50, 12, 32, 46, 28 });
        total++;
        if (pass1)
            passed++;

        boolean pass2 = runCase(2, solution, new int[] { 84, 46 }, new int[] { 84, 46 });
        total++;
        if (pass2)
            passed++;

        boolean pass3 = runCase(3, solution, new int[] { 1, 2, 1, 3 }, new int[] { 1, 1, 3, 2 });
        total++;
        if (pass3)
            passed++;

        boolean pass4 = runCase(4, solution, new int[] { 7, 7, 7 }, new int[] { 7, 7, 7 });
        total++;
        if (pass4)
            passed++;

        boolean pass5 = runCase(5, solution, new int[] { 0, 100000, 0 }, new int[] { 100000, 0, 0 });
        total++;
        if (pass5)
            passed++;

        System.out.println("SUMMARY -> passed: " + passed + "/" + total + ", failed: " + (total - passed));
    }

    private static boolean runCase(int caseNumber, Solution solution, int[] nums1, int[] nums2) {
        String nums1Text = java.util.Arrays.toString(nums1);
        String nums2Text = java.util.Arrays.toString(nums2);
        int[] actual = null;
        RuntimeException error = null;
        try {
            actual = solution.anagramMappings(nums1, nums2);
        } catch (RuntimeException e) {
            error = e;
        }

        boolean pass = error == null && isValidMapping(nums1, nums2, actual);
        System.out.println("=== CASE " + caseNumber + " ===");
        System.out.println("Input:");
        System.out.println("  nums1=" + nums1Text);
        System.out.println("  nums2=" + nums2Text);
        System.out.println("Actual:");
        if (error == null) {
            System.out.println("  " + java.util.Arrays.toString(actual));
        } else {
            System.out.println("  Exception: " + error);
        }
        System.out.println("Expected:");
        System.out.println("  valid mapping: mapping[i] is an unused index j where nums1[i] == nums2[j]");
        System.out.println("Pass:");
        System.out.println("  " + pass);
        return pass;
    }

    private static boolean isValidMapping(int[] nums1, int[] nums2, int[] mapping) {
        if (mapping == null || mapping.length != nums1.length) {
            return false;
        }

        boolean[] used = new boolean[nums2.length];
        for (int i = 0; i < mapping.length; i++) {
            int j = mapping[i];
            if (j < 0 || j >= nums2.length || used[j] || nums1[i] != nums2[j]) {
                return false;
            }
            used[j] = true;
        }
        return true;
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        public int[] anagramMappings(int[] nums1, int[] nums2) {
            Map<Integer, Deque<Integer>> indicesByValue = new HashMap<>();
            for (int i = 0; i < nums2.length; i++) {
                indicesByValue.computeIfAbsent(nums2[i], key -> new ArrayDeque<>()).addLast(i);
            }

            int[] mapping = new int[nums1.length];
            for (int i = 0; i < nums1.length; i++) {
                mapping[i] = indicesByValue.get(nums1[i]).removeFirst();
            }
            return mapping;
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
