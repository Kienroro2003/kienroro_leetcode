// A trie (pronounced as "try") or prefix tree is a tree data structure used to
// efficiently store and retrieve keys in a dataset of strings.
//
// Implement the Trie class:
//
// - Trie() Initializes the trie object.
// - void insert(String word) Inserts the string word into the trie.
// - int countWordsEqualTo(String word) Returns the number of instances of the
//   string word in the trie.
// - int countWordsStartingWith(String prefix) Returns the number of strings in
//   the trie that have the string prefix as a prefix.
// - void erase(String word) Erases the string word from the trie.
//
// Example 1:
//
// Input
// ["Trie", "insert", "insert", "countWordsEqualTo", "countWordsStartingWith", "erase", "countWordsEqualTo", "countWordsStartingWith", "erase", "countWordsStartingWith"]
// [[], ["apple"], ["apple"], ["apple"], ["app"], ["apple"], ["apple"], ["app"], ["apple"], ["app"]]
// Output
// [null, null, null, 2, 2, null, 1, 1, null, 0]
//
// Explanation
// Trie trie = new Trie();
// trie.insert("apple");               // Inserts "apple".
// trie.insert("apple");               // Inserts another "apple".
// trie.countWordsEqualTo("apple");    // There are two instances of "apple".
// trie.countWordsStartingWith("app"); // There are two strings with prefix "app".
// trie.erase("apple");                // Erases one "apple".
// trie.countWordsEqualTo("apple");    // There is one instance of "apple".
// trie.countWordsStartingWith("app"); // There is one string with prefix "app".
// trie.erase("apple");                // Erases one "apple".
// trie.countWordsStartingWith("app"); // There are zero strings with prefix "app".
//
// Constraints:
//
// - 1 <= word.length, prefix.length <= 2000
// - word and prefix consist only of lowercase English letters.
// - At most 3 * 10^4 calls in total will be made to insert,
//   countWordsEqualTo, countWordsStartingWith, and erase.
// - It is guaranteed that for any function call to erase, the string word will
//   exist in the trie.

package com.kienroro.leetcode.editor.en;

