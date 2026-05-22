// Given two 0-indexed integer arrays nums1 and nums2, return a list answer of size 2 where:
//
// - answer[0] is a list of all distinct integers in nums1 which are not present in nums2.
// - answer[1] is a list of all distinct integers in nums2 which are not present in nums1.
//
// Note that the integers in the lists may be returned in any order.
//
// Example 1:
//
// Input: nums1 = [1,2,3], nums2 = [2,4,6]
// Output: [[1,3],[4,6]]
// Explanation:For nums1, nums1[1] = 2 is present at index 0 of nums2, whereas nums1[0] = 1 and nums1[2] = 3 are not present in nums2. Therefore, answer[0] = [1,3].
// For nums2, nums2[0] = 2 is present at index 1 of nums1, whereas nums2[1] = 4 and nums2[2] = 6 are not present in nums1. Therefore, answer[1] = [4,6].
//
// Example 2:
//
// Input: nums1 = [1,2,3,3], nums2 = [1,1,2,2]
// Output: [[3],[]]
// Explanation:For nums1, nums1[2] and nums1[3] are not present in nums2. Since nums1[2] == nums1[3], their value is only included once and answer[0] = [3].
// Every integer in nums2 is present in nums1. Therefore, answer[1] = [].
//
// Constraints:
//
// - 1 <= nums1.length, nums2.length <= 1000
// - -1000 <= nums1[i], nums2[i] <= 1000

