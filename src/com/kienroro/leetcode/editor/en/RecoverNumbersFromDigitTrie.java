// You are given an integer array nums. Build a digit trie from every number in nums,
// then convert the trie back into the numbers that were inserted.
//
// Return an array containing the same multiset of numbers as nums.
//
// The output order does not matter.
//
// Example 1:
//
// Input: nums = [12,3,45]
// Output: [3,12,45]
// Explanation: Insert "12", "3", and "45" into the trie. A DFS over terminal nodes can recover all inserted numbers.
//
// Example 2:
//
// Input: nums = [7,7,70,700]
// Output: [7,7,70,700]
// Explanation: Duplicate numbers must be preserved.
//
// Constraints:
//
// - 1 <= nums.length <= 10^4
// - 0 <= nums[i] <= 10^6

package com.kienroro.leetcode.editor.en;

import java.util.ArrayList;
import java.util.List;

public class RecoverNumbersFromDigitTrie {
    public static void main(String[] args) {
        RecoverNumbersFromDigitTrie outer = new RecoverNumbersFromDigitTrie();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        int[] nums1 = { 12, 3, 45 };
        int[] actual1 = solution.recoverNumbers(nums1);
        int[] expected1 = { 12, 3, 45 };
        boolean pass1 = sameMultiset(actual1, expected1);
        total++;
        if (pass1)
            passed++;
        printCase(1, nums1, actual1, expected1, pass1);

        int[] nums2 = { 0 };
        int[] actual2 = solution.recoverNumbers(nums2);
        int[] expected2 = { 0 };
        boolean pass2 = sameMultiset(actual2, expected2);
        total++;
        if (pass2)
            passed++;
        printCase(2, nums2, actual2, expected2, pass2);

        int[] nums3 = { 10, 1, 100, 1000 };
        int[] actual3 = solution.recoverNumbers(nums3);
        int[] expected3 = { 10, 1, 100, 1000 };
        boolean pass3 = sameMultiset(actual3, expected3);
        total++;
        if (pass3)
            passed++;
        printCase(3, nums3, actual3, expected3, pass3);

        int[] nums4 = { 7, 7, 70, 700 };
        int[] actual4 = solution.recoverNumbers(nums4);
        int[] expected4 = { 7, 7, 70, 700 };
        boolean pass4 = sameMultiset(actual4, expected4);
        total++;
        if (pass4)
            passed++;
        printCase(4, nums4, actual4, expected4, pass4);

        int[] nums5 = { 321, 123, 12, 1, 0 };
        int[] actual5 = solution.recoverNumbers(nums5);
        int[] expected5 = { 321, 123, 12, 1, 0 };
        boolean pass5 = sameMultiset(actual5, expected5);
        total++;
        if (pass5)
            passed++;
        printCase(5, nums5, actual5, expected5, pass5);

        System.out.println("SUMMARY -> passed: " + passed + "/" + total + ", failed: " + (total - passed));
    }

    private static boolean sameMultiset(int[] actual, int[] expected) {
        if (actual == null || expected == null || actual.length != expected.length) {
            return false;
        }

        int[] sortedActual = actual.clone();
        int[] sortedExpected = expected.clone();
        java.util.Arrays.sort(sortedActual);
        java.util.Arrays.sort(sortedExpected);
        return java.util.Arrays.equals(sortedActual, sortedExpected);
    }

    private static void printCase(int caseNumber, int[] nums, int[] actual, int[] expected, boolean pass) {
        System.out.println("=== CASE " + caseNumber + " ===");
        System.out.println("Input:");
        System.out.println("  nums=" + java.util.Arrays.toString(nums));
        System.out.println("Actual:");
        System.out.println("  " + java.util.Arrays.toString(actual));
        System.out.println("Expected:");
        System.out.println("  same multiset as " + java.util.Arrays.toString(expected));
        System.out.println("Pass:");
        System.out.println("  " + pass);
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        class TrieNode {
            TrieNode[] children = new TrieNode[10];
            int count = 0; // number of times a number ends at this node
            boolean isEndOfNumber = false;
        }

        private static final int MAX_DIGITS = 7; // since nums[i] <= 10^6, max digits is 7 (including leading zeros)

        TrieNode root;

        public void insert(int num) {
            TrieNode curr = this.root;
            for (int i = MAX_DIGITS - 1; i >= 0; i--) {
                int digit = (num / (int) Math.pow(10, i)) % 10;
                if (curr.children[digit] == null) {
                    curr.children[digit] = new TrieNode();
                }
                curr = curr.children[digit];
                curr.count++; // increment count for each node in the path
            }
            curr.isEndOfNumber = true;
        }

        private void dfs(TrieNode curr, int num, List<Integer> result) {
            if (curr == null) {
                return;
            }
            if (curr.isEndOfNumber) {
                for (int i = 0; i < curr.count; i++) {
                    result.add(num);
                }
            }
            for (int digit = 0; digit < 10; digit++) {
                dfs(curr.children[digit], num * 10 + digit, result);
            }
        }

        public int[] recoverNumbers(int[] nums) {
            root = new TrieNode();
            List<Integer> result = new ArrayList<>();
            for (int num : nums) {
                insert(num);
            }
            dfs(root, 0, result);
            return result.stream().mapToInt(i -> i).toArray();
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
