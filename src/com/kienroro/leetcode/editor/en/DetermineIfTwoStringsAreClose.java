// Two strings are considered close if you can attain one from the other using the following operations:
//
// - Operation 1: Swap any two existing characters. For example, abcde -> aecdb
//
// Operation 2: Transform every occurrence of one existing character into another existing character, and do the same with the other character.
//
// - For example, aacabb -> bbcbaa (all a's turn into b's, and all b's turn into a's)
//
// You can use the operations on either string as many times as necessary.
//
// Given two strings, word1 and word2, return trueifword1andword2are close, andfalseotherwise.
//
// Example 1:
//
// Input: word1 = "abc", word2 = "bca"
// Output: true
// Explanation: You can attain word2 from word1 in 2 operations.
// Apply Operation 1: "abc" -> "acb"
// Apply Operation 1: "acb" -> "bca"
//
// Example 2:
//
// Input: word1 = "a", word2 = "aa"
// Output: false
// Explanation:It is impossible to attain word2 from word1, or vice versa, in any number of operations.
//
// Example 3:
//
// Input: word1 = "cabbba", word2 = "abbccc"
// Output: true
// Explanation: You can attain word2 from word1 in 3 operations.
// Apply Operation 1: "cabbba" -> "caabbb"
// Apply Operation 2: "caabbb" -> "baaccc"
// Apply Operation 2: "baaccc" -> "abbccc"
//
// Constraints:
//
// - 1 <= word1.length, word2.length <= 105
// - word1 and word2 contain only lowercase English letters.

package com.kienroro.leetcode.editor.en;