package com.kienroro.leetcode.editor.en;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class FindTheDifferenceOfTwoArrays {
    public static void main(String[] args) {
        FindTheDifferenceOfTwoArrays outer = new FindTheDifferenceOfTwoArrays();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        java.util.function.BiPredicate<java.util.List<java.util.List<Integer>>, java.util.List<java.util.List<Integer>>> sameDifference = (
                actual, expected) -> {
            if (actual == null || actual.size() != 2) {
                return false;
            }
            for (int i = 0; i < 2; i++) {
                if (actual.get(i) == null) {
                    return false;
                }
                java.util.Set<Integer> actualSet = new java.util.HashSet<>(actual.get(i));
                java.util.Set<Integer> expectedSet = new java.util.HashSet<>(expected.get(i));
                if (actualSet.size() != actual.get(i).size() || !actualSet.equals(expectedSet)) {
                    return false;
                }
            }
            return true;
        };

        int[] nums1Case1 = { 1, 2, 3 };
        int[] nums2Case1 = { 2, 4, 6 };
        java.util.List<java.util.List<Integer>> actual1 = solution.findDifference(nums1Case1, nums2Case1);
        java.util.List<java.util.List<Integer>> expected1 = java.util.Arrays.<java.util.List<Integer>>asList(
                java.util.Arrays.asList(1, 3),
                java.util.Arrays.asList(4, 6));
        boolean pass1 = sameDifference.test(actual1, expected1);
        total++;
        if (pass1)
            passed++;
        System.out.println("=== CASE 1 ===");
        System.out.println("Input:");
        System.out.println("  nums1=" + java.util.Arrays.toString(nums1Case1));
        System.out.println("  nums2=" + java.util.Arrays.toString(nums2Case1));
        System.out.println("Actual:");
        System.out.println("  " + actual1);
        System.out.println("Expected:");
        System.out.println("  " + expected1 + " (inner order ignored, distinct values required)");
        System.out.println("Pass:");
        System.out.println("  sameDifference=" + pass1);

        int[] nums1Case2 = { 1, 2, 3, 3 };
        int[] nums2Case2 = { 1, 1, 2, 2 };
        java.util.List<java.util.List<Integer>> actual2 = solution.findDifference(nums1Case2, nums2Case2);
        java.util.List<java.util.List<Integer>> expected2 = java.util.Arrays.<java.util.List<Integer>>asList(
                java.util.Arrays.asList(3),
                java.util.Collections.<Integer>emptyList());
        boolean pass2 = sameDifference.test(actual2, expected2);
        total++;
        if (pass2)
            passed++;
        System.out.println("=== CASE 2 ===");
        System.out.println("Input:");
        System.out.println("  nums1=" + java.util.Arrays.toString(nums1Case2));
        System.out.println("  nums2=" + java.util.Arrays.toString(nums2Case2));
        System.out.println("Actual:");
        System.out.println("  " + actual2);
        System.out.println("Expected:");
        System.out.println("  " + expected2 + " (inner order ignored, distinct values required)");
        System.out.println("Pass:");
        System.out.println("  sameDifference=" + pass2);

        int[] nums1Case3 = { 5, 5, -2, 0 };
        int[] nums2Case3 = { 0, -2, 5 };
        java.util.List<java.util.List<Integer>> actual3 = solution.findDifference(nums1Case3, nums2Case3);
        java.util.List<java.util.List<Integer>> expected3 = java.util.Arrays.<java.util.List<Integer>>asList(
                java.util.Collections.<Integer>emptyList(),
                java.util.Collections.<Integer>emptyList());
        boolean pass3 = sameDifference.test(actual3, expected3);
        total++;
        if (pass3)
            passed++;
        System.out.println("=== CASE 3 ===");
        System.out.println("Input:");
        System.out.println("  nums1=" + java.util.Arrays.toString(nums1Case3));
        System.out.println("  nums2=" + java.util.Arrays.toString(nums2Case3));
        System.out.println("Actual:");
        System.out.println("  " + actual3);
        System.out.println("Expected:");
        System.out.println("  " + expected3 + " (inner order ignored, distinct values required)");
        System.out.println("Pass:");
        System.out.println("  sameDifference=" + pass3);

        int[] nums1Case4 = { -1000, -1, 0, 0, 2, 1000 };
        int[] nums2Case4 = { -1000, -1, 3, 3, 1000 };
        java.util.List<java.util.List<Integer>> actual4 = solution.findDifference(nums1Case4, nums2Case4);
        java.util.List<java.util.List<Integer>> expected4 = java.util.Arrays.<java.util.List<Integer>>asList(
                java.util.Arrays.asList(0, 2),
                java.util.Arrays.asList(3));
        boolean pass4 = sameDifference.test(actual4, expected4);
        total++;
        if (pass4)
            passed++;
        System.out.println("=== CASE 4 ===");
        System.out.println("Input:");
        System.out.println("  nums1=" + java.util.Arrays.toString(nums1Case4));
        System.out.println("  nums2=" + java.util.Arrays.toString(nums2Case4));
        System.out.println("Actual:");
        System.out.println("  " + actual4);
        System.out.println("Expected:");
        System.out.println("  " + expected4 + " (inner order ignored, distinct values required)");
        System.out.println("Pass:");
        System.out.println("  sameDifference=" + pass4);

        int[] nums1Case5 = { 7, 7, 8 };
        int[] nums2Case5 = { 9, 10, 10 };
        java.util.List<java.util.List<Integer>> actual5 = solution.findDifference(nums1Case5, nums2Case5);
        java.util.List<java.util.List<Integer>> expected5 = java.util.Arrays.<java.util.List<Integer>>asList(
                java.util.Arrays.asList(7, 8),
                java.util.Arrays.asList(9, 10));
        boolean pass5 = sameDifference.test(actual5, expected5);
        total++;
        if (pass5)
            passed++;
        System.out.println("=== CASE 5 ===");
        System.out.println("Input:");
        System.out.println("  nums1=" + java.util.Arrays.toString(nums1Case5));
        System.out.println("  nums2=" + java.util.Arrays.toString(nums2Case5));
        System.out.println("Actual:");
        System.out.println("  " + actual5);
        System.out.println("Expected:");
        System.out.println("  " + expected5 + " (inner order ignored, distinct values required)");
        System.out.println("Pass:");
        System.out.println("  sameDifference=" + pass5);

        System.out.println("SUMMARY -> passed: " + passed + "/" + total + ", failed: " + (total - passed));
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
            Set<Integer> set1 = java.util.Arrays.stream(nums1).boxed().collect(Collectors.toSet());
            Set<Integer> set2 = java.util.Arrays.stream(nums2).boxed().collect(Collectors.toSet());
            List<Integer> onlyInNums1 = set1.stream().filter(x -> !set2.contains(x)).collect(Collectors.toList());
            List<Integer> onlyInNums2 = set2.stream().filter(x -> !set1.contains(x)).collect(Collectors.toList());
            return List.of(onlyInNums1, onlyInNums2);
        }

    }
    // leetcode submit region end(Prohibit modification and deletion)
}
