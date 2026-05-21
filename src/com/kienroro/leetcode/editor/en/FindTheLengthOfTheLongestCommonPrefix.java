// You are given two arrays with positive integers arr1 and arr2.
//
// A prefix of a positive integer is an integer formed by one or more of its digits, starting from its leftmost digit. For example, 123 is a prefix of the integer 12345, while 234 is not.
//
// A common prefix of two integers a and b is an integer c, such that c is a prefix of both a and b. For example, 5655359 and 56554 have common prefixes 565 and 5655 while 1223 and 43456 do not have a common prefix.
//
// You need to find the length of the longest common prefix between all pairs of integers (x, y) such that x belongs to arr1 and y belongs to arr2.
//
// Return the length of the longest common prefix among all pairs.If no common prefix exists among them, return 0.
//
// Example 1:
//
// Input: arr1 = [1,10,100], arr2 = [1000]
// Output: 3
// Explanation: There are 3 pairs (arr1[i], arr2[j]):
// - The longest common prefix of (1, 1000) is 1.
// - The longest common prefix of (10, 1000) is 10.
// - The longest common prefix of (100, 1000) is 100.
// The longest common prefix is 100 with a length of 3.
//
// Example 2:
//
// Input: arr1 = [1,2,3], arr2 = [4,4,4]
// Output: 0
// Explanation: There exists no common prefix for any pair (arr1[i], arr2[j]), hence we return 0.
// Note that common prefixes between elements of the same array do not count.
//
// Constraints:
//
// - 1 <= arr1.length, arr2.length <= 5 * 104
// - 1 <= arr1[i], arr2[i] <= 108

package com.kienroro.leetcode.editor.en;

