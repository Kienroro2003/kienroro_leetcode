// Given an array of characters chars, compress it using the following algorithm:
//
// Begin with an empty string s. For each group of consecutive repeating characters in chars:
//
// - If the group's length is 1, append the character to s.
// - Otherwise, append the character followed by the group's length.
//
// The compressed string s should not be returned separately, but instead, be stored in the input character array chars. Note that group lengths that are 10 or longer will be split into multiple characters in chars.
//
// After you are done modifying the input array, return the new length of the array.
//
// You must write an algorithm that uses only constant extra space.
//
// Note:The characters in the array beyond the returned length do not matter and should be ignored.
//
// Example 1:
//
// Input: chars = ["a","a","b","b","c","c","c"]
// Output: 6
// Explanation: The groups are "aa", "bb", and "ccc". This compresses to "a2b2c3".
//
// Example 2:
//
// Input: chars = ["a"]
// Output: 1
// Explanation: The only group is "a", which remains uncompressed since it's a single character.
//
// Example 3:
//
// Input: chars = ["a","b","b","b","b","b","b","b","b","b","b","b","b"]
// Output: 4
// Explanation: The groups are "a" and "bbbbbbbbbbbb". This compresses to "ab12".
//
// Constraints:
//
// - 1 <= chars.length <= 2000
// - chars[i] is a lowercase English letter, uppercase English letter, digit, or symbol.

package com.kienroro.leetcode.editor.en;