public class ImplementTrieIiPrefixTree {
    public static void main(String[] args) {
        ImplementTrieIiPrefixTree outer = new ImplementTrieIiPrefixTree();
        Trie trie = outer.new Trie();

        int passed = 0;
        int total = 0;

        trie.insert("apple");
        trie.insert("apple");
        int case1EqualBeforeErase = trie.countWordsEqualTo("apple");
        int case1PrefixBeforeErase = trie.countWordsStartingWith("app");
        trie.erase("apple");
        int case1EqualAfterOneErase = trie.countWordsEqualTo("apple");
        int case1PrefixAfterOneErase = trie.countWordsStartingWith("app");
        trie.erase("apple");
        int case1PrefixAfterTwoErases = trie.countWordsStartingWith("app");
        int[] actual1 = {
                case1EqualBeforeErase,
                case1PrefixBeforeErase,
                case1EqualAfterOneErase,
                case1PrefixAfterOneErase,
                case1PrefixAfterTwoErases
        };
        int[] expected1 = { 2, 2, 1, 1, 0 };
        boolean pass1 = java.util.Arrays.equals(actual1, expected1);
        total++;
        if (pass1)
            passed++;
        System.out.println("=== CASE 1 ===");
        System.out.println("Input:");
        System.out.println(
                "  operations=[Trie, insert, insert, countWordsEqualTo, countWordsStartingWith, erase, countWordsEqualTo, countWordsStartingWith, erase, countWordsStartingWith]");
        System.out.println("  values=[[], [apple], [apple], [apple], [app], [apple], [apple], [app], [apple], [app]]");
        System.out.println("Actual:");
        System.out.println("  queryOutputs=" + java.util.Arrays.toString(actual1));
        System.out.println("Expected:");
        System.out.println("  queryOutputs=" + java.util.Arrays.toString(expected1));
        System.out.println("Pass:");
        System.out.println("  " + pass1);

        Trie trie2 = outer.new Trie();
        trie2.insert("app");
        trie2.insert("apple");
        trie2.insert("application");
        trie2.insert("app");
        int[] actual2 = {
                trie2.countWordsEqualTo("app"),
                trie2.countWordsEqualTo("apple"),
                trie2.countWordsStartingWith("app"),
                trie2.countWordsStartingWith("appl"),
                trie2.countWordsEqualTo("ap")
        };
        int[] expected2 = { 2, 1, 4, 2, 0 };
        boolean pass2 = java.util.Arrays.equals(actual2, expected2);
        total++;
        if (pass2)
            passed++;
        System.out.println("=== CASE 2 ===");
        System.out.println("Input:");
        System.out.println(
                "  operations=[Trie, insert, insert, insert, insert, countWordsEqualTo, countWordsEqualTo, countWordsStartingWith, countWordsStartingWith, countWordsEqualTo]");
        System.out.println("  values=[[], [app], [apple], [application], [app], [app], [apple], [app], [appl], [ap]]");
        System.out.println("Actual:");
        System.out.println("  queryOutputs=" + java.util.Arrays.toString(actual2));
        System.out.println("Expected:");
        System.out.println("  queryOutputs=" + java.util.Arrays.toString(expected2));
        System.out.println("Pass:");
        System.out.println("  " + pass2);

        Trie trie3 = outer.new Trie();
        trie3.insert("bat");
        trie3.insert("batch");
        trie3.insert("bath");
        trie3.insert("bat");
        trie3.erase("bat");
        int case3EqualBatAfterOneErase = trie3.countWordsEqualTo("bat");
        int case3PrefixBatAfterOneErase = trie3.countWordsStartingWith("bat");
        trie3.erase("batch");
        int case3EqualBatchAfterErase = trie3.countWordsEqualTo("batch");
        int case3PrefixBatAfterBatchErase = trie3.countWordsStartingWith("bat");
        int case3PrefixBathAfterBatchErase = trie3.countWordsStartingWith("bath");
        int[] actual3 = {
                case3EqualBatAfterOneErase,
                case3PrefixBatAfterOneErase,
                case3EqualBatchAfterErase,
                case3PrefixBatAfterBatchErase,
                case3PrefixBathAfterBatchErase
        };
        int[] expected3 = { 1, 3, 0, 2, 1 };
        boolean pass3 = java.util.Arrays.equals(actual3, expected3);
        total++;
        if (pass3)
            passed++;
        System.out.println("=== CASE 3 ===");
        System.out.println("Input:");
        System.out.println(
                "  operations=[Trie, insert, insert, insert, insert, erase, countWordsEqualTo, countWordsStartingWith, erase, countWordsEqualTo, countWordsStartingWith, countWordsStartingWith]");
        System.out.println(
                "  values=[[], [bat], [batch], [bath], [bat], [bat], [bat], [bat], [batch], [batch], [bat], [bath]]");
        System.out.println("Actual:");
        System.out.println("  queryOutputs=" + java.util.Arrays.toString(actual3));
        System.out.println("Expected:");
        System.out.println("  queryOutputs=" + java.util.Arrays.toString(expected3));
        System.out.println("Pass:");
        System.out.println("  " + pass3);

        Trie trie4 = outer.new Trie();
        trie4.insert("zebra");
        trie4.insert("zero");
        int[] actual4 = {
                trie4.countWordsEqualTo("ze"),
                trie4.countWordsStartingWith("ze"),
                trie4.countWordsStartingWith("zebras"),
                trie4.countWordsEqualTo("zero")
        };
        int[] expected4 = { 0, 2, 0, 1 };
        boolean pass4 = java.util.Arrays.equals(actual4, expected4);
        total++;
        if (pass4)
            passed++;
        System.out.println("=== CASE 4 ===");
        System.out.println("Input:");
        System.out.println(
                "  operations=[Trie, insert, insert, countWordsEqualTo, countWordsStartingWith, countWordsStartingWith, countWordsEqualTo]");
        System.out.println("  values=[[], [zebra], [zero], [ze], [ze], [zebras], [zero]]");
        System.out.println("Actual:");
        System.out.println("  queryOutputs=" + java.util.Arrays.toString(actual4));
        System.out.println("Expected:");
        System.out.println("  queryOutputs=" + java.util.Arrays.toString(expected4));
        System.out.println("Pass:");
        System.out.println("  " + pass4);

        Trie trie5 = outer.new Trie();
        trie5.insert("a");
        trie5.insert("a");
        trie5.insert("ab");
        trie5.insert("abc");
        trie5.insert("b");
        int case5PrefixABeforeErase = trie5.countWordsStartingWith("a");
        trie5.erase("a");
        int case5EqualAAfterOneErase = trie5.countWordsEqualTo("a");
        int case5PrefixAAfterOneErase = trie5.countWordsStartingWith("a");
        trie5.erase("abc");
        int case5PrefixAAfterAbcErase = trie5.countWordsStartingWith("a");
        int case5PrefixBAfterAbcErase = trie5.countWordsStartingWith("b");
        int[] actual5 = {
                case5PrefixABeforeErase,
                case5EqualAAfterOneErase,
                case5PrefixAAfterOneErase,
                case5PrefixAAfterAbcErase,
                case5PrefixBAfterAbcErase
        };
        int[] expected5 = { 4, 1, 3, 2, 1 };
        boolean pass5 = java.util.Arrays.equals(actual5, expected5);
        total++;
        if (pass5)
            passed++;
        System.out.println("=== CASE 5 ===");
        System.out.println("Input:");
        System.out.println(
                "  operations=[Trie, insert, insert, insert, insert, insert, countWordsStartingWith, erase, countWordsEqualTo, countWordsStartingWith, erase, countWordsStartingWith, countWordsStartingWith]");
        System.out.println("  values=[[], [a], [a], [ab], [abc], [b], [a], [a], [a], [a], [abc], [a], [b]]");
        System.out.println("Actual:");
        System.out.println("  queryOutputs=" + java.util.Arrays.toString(actual5));
        System.out.println("Expected:");
        System.out.println("  queryOutputs=" + java.util.Arrays.toString(expected5));
        System.out.println("Pass:");
        System.out.println("  " + pass5);

        System.out.println("SUMMARY -> passed: " + passed + "/" + total + ", failed: " + (total - passed));
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Trie {
        private static final int ALPHABET_SIZE = 26;
        private TrieNode root;

        class TrieNode {
            TrieNode[] children;
            int wordCount; // Number of words that end at this node.
            int prefixCount; // Number of words that have the prefix up to this node.

            public TrieNode() {
                this.children = new TrieNode[ALPHABET_SIZE];
                this.wordCount = 0;
                this.prefixCount = 0;
            }
        }

        public Trie() {
            this.root = new TrieNode();
        }

        public void insert(String word) {
            TrieNode node = this.root;
            for (char c : word.toCharArray()) {
                int index = c - 'a';
                if (node.children[index] == null) {
                    node.children[index] = new TrieNode();
                }
                node = node.children[index];
                node.prefixCount++;
            }
            node.wordCount++;
        }

        public int countWordsEqualTo(String word) {
            TrieNode curr = this.root;
            for (char c : word.toCharArray()) {
                if (curr.children[c - 'a'] == null) {
                    return 0;
                }
                curr = curr.children[c - 'a'];
            }
            return curr.wordCount;
        }

        public int countWordsStartingWith(String prefix) {
            TrieNode curr = this.root;
            for (char c : prefix.toCharArray()) {
                if (curr.children[c - 'a'] == null) {
                    return 0;
                }
                curr = curr.children[c - 'a'];
            }
            return curr.prefixCount;
        }

        public void erase(String word) {
            TrieNode curr = this.root;
            for (char c : word.toCharArray()) {
                if (curr.children[c - 'a'] == null) {
                    return;
                }
                curr = curr.children[c - 'a'];
                --curr.prefixCount;
            }
            --curr.wordCount;
        }
    }

    /**
     * Your Trie object will be instantiated and called as such:
     * Trie obj = new Trie();
     * obj.insert(word);
     * int param_2 = obj.countWordsEqualTo(word);
     * int param_3 = obj.countWordsStartingWith(prefix);
     * obj.erase(word);
     */
    // leetcode submit region end(Prohibit modification and deletion)
}