public class FindTheLengthOfTheLongestCommonPrefix {
    public static void main(String[] args) {
        FindTheLengthOfTheLongestCommonPrefix outer = new FindTheLengthOfTheLongestCommonPrefix();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        int[] arr1Case1 = { 1, 10, 100 };
        int[] arr2Case1 = { 1000 };
        String arr1Case1Text = java.util.Arrays.toString(arr1Case1);
        String arr2Case1Text = java.util.Arrays.toString(arr2Case1);
        int actual1 = solution.longestCommonPrefix(arr1Case1, arr2Case1);
        int expected1 = 3;
        boolean pass1 = actual1 == expected1;
        total++;
        if (pass1)
            passed++;
        System.out.println("=== CASE 1 ===");
        System.out.println("Input:");
        System.out.println("  arr1=" + arr1Case1Text);
        System.out.println("  arr2=" + arr2Case1Text);
        System.out.println("Actual:");
        System.out.println("  " + actual1);
        System.out.println("Expected:");
        System.out.println("  " + expected1);
        System.out.println("Pass:");
        System.out.println("  " + pass1);

        int[] arr1Case2 = { 1, 2, 3 };
        int[] arr2Case2 = { 4, 4, 4 };
        String arr1Case2Text = java.util.Arrays.toString(arr1Case2);
        String arr2Case2Text = java.util.Arrays.toString(arr2Case2);
        int actual2 = solution.longestCommonPrefix(arr1Case2, arr2Case2);
        int expected2 = 0;
        boolean pass2 = actual2 == expected2;
        total++;
        if (pass2)
            passed++;
        System.out.println("=== CASE 2 ===");
        System.out.println("Input:");
        System.out.println("  arr1=" + arr1Case2Text);
        System.out.println("  arr2=" + arr2Case2Text);
        System.out.println("Actual:");
        System.out.println("  " + actual2);
        System.out.println("Expected:");
        System.out.println("  " + expected2);
        System.out.println("Pass:");
        System.out.println("  " + pass2);

        int[] arr1Case3 = { 12345, 678 };
        int[] arr2Case3 = { 123, 9123 };
        String arr1Case3Text = java.util.Arrays.toString(arr1Case3);
        String arr2Case3Text = java.util.Arrays.toString(arr2Case3);
        int actual3 = solution.longestCommonPrefix(arr1Case3, arr2Case3);
        int expected3 = 3;
        boolean pass3 = actual3 == expected3;
        total++;
        if (pass3)
            passed++;
        System.out.println("=== CASE 3 ===");
        System.out.println("Input:");
        System.out.println("  arr1=" + arr1Case3Text);
        System.out.println("  arr2=" + arr2Case3Text);
        System.out.println("Actual:");
        System.out.println("  " + actual3);
        System.out.println("Expected:");
        System.out.println("  " + expected3);
        System.out.println("Pass:");
        System.out.println("  " + pass3);

        int[] arr1Case4 = { 987654321, 987, 45 };
        int[] arr2Case4 = { 987000, 98, 123 };
        String arr1Case4Text = java.util.Arrays.toString(arr1Case4);
        String arr2Case4Text = java.util.Arrays.toString(arr2Case4);
        int actual4 = solution.longestCommonPrefix(arr1Case4, arr2Case4);
        int expected4 = 3;
        boolean pass4 = actual4 == expected4;
        total++;
        if (pass4)
            passed++;
        System.out.println("=== CASE 4 ===");
        System.out.println("Input:");
        System.out.println("  arr1=" + arr1Case4Text);
        System.out.println("  arr2=" + arr2Case4Text);
        System.out.println("Actual:");
        System.out.println("  " + actual4);
        System.out.println("Expected:");
        System.out.println("  " + expected4);
        System.out.println("Pass:");
        System.out.println("  " + pass4);

        int[] arr1Case5 = { 101, 202, 303 };
        int[] arr2Case5 = { 10, 20, 30 };
        String arr1Case5Text = java.util.Arrays.toString(arr1Case5);
        String arr2Case5Text = java.util.Arrays.toString(arr2Case5);
        int actual5 = solution.longestCommonPrefix(arr1Case5, arr2Case5);
        int expected5 = 2;
        boolean pass5 = actual5 == expected5;
        total++;
        if (pass5)
            passed++;
        System.out.println("=== CASE 5 ===");
        System.out.println("Input:");
        System.out.println("  arr1=" + arr1Case5Text);
        System.out.println("  arr2=" + arr2Case5Text);
        System.out.println("Actual:");
        System.out.println("  " + actual5);
        System.out.println("Expected:");
        System.out.println("  " + expected5);
        System.out.println("Pass:");
        System.out.println("  " + pass5);

        int[] arr1Case6 = { 9 };
        int[] arr2Case6 = { 99999999 };
        String arr1Case6Text = java.util.Arrays.toString(arr1Case6);
        String arr2Case6Text = java.util.Arrays.toString(arr2Case6);
        int actual6 = solution.longestCommonPrefix(arr1Case6, arr2Case6);
        int expected6 = 1;
        boolean pass6 = actual6 == expected6;
        total++;
        if (pass6)
            passed++;
        System.out.println("=== CASE 6 ===");
        System.out.println("Input:");
        System.out.println("  arr1=" + arr1Case6Text);
        System.out.println("  arr2=" + arr2Case6Text);
        System.out.println("Actual:");
        System.out.println("  " + actual6);
        System.out.println("Expected:");
        System.out.println("  " + expected6);
        System.out.println("Pass:");
        System.out.println("  " + pass6);

        int[] arr1Case7 = { 100000000, 100 };
        int[] arr2Case7 = { 10000000, 100000000 };
        String arr1Case7Text = java.util.Arrays.toString(arr1Case7);
        String arr2Case7Text = java.util.Arrays.toString(arr2Case7);
        int actual7 = solution.longestCommonPrefix(arr1Case7, arr2Case7);
        int expected7 = 9;
        boolean pass7 = actual7 == expected7;
        total++;
        if (pass7)
            passed++;
        System.out.println("=== CASE 7 ===");
        System.out.println("Input:");
        System.out.println("  arr1=" + arr1Case7Text);
        System.out.println("  arr2=" + arr2Case7Text);
        System.out.println("Actual:");
        System.out.println("  " + actual7);
        System.out.println("Expected:");
        System.out.println("  " + expected7);
        System.out.println("Pass:");
        System.out.println("  " + pass7);

        int[] arr1Case8 = { 123, 456, 789 };
        int[] arr2Case8 = { 12, 4567, 78 };
        String arr1Case8Text = java.util.Arrays.toString(arr1Case8);
        String arr2Case8Text = java.util.Arrays.toString(arr2Case8);
        int actual8 = solution.longestCommonPrefix(arr1Case8, arr2Case8);
        int expected8 = 3;
        boolean pass8 = actual8 == expected8;
        total++;
        if (pass8)
            passed++;
        System.out.println("=== CASE 8 ===");
        System.out.println("Input:");
        System.out.println("  arr1=" + arr1Case8Text);
        System.out.println("  arr2=" + arr2Case8Text);
        System.out.println("Actual:");
        System.out.println("  " + actual8);
        System.out.println("Expected:");
        System.out.println("  " + expected8);
        System.out.println("Pass:");
        System.out.println("  " + pass8);

        System.out.println("SUMMARY -> passed: " + passed + "/" + total + ", failed: " + (total - passed));
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        class TrieNode {
            TrieNode[] children = new TrieNode[10];
            boolean isEndOfNumber;
        }

        private TrieNode root;

        public void insert(int number) {
            TrieNode current = root;
            String numStr = Integer.toString(number);
            for (char digit : numStr.toCharArray()) {
                int index = digit - '0';
                if (current.children[index] == null) {
                    current.children[index] = new TrieNode();
                }
                current = current.children[index];
            }
            current.isEndOfNumber = true;
        }

        public int getLengthPrefix(int num) {
            TrieNode current = root;
            String numStr = Integer.toString(num);
            int count = 0;
            for (char c : numStr.toCharArray()) {
                int index = c - '0';
                if (current.children[index] == null) {
                    return count;
                }
                count++;
                current = current.children[index];
            }
            return count;
        }

        public int longestCommonPrefix(int[] arr1, int[] arr2) {
            this.root = new TrieNode();
            int ans = 0;
            for (int num : arr1) {
                insert(num);
            }
            for (int num : arr2) {
                ans = Math.max(ans, getLengthPrefix(num));
            }
            return ans;
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
