// In English, we have a concept called root, which can be followed by some other word to form another longer word - let's call this word derivative. For example, when the root "help" is followed by the word "ful", we can form a derivative "helpful".
//
// Given a dictionary consisting of many roots and a sentence consisting of words separated by spaces, replace all the derivatives in the sentence with the root forming it. If a derivative can be replaced by more than one root, replace it with the root that has the shortest length.
//
// Return the sentence after the replacement.
//
// Example 1:
//
// Input: dictionary = ["cat","bat","rat"], sentence = "the cattle was rattled by the battery"
// Output: "the cat was rat by the bat"
//
// Example 2:
//
// Input: dictionary = ["a","b","c"], sentence = "aadsfasf absbs bbab cadsfafs"
// Output: "a a b c"
//
// Constraints:
//
// - 1 <= dictionary.length <= 1000
// - 1 <= dictionary[i].length <= 100
// - dictionary[i] consists of only lower-case letters.
// - 1 <= sentence.length <= 106
// - sentence consists of only lower-case letters and spaces.
// - The number of words in sentence is in the range [1, 1000]
// - The length of each word in sentence is in the range [1, 1000]
// - Every two consecutive words in sentence will be separated by exactly one space.
// - sentence does not have leading or trailing spaces.

package com.kienroro.leetcode.editor.en;

import java.util.List;

public class ReplaceWords {
    public static void main(String[] args) {
        ReplaceWords outer = new ReplaceWords();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        List<String> dictionary1 = java.util.Arrays.asList("cat", "bat", "rat");
        String sentence1 = "the cattle was rattled by the battery";
        String actual1 = solution.replaceWords(dictionary1, sentence1);
        String expected1 = "the cat was rat by the bat";
        boolean pass1 = java.util.Objects.equals(actual1, expected1);
        total++;
        if (pass1)
            passed++;
        System.out.println("=== CASE 1 ===");
        System.out.println("Input:");
        System.out.println("  dictionary=" + dictionary1);
        System.out.println("  sentence=\"" + sentence1 + "\"");
        System.out.println("Actual:");
        System.out.println("  \"" + actual1 + "\"");
        System.out.println("Expected:");
        System.out.println("  \"" + expected1 + "\"");
        System.out.println("Pass:");
        System.out.println("  " + pass1);

        List<String> dictionary2 = java.util.Arrays.asList("a", "b", "c");
        String sentence2 = "aadsfasf absbs bbab cadsfafs";
        String actual2 = solution.replaceWords(dictionary2, sentence2);
        String expected2 = "a a b c";
        boolean pass2 = java.util.Objects.equals(actual2, expected2);
        total++;
        if (pass2)
            passed++;
        System.out.println("=== CASE 2 ===");
        System.out.println("Input:");
        System.out.println("  dictionary=" + dictionary2);
        System.out.println("  sentence=\"" + sentence2 + "\"");
        System.out.println("Actual:");
        System.out.println("  \"" + actual2 + "\"");
        System.out.println("Expected:");
        System.out.println("  \"" + expected2 + "\"");
        System.out.println("Pass:");
        System.out.println("  " + pass2);

        List<String> dictionary3 = java.util.Arrays.asList("a", "aa", "aaa");
        String sentence3 = "aaaa a aa aaa bbb";
        String actual3 = solution.replaceWords(dictionary3, sentence3);
        String expected3 = "a a a a bbb";
        boolean pass3 = java.util.Objects.equals(actual3, expected3);
        total++;
        if (pass3)
            passed++;
        System.out.println("=== CASE 3 ===");
        System.out.println("Input:");
        System.out.println("  dictionary=" + dictionary3);
        System.out.println("  sentence=\"" + sentence3 + "\"");
        System.out.println("Actual:");
        System.out.println("  \"" + actual3 + "\"");
        System.out.println("Expected:");
        System.out.println("  \"" + expected3 + "\"");
        System.out.println("Pass:");
        System.out.println("  " + pass3);

        List<String> dictionary4 = java.util.Arrays.asList("catt", "cat", "bat", "rat");
        String sentence4 = "the cattle was rattled by the battery";
        String actual4 = solution.replaceWords(dictionary4, sentence4);
        String expected4 = "the cat was rat by the bat";
        boolean pass4 = java.util.Objects.equals(actual4, expected4);
        total++;
        if (pass4)
            passed++;
        System.out.println("=== CASE 4 ===");
        System.out.println("Input:");
        System.out.println("  dictionary=" + dictionary4);
        System.out.println("  sentence=\"" + sentence4 + "\"");
        System.out.println("Actual:");
        System.out.println("  \"" + actual4 + "\"");
        System.out.println("Expected:");
        System.out.println("  \"" + expected4 + "\"");
        System.out.println("Pass:");
        System.out.println("  " + pass4);

        List<String> dictionary5 = java.util.Arrays.asList("blue", "green", "red");
        String sentence5 = "red bluegreen blue yellowgreen";
        String actual5 = solution.replaceWords(dictionary5, sentence5);
        String expected5 = "red blue blue yellowgreen";
        boolean pass5 = java.util.Objects.equals(actual5, expected5);
        total++;
        if (pass5)
            passed++;
        System.out.println("=== CASE 5 ===");
        System.out.println("Input:");
        System.out.println("  dictionary=" + dictionary5);
        System.out.println("  sentence=\"" + sentence5 + "\"");
        System.out.println("Actual:");
        System.out.println("  \"" + actual5 + "\"");
        System.out.println("Expected:");
        System.out.println("  \"" + expected5 + "\"");
        System.out.println("Pass:");
        System.out.println("  " + pass5);

        System.out.println("SUMMARY -> passed: " + passed + "/" + total + ", failed: " + (total - passed));
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        class TrieNode {
            TrieNode[] children = new TrieNode[26];
            boolean isEndOfWord = false;
        }

        private TrieNode root;

        public void insert(String word) {
            TrieNode curr = this.root;
            for (char c : word.toCharArray()) {
                int index = c - 'a';
                if (curr.children[index] == null) {
                    curr.children[index] = new TrieNode();
                }
                curr = curr.children[index];
            }
            curr.isEndOfWord = true;
        }

        public String replaceWord(String word) {
            StringBuilder replaceBuilder = new StringBuilder();
            TrieNode curr = this.root;
            for (char c : word.toCharArray()) {
                int index = c - 'a';
                replaceBuilder.append(c);
                if (curr.children[index] == null) {
                    break;
                }
                if (curr.children[index].isEndOfWord) {
                    return replaceBuilder.toString();
                }
                curr = curr.children[index];
            }
            return word;
        }

        public String replaceWords(List<String> dictionary, String sentence) {
            this.root = new TrieNode();
            for (String word : dictionary) {
                insert(word);
            }

            String[] words = sentence.split(" ");
            for (int i = 0; i < words.length; i++) {
                words[i] = replaceWord(words[i]);
            }
            return String.join(" ", words);

        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
