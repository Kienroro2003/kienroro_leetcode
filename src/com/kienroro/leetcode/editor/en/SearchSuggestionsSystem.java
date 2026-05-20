// You are given an array of strings products and a string searchWord.
//
// Design a system that suggests at most three product names from products after each character of searchWord is typed. Suggested products should have common prefix with searchWord. If there are more than three products with a common prefix return the three lexicographically minimums products.
//
// Return a list of lists of the suggested products after each character ofsearchWordis typed.
//
// Example 1:
//
// Input: products = ["mobile","mouse","moneypot","monitor","mousepad"], searchWord = "mouse"
// Output: [["mobile","moneypot","monitor"],["mobile","moneypot","monitor"],["mouse","mousepad"],["mouse","mousepad"],["mouse","mousepad"]]
// Explanation: products sorted lexicographically = ["mobile","moneypot","monitor","mouse","mousepad"].
// After typing m and mo all products match and we show user ["mobile","moneypot","monitor"].
// After typing mou, mous and mouse the system suggests ["mouse","mousepad"].
//
// Example 2:
//
// Input: products = ["havana"], searchWord = "havana"
// Output: [["havana"],["havana"],["havana"],["havana"],["havana"],["havana"]]
// Explanation: The only word "havana" will be always suggested while typing the search word.
//
// Constraints:
//
// - 1 <= products.length <= 1000
// - 1 <= products[i].length <= 3000
// - 1 <= sum(products[i].length) <= 2 * 104
// - All the strings of products are unique.
// - products[i] consists of lowercase English letters.
// - 1 <= searchWord.length <= 1000
// - searchWord consists of lowercase English letters.

package com.kienroro.leetcode.editor.en;

import java.util.ArrayList;
import java.util.List;

