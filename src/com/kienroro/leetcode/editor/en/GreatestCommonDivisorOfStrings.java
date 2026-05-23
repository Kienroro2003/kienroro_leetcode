// For two strings s and t, we say "t divides s" if and only if s = t + t + t + ... + t + t (i.e., t is concatenated with itself one or more times).
//
// Given two strings str1 and str2, return the largest stringxsuch thatxdivides bothstr1andstr2.
//
// Example 1:
//
// Input: str1 = "ABCABC", str2 = "ABC"
//
// Output: "ABC"
//
// Example 2:
//
// Input: str1 = "ABABAB", str2 = "ABAB"
//
// Output: "AB"
//
// Example 3:
//
// Input: str1 = "LEET", str2 = "CODE"
//
// Output: ""
//
// Example 4:
//
// Input: str1 = "AAAAAB", str2 = "AAA"
//
// Output: ""​​​​​​​
//
// Constraints:
//
// - 1 <= str1.length, str2.length <= 1000
// - str1 and str2 consist of English uppercase letters.

package com.kienroro.leetcode.editor.en;

import java.util.Arrays;

public class GreatestCommonDivisorOfStrings {
    public static void main(String[] args) {
        GreatestCommonDivisorOfStrings outer = new GreatestCommonDivisorOfStrings();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        String str1Case1 = "ABCABC";
        String str2Case1 = "ABC";
        String actual1 = solution.gcdOfStrings(str1Case1, str2Case1);
        String expected1 = "ABC";
        boolean pass1 = java.util.Objects.equals(actual1, expected1);
        total++;
        if (pass1)
            passed++;
        System.out.println("=== CASE 1 ===");
        System.out.println("Input:");
        System.out.println("  str1=\"" + str1Case1 + "\", str2=\"" + str2Case1 + "\"");
        System.out.println("Actual:");
        System.out.println("  \"" + actual1 + "\"");
        System.out.println("Expected:");
        System.out.println("  \"" + expected1 + "\"");
        System.out.println("Pass:");
        System.out.println("  " + pass1);

        String str1Case2 = "ABABAB";
        String str2Case2 = "ABAB";
        String actual2 = solution.gcdOfStrings(str1Case2, str2Case2);
        String expected2 = "AB";
        boolean pass2 = java.util.Objects.equals(actual2, expected2);
        total++;
        if (pass2)
            passed++;
        System.out.println("=== CASE 2 ===");
        System.out.println("Input:");
        System.out.println("  str1=\"" + str1Case2 + "\", str2=\"" + str2Case2 + "\"");
        System.out.println("Actual:");
        System.out.println("  \"" + actual2 + "\"");
        System.out.println("Expected:");
        System.out.println("  \"" + expected2 + "\"");
        System.out.println("Pass:");
        System.out.println("  " + pass2);

        String str1Case3 = "LEET";
        String str2Case3 = "CODE";
        String actual3 = solution.gcdOfStrings(str1Case3, str2Case3);
        String expected3 = "";
        boolean pass3 = java.util.Objects.equals(actual3, expected3);
        total++;
        if (pass3)
            passed++;
        System.out.println("=== CASE 3 ===");
        System.out.println("Input:");
        System.out.println("  str1=\"" + str1Case3 + "\", str2=\"" + str2Case3 + "\"");
        System.out.println("Actual:");
        System.out.println("  \"" + actual3 + "\"");
        System.out.println("Expected:");
        System.out.println("  \"" + expected3 + "\"");
        System.out.println("Pass:");
        System.out.println("  " + pass3);

        String str1Case4 = "AAAAAB";
        String str2Case4 = "AAA";
        String actual4 = solution.gcdOfStrings(str1Case4, str2Case4);
        String expected4 = "";
        boolean pass4 = java.util.Objects.equals(actual4, expected4);
        total++;
        if (pass4)
            passed++;
        System.out.println("=== CASE 4 ===");
        System.out.println("Input:");
        System.out.println("  str1=\"" + str1Case4 + "\", str2=\"" + str2Case4 + "\"");
        System.out.println("Actual:");
        System.out.println("  \"" + actual4 + "\"");
        System.out.println("Expected:");
        System.out.println("  \"" + expected4 + "\"");
        System.out.println("Pass:");
        System.out.println("  " + pass4);

        String str1Case5 = "ABCDEF";
        String str2Case5 = "ABC";
        String actual5 = solution.gcdOfStrings(str1Case5, str2Case5);
        String expected5 = "";
        boolean pass5 = java.util.Objects.equals(actual5, expected5);
        total++;
        if (pass5)
            passed++;
        System.out.println("=== CASE 5 ===");
        System.out.println("Input:");
        System.out.println("  str1=\"" + str1Case5 + "\", str2=\"" + str2Case5 + "\"");
        System.out.println("Actual:");
        System.out.println("  \"" + actual5 + "\"");
        System.out.println("Expected:");
        System.out.println("  \"" + expected5 + "\"");
        System.out.println("Pass:");
        System.out.println("  " + pass5);

        String str1Case6 = "AAAA";
        String str2Case6 = "AA";
        String actual6 = solution.gcdOfStrings(str1Case6, str2Case6);
        String expected6 = "AA";
        boolean pass6 = java.util.Objects.equals(actual6, expected6);
        total++;
        if (pass6)
            passed++;
        System.out.println("=== CASE 6 ===");
        System.out.println("Input:");
        System.out.println("  str1=\"" + str1Case6 + "\", str2=\"" + str2Case6 + "\"");
        System.out.println("Actual:");
        System.out.println("  \"" + actual6 + "\"");
        System.out.println("Expected:");
        System.out.println("  \"" + expected6 + "\"");
        System.out.println("Pass:");
        System.out.println("  " + pass6);

        String str1Case7 = "A";
        String str2Case7 = "A";
        String actual7 = solution.gcdOfStrings(str1Case7, str2Case7);
        String expected7 = "A";
        boolean pass7 = java.util.Objects.equals(actual7, expected7);
        total++;
        if (pass7)
            passed++;
        System.out.println("=== CASE 7 ===");
        System.out.println("Input:");
        System.out.println("  str1=\"" + str1Case7 + "\", str2=\"" + str2Case7 + "\"");
        System.out.println("Actual:");
        System.out.println("  \"" + actual7 + "\"");
        System.out.println("Expected:");
        System.out.println("  \"" + expected7 + "\"");
        System.out.println("Pass:");
        System.out.println("  " + pass7);

        System.out.println("SUMMARY -> passed: " + passed + "/" + total + ", failed: " + (total - passed));
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        public String gcdOfStrings(String str1, String str2) {
            if (!(str1 + str2).equals(str2 + str1)) {
                return "";
            }
            int gcdLength = gcd(str1.length(), str2.length());
            return str1.substring(0, gcdLength);
        }

        private int gcd(int a, int b) {
            if (b == 0) {
                return a;
            }
            return gcd(b, a % b);
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
