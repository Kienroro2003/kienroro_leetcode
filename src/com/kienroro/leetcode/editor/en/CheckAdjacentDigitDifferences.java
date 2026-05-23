// You are given a string s consisting of digits.
//
// Return true if the absolute difference between every pair of adjacent digits is at most 2, otherwise return false.
//
// The absolute difference between a and b is defined as abs(a - b).
//
// Example 1:
//
// Input: s = "132"
//
// Output: true
//
// Explanation:
//
// - The absolute difference between digits at s[0] and s[1] is abs(1 - 3) = 2.
// - The absolute difference between digits at s[1] and s[2] is abs(3 - 2) = 1.
// - Since both differences are at most 2, the answer is true.
//
// Example 2:
//
// Input: s = "129"
//
// Output: false
//
// Explanation:
//
// - The absolute difference between digits at s[0] and s[1] is abs(1 - 2) = 1.
// - The absolute difference between digits at s[1] and s[2] is abs(2 - 9) = 7, which is greater than 2.
// - Therefore, the answer is false.
//
// Constraints:
//
// - 2 <= s.length <= 100
// - s consists only of digits.

package com.kienroro.leetcode.editor.en;

public class CheckAdjacentDigitDifferences {
    public static void main(String[] args) {
        CheckAdjacentDigitDifferences outer = new CheckAdjacentDigitDifferences();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        String s1 = "132";
        boolean actual1 = solution.isAdjacentDiffAtMostTwo(s1);
        boolean expected1 = true;
        boolean pass1 = actual1 == expected1;
        total++;
        if (pass1)
            passed++;
        System.out.println("=== CASE 1 ===");
        System.out.println("Input:");
        System.out.println("  s=\"" + s1 + "\"");
        System.out.println("Actual:");
        System.out.println("  " + actual1);
        System.out.println("Expected:");
        System.out.println("  " + expected1);
        System.out.println("Pass:");
        System.out.println("  " + pass1);

        String s2 = "129";
        boolean actual2 = solution.isAdjacentDiffAtMostTwo(s2);
        boolean expected2 = false;
        boolean pass2 = actual2 == expected2;
        total++;
        if (pass2)
            passed++;
        System.out.println("=== CASE 2 ===");
        System.out.println("Input:");
        System.out.println("  s=\"" + s2 + "\"");
        System.out.println("Actual:");
        System.out.println("  " + actual2);
        System.out.println("Expected:");
        System.out.println("  " + expected2);
        System.out.println("Pass:");
        System.out.println("  " + pass2);

        String s3 = "00";
        boolean actual3 = solution.isAdjacentDiffAtMostTwo(s3);
        boolean expected3 = true;
        boolean pass3 = actual3 == expected3;
        total++;
        if (pass3)
            passed++;
        System.out.println("=== CASE 3 ===");
        System.out.println("Input:");
        System.out.println("  s=\"" + s3 + "\"");
        System.out.println("Actual:");
        System.out.println("  " + actual3);
        System.out.println("Expected:");
        System.out.println("  " + expected3);
        System.out.println("Pass:");
        System.out.println("  " + pass3);

        String s4 = "97531";
        boolean actual4 = solution.isAdjacentDiffAtMostTwo(s4);
        boolean expected4 = true;
        boolean pass4 = actual4 == expected4;
        total++;
        if (pass4)
            passed++;
        System.out.println("=== CASE 4 ===");
        System.out.println("Input:");
        System.out.println("  s=\"" + s4 + "\"");
        System.out.println("Actual:");
        System.out.println("  " + actual4);
        System.out.println("Expected:");
        System.out.println("  " + expected4);
        System.out.println("Pass:");
        System.out.println("  " + pass4);

        String s5 = "24680";
        boolean actual5 = solution.isAdjacentDiffAtMostTwo(s5);
        boolean expected5 = false;
        boolean pass5 = actual5 == expected5;
        total++;
        if (pass5)
            passed++;
        System.out.println("=== CASE 5 ===");
        System.out.println("Input:");
        System.out.println("  s=\"" + s5 + "\"");
        System.out.println("Actual:");
        System.out.println("  " + actual5);
        System.out.println("Expected:");
        System.out.println("  " + expected5);
        System.out.println("Pass:");
        System.out.println("  " + pass5);

        String s6 = "13579";
        boolean actual6 = solution.isAdjacentDiffAtMostTwo(s6);
        boolean expected6 = true;
        boolean pass6 = actual6 == expected6;
        total++;
        if (pass6)
            passed++;
        System.out.println("=== CASE 6 ===");
        System.out.println("Input:");
        System.out.println("  s=\"" + s6 + "\"");
        System.out.println("Actual:");
        System.out.println("  " + actual6);
        System.out.println("Expected:");
        System.out.println("  " + expected6);
        System.out.println("Pass:");
        System.out.println("  " + pass6);

        String s7 = "909";
        boolean actual7 = solution.isAdjacentDiffAtMostTwo(s7);
        boolean expected7 = false;
        boolean pass7 = actual7 == expected7;
        total++;
        if (pass7)
            passed++;
        System.out.println("=== CASE 7 ===");
        System.out.println("Input:");
        System.out.println("  s=\"" + s7 + "\"");
        System.out.println("Actual:");
        System.out.println("  " + actual7);
        System.out.println("Expected:");
        System.out.println("  " + expected7);
        System.out.println("Pass:");
        System.out.println("  " + pass7);

        System.out.println("SUMMARY -> passed: " + passed + "/" + total + ", failed: " + (total - passed));
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        public boolean isAdjacentDiffAtMostTwo(String s) {
            for (int i = 1; i < s.length(); i++) {
                if (Math.abs(s.charAt(i) - s.charAt(i - 1)) > 2) {
                    return false;
                }
            }
            return true;

        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