public class StringCompression {
    public static void main(String[] args) {
        StringCompression outer = new StringCompression();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        char[] chars1 = { 'a', 'a', 'b', 'b', 'c', 'c', 'c' };
        String input1 = java.util.Arrays.toString(chars1);
        int actualLength1 = solution.compress(chars1);
        char[] actualChars1 = java.util.Arrays.copyOf(chars1, actualLength1);
        char[] expectedChars1 = { 'a', '2', 'b', '2', 'c', '3' };
        int expectedLength1 = 6;
        boolean pass1 = actualLength1 == expectedLength1 && java.util.Arrays.equals(actualChars1, expectedChars1);
        total++;
        if (pass1)
            passed++;
        System.out.println("=== CASE 1 ===");
        System.out.println("Input:");
        System.out.println("  chars=" + input1);
        System.out.println("Actual:");
        System.out
                .println("  length=" + actualLength1 + ", chars[0:length]=" + java.util.Arrays.toString(actualChars1));
        System.out.println("Expected:");
        System.out.println(
                "  length=" + expectedLength1 + ", chars[0:length]=" + java.util.Arrays.toString(expectedChars1));
        System.out.println("Pass:");
        System.out.println("  " + pass1);

        char[] chars2 = { 'a' };
        String input2 = java.util.Arrays.toString(chars2);
        int actualLength2 = solution.compress(chars2);
        char[] actualChars2 = java.util.Arrays.copyOf(chars2, actualLength2);
        char[] expectedChars2 = { 'a' };
        int expectedLength2 = 1;
        boolean pass2 = actualLength2 == expectedLength2 && java.util.Arrays.equals(actualChars2, expectedChars2);
        total++;
        if (pass2)
            passed++;
        System.out.println("=== CASE 2 ===");
        System.out.println("Input:");
        System.out.println("  chars=" + input2);
        System.out.println("Actual:");
        System.out
                .println("  length=" + actualLength2 + ", chars[0:length]=" + java.util.Arrays.toString(actualChars2));
        System.out.println("Expected:");
        System.out.println(
                "  length=" + expectedLength2 + ", chars[0:length]=" + java.util.Arrays.toString(expectedChars2));
        System.out.println("Pass:");
        System.out.println("  " + pass2);

        char[] chars3 = { 'a', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b' };
        String input3 = java.util.Arrays.toString(chars3);
        int actualLength3 = solution.compress(chars3);
        char[] actualChars3 = java.util.Arrays.copyOf(chars3, actualLength3);
        char[] expectedChars3 = { 'a', 'b', '1', '2' };
        int expectedLength3 = 4;
        boolean pass3 = actualLength3 == expectedLength3 && java.util.Arrays.equals(actualChars3, expectedChars3);
        total++;
        if (pass3)
            passed++;
        System.out.println("=== CASE 3 ===");
        System.out.println("Input:");
        System.out.println("  chars=" + input3);
        System.out.println("Actual:");
        System.out
                .println("  length=" + actualLength3 + ", chars[0:length]=" + java.util.Arrays.toString(actualChars3));
        System.out.println("Expected:");
        System.out.println(
                "  length=" + expectedLength3 + ", chars[0:length]=" + java.util.Arrays.toString(expectedChars3));
        System.out.println("Pass:");
        System.out.println("  " + pass3);

        char[] chars4 = { 'x', 'x', 'x', 'x', 'x', 'x', 'x', 'x', 'x', 'x' };
        String input4 = java.util.Arrays.toString(chars4);
        int actualLength4 = solution.compress(chars4);
        char[] actualChars4 = java.util.Arrays.copyOf(chars4, actualLength4);
        char[] expectedChars4 = { 'x', '1', '0' };
        int expectedLength4 = 3;
        boolean pass4 = actualLength4 == expectedLength4 && java.util.Arrays.equals(actualChars4, expectedChars4);
        total++;
        if (pass4)
            passed++;
        System.out.println("=== CASE 4 ===");
        System.out.println("Input:");
        System.out.println("  chars=" + input4);
        System.out.println("Actual:");
        System.out
                .println("  length=" + actualLength4 + ", chars[0:length]=" + java.util.Arrays.toString(actualChars4));
        System.out.println("Expected:");
        System.out.println(
                "  length=" + expectedLength4 + ", chars[0:length]=" + java.util.Arrays.toString(expectedChars4));
        System.out.println("Pass:");
        System.out.println("  " + pass4);

        char[] chars5 = { 'a', 'b', 'c', 'd' };
        String input5 = java.util.Arrays.toString(chars5);
        int actualLength5 = solution.compress(chars5);
        char[] actualChars5 = java.util.Arrays.copyOf(chars5, actualLength5);
        char[] expectedChars5 = { 'a', 'b', 'c', 'd' };
        int expectedLength5 = 4;
        boolean pass5 = actualLength5 == expectedLength5 && java.util.Arrays.equals(actualChars5, expectedChars5);
        total++;
        if (pass5)
            passed++;
        System.out.println("=== CASE 5 ===");
        System.out.println("Input:");
        System.out.println("  chars=" + input5);
        System.out.println("Actual:");
        System.out
                .println("  length=" + actualLength5 + ", chars[0:length]=" + java.util.Arrays.toString(actualChars5));
        System.out.println("Expected:");
        System.out.println(
                "  length=" + expectedLength5 + ", chars[0:length]=" + java.util.Arrays.toString(expectedChars5));
        System.out.println("Pass:");
        System.out.println("  " + pass5);

        char[] chars6 = { '1', '1', '1', '!', '!', 'a', 'a', 'a', 'a', 'a', 'a', 'a', 'a', 'a', 'a' };
        String input6 = java.util.Arrays.toString(chars6);
        int actualLength6 = solution.compress(chars6);
        char[] actualChars6 = java.util.Arrays.copyOf(chars6, actualLength6);
        char[] expectedChars6 = { '1', '3', '!', '2', 'a', '1', '0' };
        int expectedLength6 = 7;
        boolean pass6 = actualLength6 == expectedLength6 && java.util.Arrays.equals(actualChars6, expectedChars6);
        total++;
        if (pass6)
            passed++;
        System.out.println("=== CASE 6 ===");
        System.out.println("Input:");
        System.out.println("  chars=" + input6);
        System.out.println("Actual:");
        System.out
                .println("  length=" + actualLength6 + ", chars[0:length]=" + java.util.Arrays.toString(actualChars6));
        System.out.println("Expected:");
        System.out.println(
                "  length=" + expectedLength6 + ", chars[0:length]=" + java.util.Arrays.toString(expectedChars6));
        System.out.println("Pass:");
        System.out.println("  " + pass6);

        System.out.println("SUMMARY -> passed: " + passed + "/" + total + ", failed: " + (total - passed));
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        public int compress(char[] chars) {
            int write = 0;
            int read = 0;

            while (read < chars.length) {
                char current = chars[read];
                int count = 0;

                while (read < chars.length && chars[read] == current) {
                    read++;
                    count++;
                }

                chars[write++] = current;
                if (count > 1) {
                    String countText = String.valueOf(count);
                    for (int i = 0; i < countText.length(); i++) {
                        chars[write++] = countText.charAt(i);
                    }
                }
            }

            return write;
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