import java.text.Collator;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class DetermineIfTwoStringsAreClose {
    public static void main(String[] args) {
        DetermineIfTwoStringsAreClose outer = new DetermineIfTwoStringsAreClose();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        String word1Case1 = "abc";
        String word2Case1 = "bca";
        boolean actual1 = solution.closeStrings(word1Case1, word2Case1);
        boolean expected1 = true;
        boolean pass1 = actual1 == expected1;
        total++;
        if (pass1)
            passed++;
        System.out.println("=== CASE 1 ===");
        System.out.println("Input:");
        System.out.println("  word1=\"" + word1Case1 + "\", word2=\"" + word2Case1 + "\"");
        System.out.println("Actual:");
        System.out.println("  " + actual1);
        System.out.println("Expected:");
        System.out.println("  " + expected1);
        System.out.println("Pass:");
        System.out.println("  " + pass1);

        String word1Case2 = "a";
        String word2Case2 = "aa";
        boolean actual2 = solution.closeStrings(word1Case2, word2Case2);
        boolean expected2 = false;
        boolean pass2 = actual2 == expected2;
        total++;
        if (pass2)
            passed++;
        System.out.println("=== CASE 2 ===");
        System.out.println("Input:");
        System.out.println("  word1=\"" + word1Case2 + "\", word2=\"" + word2Case2 + "\"");
        System.out.println("Actual:");
        System.out.println("  " + actual2);
        System.out.println("Expected:");
        System.out.println("  " + expected2);
        System.out.println("Pass:");
        System.out.println("  " + pass2);

        String word1Case3 = "cabbba";
        String word2Case3 = "abbccc";
        boolean actual3 = solution.closeStrings(word1Case3, word2Case3);
        boolean expected3 = true;
        boolean pass3 = actual3 == expected3;
        total++;
        if (pass3)
            passed++;
        System.out.println("=== CASE 3 ===");
        System.out.println("Input:");
        System.out.println("  word1=\"" + word1Case3 + "\", word2=\"" + word2Case3 + "\"");
        System.out.println("Actual:");
        System.out.println("  " + actual3);
        System.out.println("Expected:");
        System.out.println("  " + expected3);
        System.out.println("Pass:");
        System.out.println("  " + pass3);

        String word1Case4 = "cabbba";
        String word2Case4 = "aabbss";
        boolean actual4 = solution.closeStrings(word1Case4, word2Case4);
        boolean expected4 = false;
        boolean pass4 = actual4 == expected4;
        total++;
        if (pass4)
            passed++;
        System.out.println("=== CASE 4 ===");
        System.out.println("Input:");
        System.out.println("  word1=\"" + word1Case4 + "\", word2=\"" + word2Case4 + "\"");
        System.out.println("Actual:");
        System.out.println("  " + actual4);
        System.out.println("Expected:");
        System.out.println("  " + expected4);
        System.out.println("Pass:");
        System.out.println("  " + pass4);

        String word1Case5 = "abbzzca";
        String word2Case5 = "babzzcz";
        boolean actual5 = solution.closeStrings(word1Case5, word2Case5);
        boolean expected5 = false;
        boolean pass5 = actual5 == expected5;
        total++;
        if (pass5)
            passed++;
        System.out.println("=== CASE 5 ===");
        System.out.println("Input:");
        System.out.println("  word1=\"" + word1Case5 + "\", word2=\"" + word2Case5 + "\"");
        System.out.println("Actual:");
        System.out.println("  " + actual5);
        System.out.println("Expected:");
        System.out.println("  " + expected5);
        System.out.println("Pass:");
        System.out.println("  " + pass5);

        String word1Case6 = "uau";
        String word2Case6 = "ssx";
        boolean actual6 = solution.closeStrings(word1Case6, word2Case6);
        boolean expected6 = false;
        boolean pass6 = actual6 == expected6;
        total++;
        if (pass6)
            passed++;
        System.out.println("=== CASE 6 ===");
        System.out.println("Input:");
        System.out.println("  word1=\"" + word1Case6 + "\", word2=\"" + word2Case6 + "\"");
        System.out.println("Actual:");
        System.out.println("  " + actual6);
        System.out.println("Expected:");
        System.out.println("  " + expected6);
        System.out.println("Pass:");
        System.out.println("  " + pass6);

        String word1Case7 = "aaabbbbccddeeeeefffff";
        String word2Case7 = "aaaaabbbbbccccdddeeff";
        boolean actual7 = solution.closeStrings(word1Case7, word2Case7);
        boolean expected7 = true;
        boolean pass7 = actual7 == expected7;
        total++;
        if (pass7)
            passed++;
        System.out.println("=== CASE 7 ===");
        System.out.println("Input:");
        System.out.println("  word1=\"" + word1Case7 + "\", word2=\"" + word2Case7 + "\"");
        System.out.println("Actual:");
        System.out.println("  " + actual7);
        System.out.println("Expected:");
        System.out.println("  " + expected7);
        System.out.println("Pass:");
        System.out.println("  " + pass7);

        String word1Case8 = "abc";
        String word2Case8 = "abcd";
        boolean actual8 = solution.closeStrings(word1Case8, word2Case8);
        boolean expected8 = false;
        boolean pass8 = actual8 == expected8;
        total++;
        if (pass8)
            passed++;
        System.out.println("=== CASE 8 ===");
        System.out.println("Input:");
        System.out.println("  word1=\"" + word1Case8 + "\", word2=\"" + word2Case8 + "\"");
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
        public boolean closeStrings(String word1, String word2) {
            if (word1.length() != word2.length()) {
                return false;
            }
            Map<Character, Integer> countChar2 = new HashMap<>();
            for (char c : word2.toCharArray()) {
                countChar2.put(c, countChar2.getOrDefault(c, 0) + 1);
            }
            Map<Character, Integer> countChar1 = new HashMap<>();
            for (char c : word1.toCharArray()) {
                if (!countChar2.containsKey(c)) {
                    return false;
                }
                countChar1.put(c, countChar1.getOrDefault(c, 0) + 1);
            }
            if (countChar1.values().stream().collect(Collectors.toSet()).size() != countChar2.values().stream()
                    .collect(Collectors.toSet()).size()) {
                return false;
            }
            return countChar1.values().stream().sorted().collect(Collectors.toList())
                    .equals(countChar2.values().stream().sorted().collect(Collectors.toList()));

        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
