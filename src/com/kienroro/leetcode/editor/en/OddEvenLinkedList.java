// Given the head of a singly linked list, group all the nodes with odd indices together followed by the nodes with even indices, and return the reordered list.
//
// The first node is considered odd, and the second node is even, and so on.
//
// Note that the relative order inside both the even and odd groups should remain as it was in the input.
//
// You must solve the problem in O(1) extra space complexity and O(n) time complexity.
//
// Example 1:
//
// oddeven-linked-list.jpg
//
// Input: head = [1,2,3,4,5]
// Output: [1,3,5,2,4]
//
// Example 2:
//
// oddeven2-linked-list.jpg
//
// Input: head = [2,1,3,5,6,4,7]
// Output: [2,3,6,7,1,5,4]
//
// Constraints:
//
// - The number of nodes in the linked list is in the range [0, 104].
// - -106 <= Node.val <= 106

package com.kienroro.leetcode.editor.en;

public class OddEvenLinkedList {
    public static void main(String[] args) {
        OddEvenLinkedList outer = new OddEvenLinkedList();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        java.util.function.Function<int[], ListNode> buildList = values -> {
            if (values.length == 0) {
                return null;
            }

            ListNode head = outer.new ListNode(values[0]);
            ListNode tail = head;
            for (int i = 1; i < values.length; i++) {
                tail.next = outer.new ListNode(values[i]);
                tail = tail.next;
            }
            return head;
        };

        java.util.function.Function<ListNode, int[]> toArray = head -> {
            java.util.ArrayList<Integer> values = new java.util.ArrayList<>();
            ListNode current = head;
            while (current != null) {
                values.add(current.val);
                current = current.next;
            }
            return values.stream().mapToInt(Integer::intValue).toArray();
        };

        int[] input1 = { 1, 2, 3, 4, 5 };
        int[] expected1 = { 1, 3, 5, 2, 4 };
        String inputText1 = java.util.Arrays.toString(input1);
        int[] actual1 = toArray.apply(solution.oddEvenList(buildList.apply(input1)));
        boolean pass1 = java.util.Arrays.equals(actual1, expected1);
        total++;
        if (pass1)
            passed++;
        System.out.println("=== CASE 1 ===");
        System.out.println("Input:");
        System.out.println("  head=" + inputText1);
        System.out.println("Actual:");
        System.out.println("  " + java.util.Arrays.toString(actual1));
        System.out.println("Expected:");
        System.out.println("  " + java.util.Arrays.toString(expected1));
        System.out.println("Pass:");
        System.out.println("  " + pass1);

        int[] input2 = { 2, 1, 3, 5, 6, 4, 7 };
        int[] expected2 = { 2, 3, 6, 7, 1, 5, 4 };
        String inputText2 = java.util.Arrays.toString(input2);
        int[] actual2 = toArray.apply(solution.oddEvenList(buildList.apply(input2)));
        boolean pass2 = java.util.Arrays.equals(actual2, expected2);
        total++;
        if (pass2)
            passed++;
        System.out.println("=== CASE 2 ===");
        System.out.println("Input:");
        System.out.println("  head=" + inputText2);
        System.out.println("Actual:");
        System.out.println("  " + java.util.Arrays.toString(actual2));
        System.out.println("Expected:");
        System.out.println("  " + java.util.Arrays.toString(expected2));
        System.out.println("Pass:");
        System.out.println("  " + pass2);

        int[] input3 = {};
        int[] expected3 = {};
        String inputText3 = java.util.Arrays.toString(input3);
        int[] actual3 = toArray.apply(solution.oddEvenList(buildList.apply(input3)));
        boolean pass3 = java.util.Arrays.equals(actual3, expected3);
        total++;
        if (pass3)
            passed++;
        System.out.println("=== CASE 3 ===");
        System.out.println("Input:");
        System.out.println("  head=" + inputText3);
        System.out.println("Actual:");
        System.out.println("  " + java.util.Arrays.toString(actual3));
        System.out.println("Expected:");
        System.out.println("  " + java.util.Arrays.toString(expected3));
        System.out.println("Pass:");
        System.out.println("  " + pass3);

        int[] input4 = { 1 };
        int[] expected4 = { 1 };
        String inputText4 = java.util.Arrays.toString(input4);
        int[] actual4 = toArray.apply(solution.oddEvenList(buildList.apply(input4)));
        boolean pass4 = java.util.Arrays.equals(actual4, expected4);
        total++;
        if (pass4)
            passed++;
        System.out.println("=== CASE 4 ===");
        System.out.println("Input:");
        System.out.println("  head=" + inputText4);
        System.out.println("Actual:");
        System.out.println("  " + java.util.Arrays.toString(actual4));
        System.out.println("Expected:");
        System.out.println("  " + java.util.Arrays.toString(expected4));
        System.out.println("Pass:");
        System.out.println("  " + pass4);

        int[] input5 = { 1, 2 };
        int[] expected5 = { 1, 2 };
        String inputText5 = java.util.Arrays.toString(input5);
        int[] actual5 = toArray.apply(solution.oddEvenList(buildList.apply(input5)));
        boolean pass5 = java.util.Arrays.equals(actual5, expected5);
        total++;
        if (pass5)
            passed++;
        System.out.println("=== CASE 5 ===");
        System.out.println("Input:");
        System.out.println("  head=" + inputText5);
        System.out.println("Actual:");
        System.out.println("  " + java.util.Arrays.toString(actual5));
        System.out.println("Expected:");
        System.out.println("  " + java.util.Arrays.toString(expected5));
        System.out.println("Pass:");
        System.out.println("  " + pass5);

        int[] input6 = { 1, 2, 3, 4 };
        int[] expected6 = { 1, 3, 2, 4 };
        String inputText6 = java.util.Arrays.toString(input6);
        int[] actual6 = toArray.apply(solution.oddEvenList(buildList.apply(input6)));
        boolean pass6 = java.util.Arrays.equals(actual6, expected6);
        total++;
        if (pass6)
            passed++;
        System.out.println("=== CASE 6 ===");
        System.out.println("Input:");
        System.out.println("  head=" + inputText6);
        System.out.println("Actual:");
        System.out.println("  " + java.util.Arrays.toString(actual6));
        System.out.println("Expected:");
        System.out.println("  " + java.util.Arrays.toString(expected6));
        System.out.println("Pass:");
        System.out.println("  " + pass6);

        System.out.println("SUMMARY -> passed: " + passed + "/" + total + ", failed: " + (total - passed));
    }

