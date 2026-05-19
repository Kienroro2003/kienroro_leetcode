// You are given a list of phone numbers. A phone list is consistent if no phone number
// is the prefix of another phone number in the list.
//
// Return true if the phone list is consistent, otherwise return false.
//
// Duplicate phone numbers are considered inconsistent because each duplicate is a prefix
// of the other duplicate.
//
// Example 1:
//
// Input: phoneNumbers = ["911","97625999","91125426"]
// Output: false
// Explanation: "911" is a prefix of "91125426".
//
// Example 2:
//
// Input: phoneNumbers = ["113","12340","123440","12345","98346"]
// Output: true
// Explanation: No phone number is a prefix of another phone number.
//
// Constraints:
//
// - 1 <= phoneNumbers.length <= 10^4
// - 1 <= phoneNumbers[i].length <= 20
// - phoneNumbers[i] consists only of digits '0' through '9'.

package com.kienroro.leetcode.editor.en;

public class PhoneNumberPrefix {
    public static void main(String[] args) {
        PhoneNumberPrefix outer = new PhoneNumberPrefix();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        String[] phoneNumbers1 = { "911", "97625999", "91125426" };
        boolean actual1 = solution.isConsistent(phoneNumbers1);
        boolean expected1 = false;
        boolean pass1 = actual1 == expected1;
        total++;
        if (pass1)
            passed++;
        printCase(1, phoneNumbers1, actual1, expected1, pass1);

        String[] phoneNumbers2 = { "113", "12340", "123440", "12345", "98346" };
        boolean actual2 = solution.isConsistent(phoneNumbers2);
        boolean expected2 = true;
        boolean pass2 = actual2 == expected2;
        total++;
        if (pass2)
            passed++;
        printCase(2, phoneNumbers2, actual2, expected2, pass2);

        String[] phoneNumbers3 = { "12", "123", "567" };
        boolean actual3 = solution.isConsistent(phoneNumbers3);
        boolean expected3 = false;
        boolean pass3 = actual3 == expected3;
        total++;
        if (pass3)
            passed++;
        printCase(3, phoneNumbers3, actual3, expected3, pass3);

        String[] phoneNumbers4 = { "001", "01", "10" };
        boolean actual4 = solution.isConsistent(phoneNumbers4);
        boolean expected4 = true;
        boolean pass4 = actual4 == expected4;
        total++;
        if (pass4)
            passed++;
        printCase(4, phoneNumbers4, actual4, expected4, pass4);

        String[] phoneNumbers5 = { "555", "555" };
        boolean actual5 = solution.isConsistent(phoneNumbers5);
        boolean expected5 = false;
        boolean pass5 = actual5 == expected5;
        total++;
        if (pass5)
            passed++;
        printCase(5, phoneNumbers5, actual5, expected5, pass5);

        String[] phoneNumbers6 = { "9" };
        boolean actual6 = solution.isConsistent(phoneNumbers6);
        boolean expected6 = true;
        boolean pass6 = actual6 == expected6;
        total++;
        if (pass6)
            passed++;
        printCase(6, phoneNumbers6, actual6, expected6, pass6);

        String[] phoneNumbers7 = { "9", "91" };
        boolean actual7 = solution.isConsistent(phoneNumbers7);
        boolean expected7 = false;
        boolean pass7 = actual7 == expected7;
        total++;
        if (pass7)
            passed++;
        printCase(7, phoneNumbers7, actual7, expected7, pass7);

        String[] phoneNumbers8 = { "123", "12" };
        boolean actual8 = solution.isConsistent(phoneNumbers8);
        boolean expected8 = false;
        boolean pass8 = actual8 == expected8;
        total++;
        if (pass8)
            passed++;
        printCase(8, phoneNumbers8, actual8, expected8, pass8);

        String[] phoneNumbers9 = { "5", "5" };
        boolean actual9 = solution.isConsistent(phoneNumbers9);
        boolean expected9 = false;
        boolean pass9 = actual9 == expected9;
        total++;
        if (pass9)
            passed++;
        printCase(9, phoneNumbers9, actual9, expected9, pass9);

        String[] phoneNumbers10 = { "001", "0010" };
        boolean actual10 = solution.isConsistent(phoneNumbers10);
        boolean expected10 = false;
        boolean pass10 = actual10 == expected10;
        total++;
        if (pass10)
            passed++;
        printCase(10, phoneNumbers10, actual10, expected10, pass10);

        String[] phoneNumbers11 = { "0010", "001" };
        boolean actual11 = solution.isConsistent(phoneNumbers11);
        boolean expected11 = false;
        boolean pass11 = actual11 == expected11;
        total++;
        if (pass11)
            passed++;
        printCase(11, phoneNumbers11, actual11, expected11, pass11);

        System.out.println("SUMMARY -> passed: " + passed + "/" + total + ", failed: " + (total - passed));
    }

    private static void printCase(int caseNumber, String[] phoneNumbers, boolean actual, boolean expected,
            boolean pass) {
        System.out.println("=== CASE " + caseNumber + " ===");
        System.out.println("Input:");
        System.out.println("  phoneNumbers=" + java.util.Arrays.toString(phoneNumbers));
        System.out.println("Actual:");
        System.out.println("  " + actual);
        System.out.println("Expected:");
        System.out.println("  " + expected);
        System.out.println("Pass:");
        System.out.println("  " + pass);
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {

        class TrieNode {
            TrieNode[] children = new TrieNode[10];
            boolean isEndOfNumber = false;
            int count = 0;
        }

        private static final int HIGHT_DIGIT = 5;

        TrieNode root;

        public void insert(String phoneNumber) {
            TrieNode curr = this.root;
            int n = phoneNumber.length();
            for (int i = 0; i < n; i++) {
                char c = phoneNumber.charAt(i);
                if (curr.children[c - '0'] == null) {
                    curr.children[c - '0'] = new TrieNode();
                }
                curr = curr.children[c - '0'];
                curr.count++;
            }
            curr.isEndOfNumber = true;
        }

        public String prefixPhone(String phoneNumber) {
            TrieNode curr = this.root;
            StringBuilder prefix = new StringBuilder();
            int n = phoneNumber.length();
            for (int i = 0; i < n; i++) {
                char c = phoneNumber.charAt(i);
                prefix.append(c);
                if (curr.children[c - '0'] == null) {
                    break;
                }
                if (curr.children[c - '0'].isEndOfNumber && curr.children[c - '0'].count >= 2) {
                    return prefix.toString();
                }
                curr = curr.children[c - '0'];
            }

            return "";
        }

        public boolean isConsistent(String[] phoneNumbers) {
            this.root = new TrieNode();
            for (var phoneNumber : phoneNumbers) {
                insert(phoneNumber);
            }
            for (var phoneNumber : phoneNumbers) {
                if (!prefixPhone(phoneNumber).isEmpty()) {
                    return false;
                }
            }
            return true;
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
