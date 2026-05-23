// Given an array of integers arr, return true if the number of occurrences of each value in the array is unique orfalseotherwise.
//
// Example 1:
//
// Input: arr = [1,2,2,1,1,3]
// Output: true
// Explanation: The value 1 has 3 occurrences, 2 has 2 and 3 has 1. No two values have the same number of occurrences.
//
// Example 2:
//
// Input: arr = [1,2]
// Output: false
//
// Example 3:
//
// Input: arr = [-3,0,1,-3,1,1,1,-3,10,0]
// Output: true
//
// Constraints:
//
// - 1 <= arr.length <= 1000
// - -1000 <= arr[i] <= 1000

package com.kienroro.leetcode.editor.en;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class UniqueNumberOfOccurrences {
    public static void main(String[] args) {
        UniqueNumberOfOccurrences outer = new UniqueNumberOfOccurrences();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        int[] arr1 = { 1, 2, 2, 1, 1, 3 };
        boolean actual1 = solution.uniqueOccurrences(arr1);
        boolean expected1 = true;
        boolean pass1 = actual1 == expected1;
        total++;
        if (pass1)
            passed++;
        System.out.println("=== CASE 1 ===");
        System.out.println("Input:");
        System.out.println("  arr=" + java.util.Arrays.toString(arr1));
        System.out.println("Actual:");
        System.out.println("  " + actual1);
        System.out.println("Expected:");
        System.out.println("  " + expected1);
        System.out.println("Pass:");
        System.out.println("  " + pass1);

        int[] arr2 = { 1, 2 };
        boolean actual2 = solution.uniqueOccurrences(arr2);
        boolean expected2 = false;
        boolean pass2 = actual2 == expected2;
        total++;
        if (pass2)
            passed++;
        System.out.println("=== CASE 2 ===");
        System.out.println("Input:");
        System.out.println("  arr=" + java.util.Arrays.toString(arr2));
        System.out.println("Actual:");
        System.out.println("  " + actual2);
        System.out.println("Expected:");
        System.out.println("  " + expected2);
        System.out.println("Pass:");
        System.out.println("  " + pass2);

        int[] arr3 = { -3, 0, 1, -3, 1, 1, 1, -3, 10, 0 };
        boolean actual3 = solution.uniqueOccurrences(arr3);
        boolean expected3 = true;
        boolean pass3 = actual3 == expected3;
        total++;
        if (pass3)
            passed++;
        System.out.println("=== CASE 3 ===");
        System.out.println("Input:");
        System.out.println("  arr=" + java.util.Arrays.toString(arr3));
        System.out.println("Actual:");
        System.out.println("  " + actual3);
        System.out.println("Expected:");
        System.out.println("  " + expected3);
        System.out.println("Pass:");
        System.out.println("  " + pass3);

        int[] arr4 = { 7 };
        boolean actual4 = solution.uniqueOccurrences(arr4);
        boolean expected4 = true;
        boolean pass4 = actual4 == expected4;
        total++;
        if (pass4)
            passed++;
        System.out.println("=== CASE 4 ===");
        System.out.println("Input:");
        System.out.println("  arr=" + java.util.Arrays.toString(arr4));
        System.out.println("Actual:");
        System.out.println("  " + actual4);
        System.out.println("Expected:");
        System.out.println("  " + expected4);
        System.out.println("Pass:");
        System.out.println("  " + pass4);

        int[] arr5 = { 1, 1, 2, 2, 3, 3 };
        boolean actual5 = solution.uniqueOccurrences(arr5);
        boolean expected5 = false;
        boolean pass5 = actual5 == expected5;
        total++;
        if (pass5)
            passed++;
        System.out.println("=== CASE 5 ===");
        System.out.println("Input:");
        System.out.println("  arr=" + java.util.Arrays.toString(arr5));
        System.out.println("Actual:");
        System.out.println("  " + actual5);
        System.out.println("Expected:");
        System.out.println("  " + expected5);
        System.out.println("Pass:");
        System.out.println("  " + pass5);

        int[] arr6 = { -1, -1, -2, -2, -2, 0 };
        boolean actual6 = solution.uniqueOccurrences(arr6);
        boolean expected6 = true;
        boolean pass6 = actual6 == expected6;
        total++;
        if (pass6)
            passed++;
        System.out.println("=== CASE 6 ===");
        System.out.println("Input:");
        System.out.println("  arr=" + java.util.Arrays.toString(arr6));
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
        public boolean uniqueOccurrences(int[] arr) {
            Map<Integer, Integer> countMap = Arrays.stream(arr)
                    .boxed()
                    .collect(Collectors.toMap(
                            Function.identity(),
                            x -> 1,
                            Integer::sum));
            int distinctCount = (int) countMap.values().stream().distinct().count();
            return distinctCount == countMap.size();
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