    class ListNode {
        int val;
        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    /**
     * Definition for singly-linked list.
     * public class ListNode {
     * int val;
     * ListNode next;
     * ListNode() {}
     * ListNode(int val) { this.val = val; }
     * ListNode(int val, ListNode next) { this.val = val; this.next = next; }
     * }
     */
    class Solution {
        private void displayList(ListNode head) {
            ListNode current = head;
            while (current != null) {
                System.out.print(current.val + " -> ");
                current = current.next;
            }
            System.out.println("null");
        }

        public ListNode oddEvenList(ListNode head) {
            if (head == null) {
                return null;
            }
            ListNode dumbEven = new ListNode(-1);
            ListNode dumbOdd = new ListNode(-1);
            ListNode currEven = dumbEven;
            ListNode currOdd = dumbOdd;
            ListNode curr = head;
            while (curr.next != null && curr.next.next != null) {
                currEven.next = curr;
                currOdd.next = curr.next;
                curr = curr.next.next;
                currEven = currEven.next;
                currEven.next = null;
                currOdd = currOdd.next;
                currOdd.next = null;
            }
            if (curr != null) {
                currEven.next = curr;
                currEven = currEven.next;
            }
            if (curr.next != null) {
                currOdd.next = curr.next;
            }
            currEven.next = dumbOdd.next;
            head = dumbEven.next;
            return head;

        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
