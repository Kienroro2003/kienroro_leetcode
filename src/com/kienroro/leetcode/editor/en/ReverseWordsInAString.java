// Given an input string s, reverse the order of the words.
//
// A word is defined as a sequence of non-space characters. The words in s will be separated by at least one space.
//
// Return a string of the words in reverse order concatenated by a single space.
//
// Note that s may contain leading or trailing spaces or multiple spaces between two words. The returned string should only have a single space separating the words. Do not include any extra spaces.
//
// Example 1:
//
// Input: s = "the sky is blue"
// Output: "blue is sky the"
//
// Example 2:
//
// Input: s = "  hello world  "
// Output: "world hello"
// Explanation: Your reversed string should not contain leading or trailing spaces.
//
// Example 3:
//
// Input: s = "a good   example"
// Output: "example good a"
// Explanation: You need to reduce multiple spaces between two words to a single space in the reversed string.
//
// Constraints:
//
// - 1 <= s.length <= 104
// - s contains English letters (upper-case and lower-case), digits, and spaces ' '.
// - There is at least one word in s.
//
// Follow-up:If the string data type is mutable in your language, can you solve it in-place with O(1) extra space?

package com.kienroro.leetcode.editor.en;

public class ReverseWordsInAString {
    public static void main(String[] args) {
        ReverseWordsInAString outer = new ReverseWordsInAString();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        String input1 = "the sky is blue";
        String actual1 = solution.reverseWords(input1);
        String expected1 = "blue is sky the";
        boolean pass1 = java.util.Objects.equals(actual1, expected1);
        total++;
        if (pass1)
            passed++;
        System.out.println("=== CASE 1 ===");
        System.out.println("Input:");
        System.out.println("  s=\"" + input1 + "\"");
        System.out.println("Actual:");
        System.out.println("  \"" + actual1 + "\"");
        System.out.println("Expected:");
        System.out.println("  \"" + expected1 + "\"");
        System.out.println("Pass:");
        System.out.println("  " + pass1);

        String input2 = "  hello world  ";
        String actual2 = solution.reverseWords(input2);
        String expected2 = "world hello";
        boolean pass2 = java.util.Objects.equals(actual2, expected2);
        total++;
        if (pass2)
            passed++;
        System.out.println("=== CASE 2 ===");
        System.out.println("Input:");
        System.out.println("  s=\"" + input2 + "\"");
        System.out.println("Actual:");
        System.out.println("  \"" + actual2 + "\"");
        System.out.println("Expected:");
        System.out.println("  \"" + expected2 + "\"");
        System.out.println("Pass:");
        System.out.println("  " + pass2);

        String input3 = "a good   example";
        String actual3 = solution.reverseWords(input3);
        String expected3 = "example good a";
        boolean pass3 = java.util.Objects.equals(actual3, expected3);
        total++;
        if (pass3)
            passed++;
        System.out.println("=== CASE 3 ===");
        System.out.println("Input:");
        System.out.println("  s=\"" + input3 + "\"");
        System.out.println("Actual:");
        System.out.println("  \"" + actual3 + "\"");
        System.out.println("Expected:");
        System.out.println("  \"" + expected3 + "\"");
        System.out.println("Pass:");
        System.out.println("  " + pass3);

        String input4 = "  Bob    Loves  Alice   ";
        String actual4 = solution.reverseWords(input4);
        String expected4 = "Alice Loves Bob";
        boolean pass4 = java.util.Objects.equals(actual4, expected4);
        total++;
        if (pass4)
            passed++;
        System.out.println("=== CASE 4 ===");
        System.out.println("Input:");
        System.out.println("  s=\"" + input4 + "\"");
        System.out.println("Actual:");
        System.out.println("  \"" + actual4 + "\"");
        System.out.println("Expected:");
        System.out.println("  \"" + expected4 + "\"");
        System.out.println("Pass:");
        System.out.println("  " + pass4);

        String input5 = "single";
        String actual5 = solution.reverseWords(input5);
        String expected5 = "single";
        boolean pass5 = java.util.Objects.equals(actual5, expected5);
        total++;
        if (pass5)
            passed++;
        System.out.println("=== CASE 5 ===");
        System.out.println("Input:");
        System.out.println("  s=\"" + input5 + "\"");
        System.out.println("Actual:");
        System.out.println("  \"" + actual5 + "\"");
        System.out.println("Expected:");
        System.out.println("  \"" + expected5 + "\"");
        System.out.println("Pass:");
        System.out.println("  " + pass5);

        String input6 = "  multiple   spaces between   words  ";
        String actual6 = solution.reverseWords(input6);
        String expected6 = "words between spaces multiple";
        boolean pass6 = java.util.Objects.equals(actual6, expected6);
        total++;
        if (pass6)
            passed++;
        System.out.println("=== CASE 6 ===");
        System.out.println("Input:");
        System.out.println("  s=\"" + input6 + "\"");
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
        public String reverseWords(String s) {
            String[] words = s.trim().split("\\s+");
            StringBuilder sb = new StringBuilder();
            for (int i = words.length - 1; i >= 0; i--) {
                sb.append(words[i]);
                if (i > 0) {
                    sb.append(" ");
                }
            }
            return sb.toString();
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
