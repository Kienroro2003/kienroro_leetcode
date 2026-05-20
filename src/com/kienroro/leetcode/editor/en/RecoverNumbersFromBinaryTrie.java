// You are given an integer array nums. Build a binary trie from every number in nums,
// then convert the trie back into the numbers that were inserted.
//
// Return an array containing the same multiset of numbers as nums.
//
// The output order does not matter.
//
// A number should be inserted using its normal binary representation without leading zeros.
// For example, 5 is inserted as "101", and 0 is inserted as "0".
//
// Example 1:
//
// Input: nums = [5,2,7]
// Output: [2,5,7]
// Explanation: Insert "101", "10", and "111" into the trie. A DFS over terminal nodes can recover all inserted numbers.
//
// Example 2:
//
// Input: nums = [1,3,7,15]
// Output: [1,3,7,15]
// Explanation: Some binary strings are prefixes of others, so terminal nodes must store a count.
//
// Constraints:
//
// - 1 <= nums.length <= 10^4
// - 0 <= nums[i] <= 10^6

package com.kienroro.leetcode.editor.en;

import java.util.ArrayList;
import java.util.List;

public class RecoverNumbersFromBinaryTrie {
    public static void main(String[] args) {
        RecoverNumbersFromBinaryTrie outer = new RecoverNumbersFromBinaryTrie();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        int[] nums1 = { 5, 2, 7 };
        int[] actual1 = solution.recoverNumbers(nums1);
        int[] expected1 = { 5, 2, 7 };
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

        int[] nums3 = { 1, 3, 7, 15 };
        int[] actual3 = solution.recoverNumbers(nums3);
        int[] expected3 = { 1, 3, 7, 15 };
        boolean pass3 = sameMultiset(actual3, expected3);
        total++;
        if (pass3)
            passed++;
        printCase(3, nums3, actual3, expected3, pass3);

        int[] nums4 = { 4, 4, 5, 6 };
        int[] actual4 = solution.recoverNumbers(nums4);
        int[] expected4 = { 4, 4, 5, 6 };
        boolean pass4 = sameMultiset(actual4, expected4);
        total++;
        if (pass4)
            passed++;
        printCase(4, nums4, actual4, expected4, pass4);

        int[] nums5 = { 1024, 31, 0, 1 };
        int[] actual5 = solution.recoverNumbers(nums5);
        int[] expected5 = { 1024, 31, 0, 1 };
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
        System.out.println("  binary=" + java.util.Arrays.toString(toBinaryStrings(nums)));
        System.out.println("Actual:");
        System.out.println("  " + java.util.Arrays.toString(actual));
        System.out.println("Expected:");
        System.out.println("  same multiset as " + java.util.Arrays.toString(expected));
        System.out.println("Pass:");
        System.out.println("  " + pass);
    }

    private static String[] toBinaryStrings(int[] nums) {
        String[] binary = new String[nums.length];
        for (int i = 0; i < nums.length; i++) {
            binary[i] = Integer.toBinaryString(nums[i]);
        }
        return binary;
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        class TrieNode {
            TrieNode[] children = new TrieNode[2];
            int count;
        }

        TrieNode root;

        public int[] recoverNumbers(int[] nums) {
            List<Integer> result = new ArrayList<>();
            this.root = new TrieNode();
            for (int num : nums) {
                insert(this.root, num);
            }
            collect(this.root, 0, result);
            return result.stream().mapToInt(i -> i).toArray();
        }

        private void insert(TrieNode root, int num) {
            TrieNode curr = this.root;
            for (int bitIndex = 20; bitIndex >= 0; bitIndex--) {
                int bit = (num >> bitIndex) & 1;
                if (curr.children[bit] == null) {
                    curr.children[bit] = new TrieNode();
                }
                curr = curr.children[bit];
                curr.count++;
            }
        }

        private void collect(TrieNode curr, int bit, java.util.List<Integer> result) {
            if (curr == null) {
                return;
            }
            if (curr.children[0] == null && curr.children[1] == null) {
                result.add(bit);
                return;
            }
            while (curr.children[0] != null && curr.children[0].count-- > 0)
                collect(curr.children[0], bit << 1, result);
            while (curr.children[1] != null && curr.children[1].count-- > 0)
                collect(curr.children[1], bit << 1 | 1, result);
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
