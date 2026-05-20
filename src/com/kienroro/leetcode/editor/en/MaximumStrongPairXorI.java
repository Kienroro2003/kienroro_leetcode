// You are given a 0-indexed integer array nums. A pair of integers x and y is called a strong pair if it satisfies the condition:
//
// - |x - y| <= min(x, y)
//
// You need to select two integers from nums such that they form a strong pair and their bitwise XOR is the maximum among all strong pairs in the array.
//
// Return the maximumXORvalue out of all possible strong pairs in the array nums.
//
// Note that you can pick the same integer twice to form a pair.
//
// Example 1:
//
// Input: nums = [1,2,3,4,5]
// Output: 7
// Explanation: There are 11 strong pairs in the array nums: (1, 1), (1, 2), (2, 2), (2, 3), (2, 4), (3, 3), (3, 4), (3, 5), (4, 4), (4, 5) and (5, 5).
// The maximum XOR possible from these pairs is 3 XOR 4 = 7.
//
// Example 2:
//
// Input: nums = [10,100]
// Output: 0
// Explanation: There are 2 strong pairs in the array nums: (10, 10) and (100, 100).
// The maximum XOR possible from these pairs is 10 XOR 10 = 0 since the pair (100, 100) also gives 100 XOR 100 = 0.
//
// Example 3:
//
// Input: nums = [5,6,25,30]
// Output: 7
// Explanation: There are 6 strong pairs in the array nums: (5, 5), (5, 6), (6, 6), (25, 25), (25, 30) and (30, 30).
// The maximum XOR possible from these pairs is 25 XOR 30 = 7 since the only other non-zero XOR value is 5 XOR 6 = 3.
//
// Constraints:
//
// - 1 <= nums.length <= 50
// - 1 <= nums[i] <= 100

package com.kienroro.leetcode.editor.en;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MaximumStrongPairXorI {
    public static void main(String[] args) {
        MaximumStrongPairXorI outer = new MaximumStrongPairXorI();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        int[] nums1 = { 1, 2, 3, 4, 5 };
        int actual1 = solution.maximumStrongPairXor(nums1);
        int expected1 = 7;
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

        int[] nums2 = { 10, 100 };
        int actual2 = solution.maximumStrongPairXor(nums2);
        int expected2 = 0;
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

        int[] nums3 = { 5, 6, 25, 30 };
        int actual3 = solution.maximumStrongPairXor(nums3);
        int expected3 = 7;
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

        int[] nums4 = { 1 };
        int actual4 = solution.maximumStrongPairXor(nums4);
        int expected4 = 0;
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

        int[] nums5 = { 8, 8, 15, 16 };
        int actual5 = solution.maximumStrongPairXor(nums5);
        int expected5 = 31;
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

        int[] nums6 = { 2, 7, 11, 20 };
        int actual6 = solution.maximumStrongPairXor(nums6);
        int expected6 = 31;
        boolean pass6 = actual6 == expected6;
        total++;
        if (pass6)
            passed++;
        System.out.println("=== CASE 6 ===");
        System.out.println("Input:");
        System.out.println("  nums=" + java.util.Arrays.toString(nums6));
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
        class TrieNode {
            TrieNode[] children = new TrieNode[2];
            int count = 0;
            int cacheCount = 0;
        }

        public static final int HARD_BIT = 6;
        private TrieNode root;

        public void insert(int num) {
            TrieNode node = root;
            for (int i = HARD_BIT; i >= 0; i--) {
                int bit = (num >> i) & 1;
                if (node.children[bit] == null) {
                    node.children[bit] = new TrieNode();
                }
                node = node.children[bit];
                node.count++;
                node.cacheCount++;
            }
        }

        private void remove(int num) {
            TrieNode node = root;
            for (int i = HARD_BIT; i >= 0; i--) {
                int bit = (num >> i) & 1;
                node = node.children[bit];
                node.count--;
                node.cacheCount--;
            }
        }

        public int getMaxXor(int num) {
            TrieNode node = root;
            int maxXor = 0;
            for (int i = HARD_BIT; i >= 0; i--) {
                int bit = (num >> i) & 1;
                int opposite = 1 - bit;
                if (node.children[opposite] != null && node.children[opposite].count > 0) {
                    maxXor |= 1 << i;
                    node = node.children[opposite];
                } else {
                    node = node.children[bit];
                }
            }
            return maxXor;
        }

        public void collect(TrieNode curr, int bit, List<Integer> result) {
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

        public void resetCount(TrieNode curr) {
            if (curr == null) {
                return;
            }
            if (curr.children[0] != null) {
                curr.children[0].count = curr.children[0].cacheCount;
                resetCount(curr.children[0]);
            }
            if (curr.children[1] != null) {
                curr.children[1].count = curr.children[1].cacheCount;
                resetCount(curr.children[1]);

            }
        }

        public int maximumStrongPairXor(int[] nums) {
            this.root = new TrieNode();
            Arrays.sort(nums);
            int ans = 0;
            int left = 0;
            int right = 0;
            for (right = 0; right < nums.length; right++) {
                insert(nums[right]);
                while (nums[right] > 2 * nums[left]) {
                    remove(nums[left]);
                    left++;
                }
                ans = Math.max(ans, getMaxXor(nums[right]));
            }
            return ans;
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
