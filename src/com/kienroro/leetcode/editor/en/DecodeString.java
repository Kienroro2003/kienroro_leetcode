// Given an encoded string, return its decoded string.
//
// The encoding rule is: k[encoded_string], where the encoded_string inside the square brackets is being repeated exactly k times. Note that k is guaranteed to be a positive integer.
//
// You may assume that the input string is always valid; there are no extra white spaces, square brackets are well-formed, etc. Furthermore, you may assume that the original data does not contain any digits and that digits are only for those repeat numbers, k. For example, there will not be input like 3a or 2[4].
//
// The test cases are generated so that the length of the output will never exceed 105.
//
// Example 1:
//
// Input: s = "3[a]2[bc]"
// Output: "aaabcbc"
//
// Example 2:
//
// Input: s = "3[a2[c]]"
// Output: "accaccacc"
//
// Example 3:
//
// Input: s = "2[abc]3[cd]ef"
// Output: "abcabccdcdcdef"
//
// Constraints:
//
// - 1 <= s.length <= 30
// - s consists of lowercase English letters, digits, and square brackets '[]'.
// - s is guaranteed to be a valid input.
// - All the integers in s are in the range [1, 300].

package com.kienroro.leetcode.editor.en;

import java.util.ArrayDeque;
import java.util.Deque;

public class DecodeString {
    public static void main(String[] args) {
        DecodeString outer = new DecodeString();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        String s1 = "3[a]2[bc]";
        String actual1 = solution.decodeString(s1);
        String expected1 = "aaabcbc";
        boolean pass1 = java.util.Objects.equals(actual1, expected1);
        total++;
        if (pass1)
            passed++;
        System.out.println("=== CASE 1 ===");
        System.out.println("Input:");
        System.out.println("  s=\"" + s1 + "\"");
        System.out.println("Actual:");
        System.out.println("  \"" + actual1 + "\"");
        System.out.println("Expected:");
        System.out.println("  \"" + expected1 + "\"");
        System.out.println("Pass:");
        System.out.println("  " + pass1);

        String s2 = "3[a2[c]]";
        String actual2 = solution.decodeString(s2);
        String expected2 = "accaccacc";
        boolean pass2 = java.util.Objects.equals(actual2, expected2);
        total++;
        if (pass2)
            passed++;
        System.out.println("=== CASE 2 ===");
        System.out.println("Input:");
        System.out.println("  s=\"" + s2 + "\"");
        System.out.println("Actual:");
        System.out.println("  \"" + actual2 + "\"");
        System.out.println("Expected:");
        System.out.println("  \"" + expected2 + "\"");
        System.out.println("Pass:");
        System.out.println("  " + pass2);

        String s3 = "2[abc]3[cd]ef";
        String actual3 = solution.decodeString(s3);
        String expected3 = "abcabccdcdcdef";
        boolean pass3 = java.util.Objects.equals(actual3, expected3);
        total++;
        if (pass3)
            passed++;
        System.out.println("=== CASE 3 ===");
        System.out.println("Input:");
        System.out.println("  s=\"" + s3 + "\"");
        System.out.println("Actual:");
        System.out.println("  \"" + actual3 + "\"");
        System.out.println("Expected:");
        System.out.println("  \"" + expected3 + "\"");
        System.out.println("Pass:");
        System.out.println("  " + pass3);

        String s4 = "abc3[cd]xyz";
        String actual4 = solution.decodeString(s4);
        String expected4 = "abccdcdcdxyz";
        boolean pass4 = java.util.Objects.equals(actual4, expected4);
        total++;
        if (pass4)
            passed++;
        System.out.println("=== CASE 4 ===");
        System.out.println("Input:");
        System.out.println("  s=\"" + s4 + "\"");
        System.out.println("Actual:");
        System.out.println("  \"" + actual4 + "\"");
        System.out.println("Expected:");
        System.out.println("  \"" + expected4 + "\"");
        System.out.println("Pass:");
        System.out.println("  " + pass4);

        String s5 = "10[a]";
        String actual5 = solution.decodeString(s5);
        String expected5 = "aaaaaaaaaa";
        boolean pass5 = java.util.Objects.equals(actual5, expected5);
        total++;
        if (pass5)
            passed++;
        System.out.println("=== CASE 5 ===");
        System.out.println("Input:");
        System.out.println("  s=\"" + s5 + "\"");
        System.out.println("Actual:");
        System.out.println("  \"" + actual5 + "\"");
        System.out.println("Expected:");
        System.out.println("  \"" + expected5 + "\"");
        System.out.println("Pass:");
        System.out.println("  " + pass5);

        String s6 = "2[3[a]b]";
        String actual6 = solution.decodeString(s6);
        String expected6 = "aaabaaab";
        boolean pass6 = java.util.Objects.equals(actual6, expected6);
        total++;
        if (pass6)
            passed++;
        System.out.println("=== CASE 6 ===");
        System.out.println("Input:");
        System.out.println("  s=\"" + s6 + "\"");
        System.out.println("Actual:");
        System.out.println("  \"" + actual6 + "\"");
        System.out.println("Expected:");
        System.out.println("  \"" + expected6 + "\"");
        System.out.println("Pass:");
        System.out.println("  " + pass6);

        System.out.println("SUMMARY -> passed: " + passed + "/" + total + ", failed: " + (total - passed));
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        record Pair(int key, StringBuilder value) {
        };

        public String decodeString(String s) {
            Deque<Pair> stack = new ArrayDeque<>();
            StringBuilder sn = new StringBuilder();
            stack.push(new Pair(1, new StringBuilder()));
            for (char c : s.toCharArray()) {
                if (Character.isLowerCase(c)) {
                    stack.peek().value().append(c);
                } else if (Character.isDigit(c)) {
                    sn.append(c);
                } else if (c == '[') {
                    int k = Integer.valueOf(sn.toString());
                    sn.setLength(0);
                    stack.push(new Pair(k, new StringBuilder()));
                } else {
                    Pair pair = stack.pop();
                    Pair top = stack.peek();
                    top.value().repeat(pair.value(), pair.key());
                }
            }
            return stack.pop().value().toString();

        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
