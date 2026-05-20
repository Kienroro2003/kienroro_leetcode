// Design a map that allows you to do the following:
//
// - Maps a string key to a given value.
// - Returns the sum of the values that have a key with a prefix equal to a given string.
//
// Implement the MapSum class:
//
// - MapSum() Initializes the MapSum object.
// - void insert(String key, int val) Inserts the key-val pair into the map. If the key already existed, the original key-value pair will be overridden to the new one.
// - int sum(string prefix) Returns the sum of all the pairs' value whose key starts with the prefix.
//
// Example 1:
//
// Input
// ["MapSum", "insert", "sum", "insert", "sum"]
// [[], ["apple", 3], ["ap"], ["app", 2], ["ap"]]
// Output
// [null, null, 3, null, 5]
//
// Explanation
// MapSum mapSum = new MapSum();
// mapSum.insert("apple", 3);
// mapSum.sum("ap");           // return 3 (apple = 3)
// mapSum.insert("app", 2);
// mapSum.sum("ap");           // return 5 (apple + app = 3 + 2 = 5)
//
// Constraints:
//
// - 1 <= key.length, prefix.length <= 50
// - key and prefix consist of only lowercase English letters.
// - 1 <= val <= 1000
// - At most 50 calls will be made to insert and sum.

package com.kienroro.leetcode.editor.en;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MapSumPairs {
    public static void main(String[] args) {
        MapSumPairs outer = new MapSumPairs();
        int passed = 0;
        int total = 0;

        MapSum mapSum1 = outer.new MapSum();
        mapSum1.insert("apple", 3);
        int case1FirstSum = mapSum1.sum("ap");
        mapSum1.insert("app", 2);
        int case1SecondSum = mapSum1.sum("ap");
        int[] actual1 = { case1FirstSum, case1SecondSum };
        int[] expected1 = { 3, 5 };
        boolean pass1 = java.util.Arrays.equals(actual1, expected1);
        total++;
        if (pass1)
            passed++;
        System.out.println("=== CASE 1 ===");
        System.out.println("Input:");
        System.out.println("  operations=[MapSum, insert, sum, insert, sum]");
        System.out.println("  values=[[], [apple, 3], [ap], [app, 2], [ap]]");
        System.out.println("Actual:");
        System.out.println("  queryOutputs=" + java.util.Arrays.toString(actual1));
        System.out.println("Expected:");
        System.out.println("  queryOutputs=" + java.util.Arrays.toString(expected1));
        System.out.println("Pass:");
        System.out.println("  " + pass1);

        MapSum mapSum2 = outer.new MapSum();
        mapSum2.insert("apple", 3);
        mapSum2.insert("apple", 2);
        int[] actual2 = {
                mapSum2.sum("apple"),
                mapSum2.sum("app"),
                mapSum2.sum("ap")
        };
        int[] expected2 = { 2, 2, 2 };
        boolean pass2 = java.util.Arrays.equals(actual2, expected2);
        total++;
        if (pass2)
            passed++;
        System.out.println("=== CASE 2 ===");
        System.out.println("Input:");
        System.out.println("  operations=[MapSum, insert, insert, sum, sum, sum]");
        System.out.println("  values=[[], [apple, 3], [apple, 2], [apple], [app], [ap]]");
        System.out.println("Actual:");
        System.out.println("  queryOutputs=" + java.util.Arrays.toString(actual2));
        System.out.println("Expected:");
        System.out.println("  queryOutputs=" + java.util.Arrays.toString(expected2));
        System.out.println("Pass:");
        System.out.println("  " + pass2);

        MapSum mapSum3 = outer.new MapSum();
        mapSum3.insert("app", 2);
        mapSum3.insert("apple", 3);
        mapSum3.insert("apricot", 4);
        mapSum3.insert("banana", 5);
        int[] actual3 = {
                mapSum3.sum("ap"),
                mapSum3.sum("app"),
                mapSum3.sum("apr"),
                mapSum3.sum("b"),
                mapSum3.sum("c")
        };
        int[] expected3 = { 9, 5, 4, 5, 0 };
        boolean pass3 = java.util.Arrays.equals(actual3, expected3);
        total++;
        if (pass3)
            passed++;
        System.out.println("=== CASE 3 ===");
        System.out.println("Input:");
        System.out.println("  operations=[MapSum, insert, insert, insert, insert, sum, sum, sum, sum, sum]");
        System.out.println(
                "  values=[[], [app, 2], [apple, 3], [apricot, 4], [banana, 5], [ap], [app], [apr], [b], [c]]");
        System.out.println("Actual:");
        System.out.println("  queryOutputs=" + java.util.Arrays.toString(actual3));
        System.out.println("Expected:");
        System.out.println("  queryOutputs=" + java.util.Arrays.toString(expected3));
        System.out.println("Pass:");
        System.out.println("  " + pass3);

        MapSum mapSum4 = outer.new MapSum();
        mapSum4.insert("car", 7);
        mapSum4.insert("cart", 8);
        mapSum4.insert("carbon", 9);
        int case4BeforeOverride = mapSum4.sum("car");
        mapSum4.insert("car", 1);
        int case4AfterOverride = mapSum4.sum("car");
        int case4ExactCarAfterOverride = mapSum4.sum("carb");
        int[] actual4 = { case4BeforeOverride, case4AfterOverride, case4ExactCarAfterOverride };
        int[] expected4 = { 24, 18, 9 };
        boolean pass4 = java.util.Arrays.equals(actual4, expected4);
        total++;
        if (pass4)
            passed++;
        System.out.println("=== CASE 4 ===");
        System.out.println("Input:");
        System.out.println("  operations=[MapSum, insert, insert, insert, sum, insert, sum, sum]");
        System.out.println("  values=[[], [car, 7], [cart, 8], [carbon, 9], [car], [car, 1], [car], [carb]]");
        System.out.println("Actual:");
        System.out.println("  queryOutputs=" + java.util.Arrays.toString(actual4));
        System.out.println("Expected:");
        System.out.println("  queryOutputs=" + java.util.Arrays.toString(expected4));
        System.out.println("Pass:");
        System.out.println("  " + pass4);

        MapSum mapSum5 = outer.new MapSum();
        mapSum5.insert("a", 1);
        mapSum5.insert("aa", 2);
        mapSum5.insert("aaa", 3);
        mapSum5.insert("b", 4);
        int[] actual5 = {
                mapSum5.sum("a"),
                mapSum5.sum("aa"),
                mapSum5.sum("aaa"),
                mapSum5.sum("aaaa"),
                mapSum5.sum("b")
        };
        int[] expected5 = { 6, 5, 3, 0, 4 };
        boolean pass5 = java.util.Arrays.equals(actual5, expected5);
        total++;
        if (pass5)
            passed++;
        System.out.println("=== CASE 5 ===");
        System.out.println("Input:");
        System.out.println("  operations=[MapSum, insert, insert, insert, insert, sum, sum, sum, sum, sum]");
        System.out.println("  values=[[], [a, 1], [aa, 2], [aaa, 3], [b, 4], [a], [aa], [aaa], [aaaa], [b]]");
        System.out.println("Actual:");
        System.out.println("  queryOutputs=" + java.util.Arrays.toString(actual5));
        System.out.println("Expected:");
        System.out.println("  queryOutputs=" + java.util.Arrays.toString(expected5));
        System.out.println("Pass:");
        System.out.println("  " + pass5);

        System.out.println("SUMMARY -> passed: " + passed + "/" + total + ", failed: " + (total - passed));
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class MapSum {
        private Map<String, Integer> map;
        private TrieNode root;

        class TrieNode {
            TrieNode[] children = new TrieNode[26];
            boolean isWord;
            int prefixCount;
        }

        public MapSum() {
            map = new HashMap<>();
            this.root = new TrieNode();
        }

        public void insert(String key, int val) {
            map.put(key, val);
            TrieNode curr = this.root;
            for (char c : key.toCharArray()) {
                int index = c - 'a';
                if (curr.children[index] == null) {
                    curr.children[index] = new TrieNode();
                }
                curr = curr.children[index];
            }
            curr.isWord = true;
        }

        private List<String> getAllWordsFromPrefix(String prefix) {
            TrieNode curr = this.root;
            List<String> result = new ArrayList<>();
            StringBuilder word = new StringBuilder();
            for (char c : prefix.toCharArray()) {
                int index = c - 'a';
                if (curr.children[index] == null) {
                    return null;
                }
                curr = curr.children[index];
                word.append(c);
            }
            getAllWordsFromPrefix(curr, word, result);
            return result;
        }

        private void getAllWordsFromPrefix(TrieNode curr, StringBuilder word, List<String> result) {
            if (curr == null) {
                return;
            }
            if (curr.isWord) {
                result.add(word.toString());
            }

            for (int i = 0; i < 26; i++) {
                getAllWordsFromPrefix(curr.children[i], word.append((char) ('a' + i)), result);
                word.deleteCharAt(word.length() - 1);
            }

        }

        public int sum(String prefix) {
            int ans = 0;
            List<String> words = getAllWordsFromPrefix(prefix);
            if (words == null) {
                return 0;
            }
            for (String word : words) {
                ans += map.get(word);
            }
            return ans;
        }
    }

    /**
     * Your MapSum object will be instantiated and called as such:
     * MapSum obj = new MapSum();
     * obj.insert(key,val);
     * int param_2 = obj.sum(prefix);
     */
    // leetcode submit region end(Prohibit modification and deletion)
}
