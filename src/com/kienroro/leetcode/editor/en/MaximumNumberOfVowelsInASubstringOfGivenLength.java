// Given a string s and an integer k, return the maximum number of vowel letters in any substring ofswith lengthk.
//
// Vowel letters in English are 'a', 'e', 'i', 'o', and 'u'.
//
// Example 1:
//
// Input: s = "abciiidef", k = 3
// Output: 3
// Explanation: The substring "iii" contains 3 vowel letters.
//
// Example 2:
//
// Input: s = "aeiou", k = 2
// Output: 2
// Explanation: Any substring of length 2 contains 2 vowels.
//
// Example 3:
//
// Input: s = "leetcode", k = 3
// Output: 2
// Explanation: "lee", "eet" and "ode" contain 2 vowels.
//
// Constraints:
//
// - 1 <= s.length <= 105
// - s consists of lowercase English letters.
// - 1 <= k <= s.length

package com.kienroro.leetcode.editor.en;

import java.util.Set;

public class MaximumNumberOfVowelsInASubstringOfGivenLength {
    public static void main(String[] args) {
        MaximumNumberOfVowelsInASubstringOfGivenLength outer = new MaximumNumberOfVowelsInASubstringOfGivenLength();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        String s1 = "abciiidef";
        int k1 = 3;
        int actual1 = solution.maxVowels(s1, k1);
        int expected1 = 3;
        boolean pass1 = actual1 == expected1;
        total++;
        if (pass1)
            passed++;
        System.out.println("=== CASE 1 ===");
        System.out.println("Input:");
        System.out.println("  s=\"" + s1 + "\", k=" + k1);
        System.out.println("Actual:");
        System.out.println("  " + actual1);
        System.out.println("Expected:");
        System.out.println("  " + expected1);
        System.out.println("Pass:");
        System.out.println("  " + pass1);

        String s2 = "aeiou";
        int k2 = 2;
        int actual2 = solution.maxVowels(s2, k2);
        int expected2 = 2;
        boolean pass2 = actual2 == expected2;
        total++;
        if (pass2)
            passed++;
        System.out.println("=== CASE 2 ===");
        System.out.println("Input:");
        System.out.println("  s=\"" + s2 + "\", k=" + k2);
        System.out.println("Actual:");
        System.out.println("  " + actual2);
        System.out.println("Expected:");
        System.out.println("  " + expected2);
        System.out.println("Pass:");
        System.out.println("  " + pass2);

        String s3 = "leetcode";
        int k3 = 3;
        int actual3 = solution.maxVowels(s3, k3);
        int expected3 = 2;
        boolean pass3 = actual3 == expected3;
        total++;
        if (pass3)
            passed++;
        System.out.println("=== CASE 3 ===");
        System.out.println("Input:");
        System.out.println("  s=\"" + s3 + "\", k=" + k3);
        System.out.println("Actual:");
        System.out.println("  " + actual3);
        System.out.println("Expected:");
        System.out.println("  " + expected3);
        System.out.println("Pass:");
        System.out.println("  " + pass3);

        String s4 = "rhythms";
        int k4 = 4;
        int actual4 = solution.maxVowels(s4, k4);
        int expected4 = 0;
        boolean pass4 = actual4 == expected4;
        total++;
        if (pass4)
            passed++;
        System.out.println("=== CASE 4 ===");
        System.out.println("Input:");
        System.out.println("  s=\"" + s4 + "\", k=" + k4);
        System.out.println("Actual:");
        System.out.println("  " + actual4);
        System.out.println("Expected:");
        System.out.println("  " + expected4);
        System.out.println("Pass:");
        System.out.println("  " + pass4);

        String s5 = "weallloveyou";
        int k5 = 7;
        int actual5 = solution.maxVowels(s5, k5);
        int expected5 = 4;
        boolean pass5 = actual5 == expected5;
        total++;
        if (pass5)
            passed++;
        System.out.println("=== CASE 5 ===");
        System.out.println("Input:");
        System.out.println("  s=\"" + s5 + "\", k=" + k5);
        System.out.println("Actual:");
        System.out.println("  " + actual5);
        System.out.println("Expected:");
        System.out.println("  " + expected5);
        System.out.println("Pass:");
        System.out.println("  " + pass5);

        String s6 = "a";
        int k6 = 1;
        int actual6 = solution.maxVowels(s6, k6);
        int expected6 = 1;
        boolean pass6 = actual6 == expected6;
        total++;
        if (pass6)
            passed++;
        System.out.println("=== CASE 6 ===");
        System.out.println("Input:");
        System.out.println("  s=\"" + s6 + "\", k=" + k6);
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
        public int maxVowels(String s, int k) {
            Set<Character> vowels = Set.of('a', 'e', 'i', 'o', 'u');
            int count = (int) s.substring(0, k)
                    .chars()
                    .mapToObj(c -> (char) c)
                    .filter(vowels::contains)
                    .count();
            int ans = count;
            for (int i = k; i < s.length(); i++) {
                if (ans == k) {
                    return ans;
                }
                if (vowels.contains(s.charAt(i)) && !vowels.contains(s.charAt(i - k))) {
                    count++;
                } else if (!vowels.contains(s.charAt(i)) && vowels.contains(s.charAt(i - k))) {
                    count--;
                }
                ans = Math.max(ans, count);
            }
            return ans;
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
