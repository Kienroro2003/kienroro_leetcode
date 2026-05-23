// There is a biker going on a road trip. The road trip consists of n + 1 points at different altitudes. The biker starts his trip on point 0 with altitude equal 0.
//
// You are given an integer array gain of length n where gain[i] is the net gain in altitude between points i​​​​​​ and i + 1 for all (0 <= i < n). Return the highest altitude of a point.
//
// Example 1:
//
// Input: gain = [-5,1,5,0,-7]
// Output: 1
// Explanation: The altitudes are [0,-5,-4,1,1,-6]. The highest is 1.
//
// Example 2:
//
// Input: gain = [-4,-3,-2,-1,4,3,2]
// Output: 0
// Explanation: The altitudes are [0,-4,-7,-9,-10,-6,-3,-1]. The highest is 0.
//
// Constraints:
//
// - n == gain.length
// - 1 <= n <= 100
// - -100 <= gain[i] <= 100

package com.kienroro.leetcode.editor.en;

import java.util.Arrays;

public class FindTheHighestAltitude {
    public static void main(String[] args) {
        FindTheHighestAltitude outer = new FindTheHighestAltitude();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        int[] gain1 = { -5, 1, 5, 0, -7 };
        int actual1 = solution.largestAltitude(gain1);
        int expected1 = 1;
        boolean pass1 = actual1 == expected1;
        total++;
        if (pass1)
            passed++;
        System.out.println("=== CASE 1 ===");
        System.out.println("Input:");
        System.out.println("  gain=" + java.util.Arrays.toString(gain1));
        System.out.println("Actual:");
        System.out.println("  " + actual1);
        System.out.println("Expected:");
        System.out.println("  " + expected1);
        System.out.println("Pass:");
        System.out.println("  " + pass1);

        int[] gain2 = { -4, -3, -2, -1, 4, 3, 2 };
        int actual2 = solution.largestAltitude(gain2);
        int expected2 = 0;
        boolean pass2 = actual2 == expected2;
        total++;
        if (pass2)
            passed++;
        System.out.println("=== CASE 2 ===");
        System.out.println("Input:");
        System.out.println("  gain=" + java.util.Arrays.toString(gain2));
        System.out.println("Actual:");
        System.out.println("  " + actual2);
        System.out.println("Expected:");
        System.out.println("  " + expected2);
        System.out.println("Pass:");
        System.out.println("  " + pass2);

        int[] gain3 = { 1, 2, 3 };
        int actual3 = solution.largestAltitude(gain3);
        int expected3 = 6;
        boolean pass3 = actual3 == expected3;
        total++;
        if (pass3)
            passed++;
        System.out.println("=== CASE 3 ===");
        System.out.println("Input:");
        System.out.println("  gain=" + java.util.Arrays.toString(gain3));
        System.out.println("Actual:");
        System.out.println("  " + actual3);
        System.out.println("Expected:");
        System.out.println("  " + expected3);
        System.out.println("Pass:");
        System.out.println("  " + pass3);

        int[] gain4 = { 3, -4, 2, 5, -6 };
        int actual4 = solution.largestAltitude(gain4);
        int expected4 = 6;
        boolean pass4 = actual4 == expected4;
        total++;
        if (pass4)
            passed++;
        System.out.println("=== CASE 4 ===");
        System.out.println("Input:");
        System.out.println("  gain=" + java.util.Arrays.toString(gain4));
        System.out.println("Actual:");
        System.out.println("  " + actual4);
        System.out.println("Expected:");
        System.out.println("  " + expected4);
        System.out.println("Pass:");
        System.out.println("  " + pass4);

        int[] gain5 = { -1 };
        int actual5 = solution.largestAltitude(gain5);
        int expected5 = 0;
        boolean pass5 = actual5 == expected5;
        total++;
        if (pass5)
            passed++;
        System.out.println("=== CASE 5 ===");
        System.out.println("Input:");
        System.out.println("  gain=" + java.util.Arrays.toString(gain5));
        System.out.println("Actual:");
        System.out.println("  " + actual5);
        System.out.println("Expected:");
        System.out.println("  " + expected5);
        System.out.println("Pass:");
        System.out.println("  " + pass5);

        int[] gain6 = { 100 };
        int actual6 = solution.largestAltitude(gain6);
        int expected6 = 100;
        boolean pass6 = actual6 == expected6;
        total++;
        if (pass6)
            passed++;
        System.out.println("=== CASE 6 ===");
        System.out.println("Input:");
        System.out.println("  gain=" + java.util.Arrays.toString(gain6));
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
        public int largestAltitude(int[] gain) {
            int ans = 0;
            int sum = 0;
            for (int point : gain) {
                sum += point;
                ans = Math.max(ans, sum);
            }
            return ans;
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
