// You have a long flowerbed in which some of the plots are planted, and some are not. However, flowers cannot be planted in adjacent plots.
//
// Given an integer array flowerbed containing 0's and 1's, where 0 means empty and 1 means not empty, and an integer n, return true if n new flowers can be planted in the flowerbed without violating the no-adjacent-flowers rule and false otherwise.
//
// Example 1:
//
// Input: flowerbed = [1,0,0,0,1], n = 1
// Output: true
//
// Example 2:
//
// Input: flowerbed = [1,0,0,0,1], n = 2
// Output: false
//
// Constraints:
//
// - 1 <= flowerbed.length <= 2 * 104
// - flowerbed[i] is 0 or 1.
// - There are no two adjacent flowers in flowerbed.
// - 0 <= n <= flowerbed.length

package com.kienroro.leetcode.editor.en;

public class CanPlaceFlowers {
    public static void main(String[] args) {
        CanPlaceFlowers outer = new CanPlaceFlowers();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        int[] flowerbed1 = { 1, 0, 0, 0, 1 };
        int n1 = 1;
        String inputFlowerbed1 = java.util.Arrays.toString(flowerbed1);
        boolean actual1 = solution.canPlaceFlowers(flowerbed1, n1);
        boolean expected1 = true;
        boolean pass1 = actual1 == expected1;
        total++;
        if (pass1)
            passed++;
        System.out.println("=== CASE 1 ===");
        System.out.println("Input:");
        System.out.println("  flowerbed=" + inputFlowerbed1);
        System.out.println("  n=" + n1);
        System.out.println("Actual:");
        System.out.println("  " + actual1);
        System.out.println("Expected:");
        System.out.println("  " + expected1);
        System.out.println("Pass:");
        System.out.println("  " + pass1);

        int[] flowerbed2 = { 1, 0, 0, 0, 1 };
        int n2 = 2;
        String inputFlowerbed2 = java.util.Arrays.toString(flowerbed2);
        boolean actual2 = solution.canPlaceFlowers(flowerbed2, n2);
        boolean expected2 = false;
        boolean pass2 = actual2 == expected2;
        total++;
        if (pass2)
            passed++;
        System.out.println("=== CASE 2 ===");
        System.out.println("Input:");
        System.out.println("  flowerbed=" + inputFlowerbed2);
        System.out.println("  n=" + n2);
        System.out.println("Actual:");
        System.out.println("  " + actual2);
        System.out.println("Expected:");
        System.out.println("  " + expected2);
        System.out.println("Pass:");
        System.out.println("  " + pass2);

        int[] flowerbed3 = { 0 };
        int n3 = 1;
        String inputFlowerbed3 = java.util.Arrays.toString(flowerbed3);
        boolean actual3 = solution.canPlaceFlowers(flowerbed3, n3);
        boolean expected3 = true;
        boolean pass3 = actual3 == expected3;
        total++;
        if (pass3)
            passed++;
        System.out.println("=== CASE 3 ===");
        System.out.println("Input:");
        System.out.println("  flowerbed=" + inputFlowerbed3);
        System.out.println("  n=" + n3);
        System.out.println("Actual:");
        System.out.println("  " + actual3);
        System.out.println("Expected:");
        System.out.println("  " + expected3);
        System.out.println("Pass:");
        System.out.println("  " + pass3);

        int[] flowerbed4 = { 0, 0, 0, 0, 0 };
        int n4 = 3;
        String inputFlowerbed4 = java.util.Arrays.toString(flowerbed4);
        boolean actual4 = solution.canPlaceFlowers(flowerbed4, n4);
        boolean expected4 = true;
        boolean pass4 = actual4 == expected4;
        total++;
        if (pass4)
            passed++;
        System.out.println("=== CASE 4 ===");
        System.out.println("Input:");
        System.out.println("  flowerbed=" + inputFlowerbed4);
        System.out.println("  n=" + n4);
        System.out.println("Actual:");
        System.out.println("  " + actual4);
        System.out.println("Expected:");
        System.out.println("  " + expected4);
        System.out.println("Pass:");
        System.out.println("  " + pass4);

        int[] flowerbed5 = { 0, 0, 1, 0, 0 };
        int n5 = 2;
        String inputFlowerbed5 = java.util.Arrays.toString(flowerbed5);
        boolean actual5 = solution.canPlaceFlowers(flowerbed5, n5);
        boolean expected5 = true;
        boolean pass5 = actual5 == expected5;
        total++;
        if (pass5)
            passed++;
        System.out.println("=== CASE 5 ===");
        System.out.println("Input:");
        System.out.println("  flowerbed=" + inputFlowerbed5);
        System.out.println("  n=" + n5);
        System.out.println("Actual:");
        System.out.println("  " + actual5);
        System.out.println("Expected:");
        System.out.println("  " + expected5);
        System.out.println("Pass:");
        System.out.println("  " + pass5);

        int[] flowerbed6 = { 1, 0, 0, 0, 0, 1 };
        int n6 = 2;
        String inputFlowerbed6 = java.util.Arrays.toString(flowerbed6);
        boolean actual6 = solution.canPlaceFlowers(flowerbed6, n6);
        boolean expected6 = false;
        boolean pass6 = actual6 == expected6;
        total++;
        if (pass6)
            passed++;
        System.out.println("=== CASE 6 ===");
        System.out.println("Input:");
        System.out.println("  flowerbed=" + inputFlowerbed6);
        System.out.println("  n=" + n6);
        System.out.println("Actual:");
        System.out.println("  " + actual6);
        System.out.println("Expected:");
        System.out.println("  " + expected6);
        System.out.println("Pass:");
        System.out.println("  " + pass6);

        int[] flowerbed7 = { 1 };
        int n7 = 0;
        String inputFlowerbed7 = java.util.Arrays.toString(flowerbed7);
        boolean actual7 = solution.canPlaceFlowers(flowerbed7, n7);
        boolean expected7 = true;
        boolean pass7 = actual7 == expected7;
        total++;
        if (pass7)
            passed++;
        System.out.println("=== CASE 7 ===");
        System.out.println("Input:");
        System.out.println("  flowerbed=" + inputFlowerbed7);
        System.out.println("  n=" + n7);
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
        public boolean canPlaceFlowers(int[] flowerbed, int n) {
            int count = 0;
            for (int i = 0; i < flowerbed.length; i++) {
                if (flowerbed[i] == 0) {
                    boolean emptyLeft = (i == 0) || (flowerbed[i - 1] == 0);
                    boolean emptyRight = (i == flowerbed.length - 1) || (flowerbed[i + 1] == 0);
                    if (emptyLeft && emptyRight) {
                        flowerbed[i] = 1;
                        count++;
                    }
                }
            }
            return count >= n;
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
