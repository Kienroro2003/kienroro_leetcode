// You are given a string text and an array of strings words.
//
// Return all index pairs [i, j] such that text.substring(i, j + 1) is in words.
//
// The result should be sorted by start index first, then by end index.
//
// Example 1:
//
// Input: text = "thestoryofleetcodeandme", words = ["story","fleet","leetcode"]
// Output: [[3,7],[9,13],[10,17]]
//
// Example 2:
//
// Input: text = "ababa", words = ["aba","ab"]
// Output: [[0,1],[0,2],[2,3],[2,4]]
//
// Constraints:
//
// - 1 <= text.length <= 100
// - 1 <= words.length <= 20
// - 1 <= words[i].length <= 50
// - text and words[i] consist only of lowercase English letters.

package com.kienroro.leetcode.editor.en;

import java.util.ArrayList;
import java.util.List;

public class IndexPairsOfAString {
    public static void main(String[] args) {
        IndexPairsOfAString outer = new IndexPairsOfAString();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        String text1 = "thestoryofleetcodeandme";
        String[] words1 = { "story", "fleet", "leetcode" };
        int[][] actual1 = solution.indexPairs(text1, words1);
        int[][] expected1 = { { 3, 7 }, { 9, 13 }, { 10, 17 } };
        boolean pass1 = java.util.Arrays.deepEquals(actual1, expected1);
        total++;
        if (pass1)
            passed++;
        printCase(1, text1, words1, actual1, expected1, pass1);

        String text2 = "ababa";
        String[] words2 = { "aba", "ab" };
        int[][] actual2 = solution.indexPairs(text2, words2);
        int[][] expected2 = { { 0, 1 }, { 0, 2 }, { 2, 3 }, { 2, 4 } };
        boolean pass2 = java.util.Arrays.deepEquals(actual2, expected2);
        total++;
        if (pass2)
            passed++;
        printCase(2, text2, words2, actual2, expected2, pass2);

        String text3 = "aaaa";
        String[] words3 = { "a", "aa", "aaa" };
        int[][] actual3 = solution.indexPairs(text3, words3);
        int[][] expected3 = { { 0, 0 }, { 0, 1 }, { 0, 2 }, { 1, 1 }, { 1, 2 }, { 1, 3 }, { 2, 2 },
                { 2, 3 }, { 3, 3 } };
        boolean pass3 = java.util.Arrays.deepEquals(actual3, expected3);
        total++;
        if (pass3)
            passed++;
        printCase(3, text3, words3, actual3, expected3, pass3);

        String text4 = "abc";
        String[] words4 = { "d", "ef" };
        int[][] actual4 = solution.indexPairs(text4, words4);
        int[][] expected4 = {};
        boolean pass4 = java.util.Arrays.deepEquals(actual4, expected4);
        total++;
        if (pass4)
            passed++;
        printCase(4, text4, words4, actual4, expected4, pass4);

        String text5 = "aaa";
        String[] words5 = { "a", "a", "aa" };
        int[][] actual5 = solution.indexPairs(text5, words5);
        int[][] expected5 = { { 0, 0 }, { 0, 1 }, { 1, 1 }, { 1, 2 }, { 2, 2 } };
        boolean pass5 = java.util.Arrays.deepEquals(actual5, expected5);
        total++;
        if (pass5)
            passed++;
        printCase(5, text5, words5, actual5, expected5, pass5);

        System.out.println("SUMMARY -> passed: " + passed + "/" + total + ", failed: " + (total - passed));
    }

    private static void printCase(int caseNumber, String text, String[] words, int[][] actual, int[][] expected,
            boolean pass) {
        System.out.println("=== CASE " + caseNumber + " ===");
        System.out.println("Input:");
        System.out.println("  text=" + text);
        System.out.println("  words=" + java.util.Arrays.toString(words));
        System.out.println("Actual:");
        System.out.println("  " + java.util.Arrays.deepToString(actual));
        System.out.println("Expected:");
        System.out.println("  " + java.util.Arrays.deepToString(expected));
        System.out.println("Pass:");
        System.out.println("  " + pass);
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        class TrieNode {
            TrieNode[] children = new TrieNode[26];
            boolean isWord;
        }

        TrieNode root;

        private void insert(String word) {
            TrieNode curr = this.root;
            for (char c : word.toCharArray()) {
                if (curr.children[c - 'a'] == null) {
                    curr.children[c - 'a'] = new TrieNode();
                }
                curr = curr.children[c - 'a'];
            }
            curr.isWord = true;
        }

        public int[] find(String text, int i) {
            TrieNode curr = this.root;
            int j = i;
            int[] ans = new int[2];
            ans[0] = i;
            while (!curr.isWord && j < text.length()) {
                char c = text.charAt(j);
                if (curr.children[c - 'a'] == null) {
                    return null;
                }
                curr = curr.children[c - 'a'];
                j++;
            }
            ans[1] = j - 1;
            return ans;
        }

        public void dfs(TrieNode curr, String text, int left, int right, List<int[]> result) {
            if (right == text.length()) {
                return;
            }
            char c = text.charAt(right);

            if (curr.children[c - 'a'] == null) {
                return;
            }

            if (curr.children[c - 'a'].isWord) {
                result.add(new int[] { left, right });
            }
            dfs(curr.children[c - 'a'], text, left, right + 1, result);
        }

        public int[][] indexPairs(String text, String[] words) {
            this.root = new TrieNode();
            for (String word : words) {
                insert(word);
            }
            List<int[]> ans = new ArrayList<>();
            for (int i = 0; i < text.length(); i++) {
                // int[] subIndex = find(text, i);
                // if (subIndex == null) {
                // continue;
                // }
                // ans.add(subIndex);
                dfs(root, text, i, i, ans);
            }
            return ans.toArray(new int[ans.size()][]);
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