public class SearchSuggestionsSystem {
    public static void main(String[] args) {
        SearchSuggestionsSystem outer = new SearchSuggestionsSystem();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        String[] products1 = { "mobile", "mouse", "moneypot", "monitor", "mousepad" };
        String searchWord1 = "mouse";
        List<List<String>> actual1 = solution.suggestedProducts(products1, searchWord1);
        List<List<String>> expected1 = java.util.Arrays.asList(
                java.util.Arrays.asList("mobile", "moneypot", "monitor"),
                java.util.Arrays.asList("mobile", "moneypot", "monitor"),
                java.util.Arrays.asList("mouse", "mousepad"),
                java.util.Arrays.asList("mouse", "mousepad"),
                java.util.Arrays.asList("mouse", "mousepad"));
        boolean pass1 = java.util.Objects.equals(actual1, expected1);
        total++;
        if (pass1)
            passed++;
        System.out.println("=== CASE 1 ===");
        System.out.println("Input:");
        System.out.println("  products=" + java.util.Arrays.toString(products1));
        System.out.println("  searchWord=\"" + searchWord1 + "\"");
        System.out.println("Actual:");
        System.out.println("  " + actual1);
        System.out.println("Expected:");
        System.out.println("  " + expected1);
        System.out.println("Pass:");
        System.out.println("  " + pass1);

        String[] products2 = { "havana" };
        String searchWord2 = "havana";
        List<List<String>> actual2 = solution.suggestedProducts(products2, searchWord2);
        List<List<String>> expected2 = java.util.Arrays.asList(
                java.util.Arrays.asList("havana"),
                java.util.Arrays.asList("havana"),
                java.util.Arrays.asList("havana"),
                java.util.Arrays.asList("havana"),
                java.util.Arrays.asList("havana"),
                java.util.Arrays.asList("havana"));
        boolean pass2 = java.util.Objects.equals(actual2, expected2);
        total++;
        if (pass2)
            passed++;
        System.out.println("=== CASE 2 ===");
        System.out.println("Input:");
        System.out.println("  products=" + java.util.Arrays.toString(products2));
        System.out.println("  searchWord=\"" + searchWord2 + "\"");
        System.out.println("Actual:");
        System.out.println("  " + actual2);
        System.out.println("Expected:");
        System.out.println("  " + expected2);
        System.out.println("Pass:");
        System.out.println("  " + pass2);

        String[] products3 = { "bags", "baggage", "banner", "box", "cloths" };
        String searchWord3 = "bags";
        List<List<String>> actual3 = solution.suggestedProducts(products3, searchWord3);
        List<List<String>> expected3 = java.util.Arrays.asList(
                java.util.Arrays.asList("baggage", "bags", "banner"),
                java.util.Arrays.asList("baggage", "bags", "banner"),
                java.util.Arrays.asList("baggage", "bags"),
                java.util.Arrays.asList("bags"));
        boolean pass3 = java.util.Objects.equals(actual3, expected3);
        total++;
        if (pass3)
            passed++;
        System.out.println("=== CASE 3 ===");
        System.out.println("Input:");
        System.out.println("  products=" + java.util.Arrays.toString(products3));
        System.out.println("  searchWord=\"" + searchWord3 + "\"");
        System.out.println("Actual:");
        System.out.println("  " + actual3);
        System.out.println("Expected:");
        System.out.println("  " + expected3);
        System.out.println("Pass:");
        System.out.println("  " + pass3);

        String[] products4 = { "apple", "app", "apricot" };
        String searchWord4 = "az";
        List<List<String>> actual4 = solution.suggestedProducts(products4, searchWord4);
        List<List<String>> expected4 = java.util.Arrays.asList(
                java.util.Arrays.asList("app", "apple", "apricot"),
                java.util.Arrays.asList());
        boolean pass4 = java.util.Objects.equals(actual4, expected4);
        total++;
        if (pass4)
            passed++;
        System.out.println("=== CASE 4 ===");
        System.out.println("Input:");
        System.out.println("  products=" + java.util.Arrays.toString(products4));
        System.out.println("  searchWord=\"" + searchWord4 + "\"");
        System.out.println("Actual:");
        System.out.println("  " + actual4);
        System.out.println("Expected:");
        System.out.println("  " + expected4);
        System.out.println("Pass:");
        System.out.println("  " + pass4);

        String[] products5 = { "aaa", "aa", "aaaa", "aab", "aac" };
        String searchWord5 = "aa";
        List<List<String>> actual5 = solution.suggestedProducts(products5, searchWord5);
        List<List<String>> expected5 = java.util.Arrays.asList(
                java.util.Arrays.asList("aa", "aaa", "aaaa"),
                java.util.Arrays.asList("aa", "aaa", "aaaa"));
        boolean pass5 = java.util.Objects.equals(actual5, expected5);
        total++;
        if (pass5)
            passed++;
        System.out.println("=== CASE 5 ===");
        System.out.println("Input:");
        System.out.println("  products=" + java.util.Arrays.toString(products5));
        System.out.println("  searchWord=\"" + searchWord5 + "\"");
        System.out.println("Actual:");
        System.out.println("  " + actual5);
        System.out.println("Expected:");
        System.out.println("  " + expected5);
        System.out.println("Pass:");
        System.out.println("  " + pass5);

        System.out.println("SUMMARY -> passed: " + passed + "/" + total + ", failed: " + (total - passed));
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        class TrieNode {
            TrieNode[] children = new TrieNode[26];
            boolean isEndOfWord;
        }

        private TrieNode root;

        public void insert(String word) {
            TrieNode node = root;
            for (char c : word.toCharArray()) {
                int index = c - 'a';
                if (node.children[index] == null) {
                    node.children[index] = new TrieNode();
                }
                node = node.children[index];
            }
            node.isEndOfWord = true;
        }

        private List<String> getAllWordsFromPrefix(String prefix) {
            TrieNode curr = this.root;
            List<String> result = new ArrayList<>();
            StringBuilder word = new StringBuilder();
            for (char c : prefix.toCharArray()) {
                int index = c - 'a';
                if (curr.children[index] == null) {
                    return new ArrayList<>();
                }
                curr = curr.children[index];
                word.append(c);
            }
            getAllWordsFromPrefix(curr, word, result);
            return result;
        }

        private void getAllWordsFromPrefix(TrieNode curr, StringBuilder word, List<String> result) {
            if (curr == null || result.size() == 3) {
                return;
            }
            if (curr.isEndOfWord) {
                result.add(word.toString());
            }

            for (int i = 0; i < 26; i++) {
                getAllWordsFromPrefix(curr.children[i], word.append((char) ('a' + i)), result);
                word.deleteCharAt(word.length() - 1);
            }

        }

        public List<List<String>> suggestedProducts(String[] products, String searchWord) {
            this.root = new TrieNode();
            List<List<String>> result = new ArrayList<>();
            StringBuilder prefixBuilder = new StringBuilder();
            for (String product : products) {
                insert(product);
            }
            for (char c : searchWord.toCharArray()) {
                prefixBuilder.append(c);
                List<String> suggestedWords = getAllWordsFromPrefix(prefixBuilder.toString());
                result.add(suggestedWords);
            }
            return result;

        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
