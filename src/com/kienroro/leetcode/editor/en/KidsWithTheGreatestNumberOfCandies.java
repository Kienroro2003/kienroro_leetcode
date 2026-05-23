// There are n kids with candies. You are given an integer array candies, where each candies[i] represents the number of candies the ith kid has, and an integer extraCandies, denoting the number of extra candies that you have.
//
// Return a boolean arrayresultof lengthn, whereresult[i]istrueif, after giving theithkid all theextraCandies, they will have the greatest number of candies among all the kids, orfalseotherwise.
//
// Note that multiple kids can have the greatest number of candies.
//
// Example 1:
//
// Input: candies = [2,3,5,1,3], extraCandies = 3
// Output: [true,true,true,false,true]
// Explanation: If you give all extraCandies to:
// - Kid 1, they will have 2 + 3 = 5 candies, which is the greatest among the kids.
// - Kid 2, they will have 3 + 3 = 6 candies, which is the greatest among the kids.
// - Kid 3, they will have 5 + 3 = 8 candies, which is the greatest among the kids.
// - Kid 4, they will have 1 + 3 = 4 candies, which is not the greatest among the kids.
// - Kid 5, they will have 3 + 3 = 6 candies, which is the greatest among the kids.
//
// Example 2:
//
// Input: candies = [4,2,1,1,2], extraCandies = 1
// Output: [true,false,false,false,false]
// Explanation: There is only 1 extra candy.
// Kid 1 will always have the greatest number of candies, even if a different kid is given the extra candy.
//
// Example 3:
//
// Input: candies = [12,1,12], extraCandies = 10
// Output: [true,false,true]
//
// Constraints:
//
// - n == candies.length
// - 2 <= n <= 100
// - 1 <= candies[i] <= 100
// - 1 <= extraCandies <= 50

package com.kienroro.leetcode.editor.en;

import java.util.Arrays;
import java.util.List;

public class KidsWithTheGreatestNumberOfCandies {
    public static void main(String[] args) {
        KidsWithTheGreatestNumberOfCandies outer = new KidsWithTheGreatestNumberOfCandies();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        int[] candies1 = { 2, 3, 5, 1, 3 };
        int extraCandies1 = 3;
        String inputCandies1 = java.util.Arrays.toString(candies1);
        java.util.List<Boolean> actual1 = solution.kidsWithCandies(candies1, extraCandies1);
        java.util.List<Boolean> expected1 = java.util.Arrays.asList(true, true, true, false, true);
        boolean pass1 = java.util.Objects.equals(actual1, expected1);
        total++;
        if (pass1)
            passed++;
        System.out.println("=== CASE 1 ===");
        System.out.println("Input:");
        System.out.println("  candies=" + inputCandies1);
        System.out.println("  extraCandies=" + extraCandies1);
        System.out.println("Actual:");
        System.out.println("  " + actual1);
        System.out.println("Expected:");
        System.out.println("  " + expected1);
        System.out.println("Pass:");
        System.out.println("  " + pass1);

        int[] candies2 = { 4, 2, 1, 1, 2 };
        int extraCandies2 = 1;
        String inputCandies2 = java.util.Arrays.toString(candies2);
        java.util.List<Boolean> actual2 = solution.kidsWithCandies(candies2, extraCandies2);
        java.util.List<Boolean> expected2 = java.util.Arrays.asList(true, false, false, false, false);
        boolean pass2 = java.util.Objects.equals(actual2, expected2);
        total++;
        if (pass2)
            passed++;
        System.out.println("=== CASE 2 ===");
        System.out.println("Input:");
        System.out.println("  candies=" + inputCandies2);
        System.out.println("  extraCandies=" + extraCandies2);
        System.out.println("Actual:");
        System.out.println("  " + actual2);
        System.out.println("Expected:");
        System.out.println("  " + expected2);
        System.out.println("Pass:");
        System.out.println("  " + pass2);

        int[] candies3 = { 12, 1, 12 };
        int extraCandies3 = 10;
        String inputCandies3 = java.util.Arrays.toString(candies3);
        java.util.List<Boolean> actual3 = solution.kidsWithCandies(candies3, extraCandies3);
        java.util.List<Boolean> expected3 = java.util.Arrays.asList(true, false, true);
        boolean pass3 = java.util.Objects.equals(actual3, expected3);
        total++;
        if (pass3)
            passed++;
        System.out.println("=== CASE 3 ===");
        System.out.println("Input:");
        System.out.println("  candies=" + inputCandies3);
        System.out.println("  extraCandies=" + extraCandies3);
        System.out.println("Actual:");
        System.out.println("  " + actual3);
        System.out.println("Expected:");
        System.out.println("  " + expected3);
        System.out.println("Pass:");
        System.out.println("  " + pass3);

        int[] candies4 = { 1, 1 };
        int extraCandies4 = 1;
        String inputCandies4 = java.util.Arrays.toString(candies4);
        java.util.List<Boolean> actual4 = solution.kidsWithCandies(candies4, extraCandies4);
        java.util.List<Boolean> expected4 = java.util.Arrays.asList(true, true);
        boolean pass4 = java.util.Objects.equals(actual4, expected4);
        total++;
        if (pass4)
            passed++;
        System.out.println("=== CASE 4 ===");
        System.out.println("Input:");
        System.out.println("  candies=" + inputCandies4);
        System.out.println("  extraCandies=" + extraCandies4);
        System.out.println("Actual:");
        System.out.println("  " + actual4);
        System.out.println("Expected:");
        System.out.println("  " + expected4);
        System.out.println("Pass:");
        System.out.println("  " + pass4);

        int[] candies5 = { 7, 1, 7, 3 };
        int extraCandies5 = 1;
        String inputCandies5 = java.util.Arrays.toString(candies5);
        java.util.List<Boolean> actual5 = solution.kidsWithCandies(candies5, extraCandies5);
        java.util.List<Boolean> expected5 = java.util.Arrays.asList(true, false, true, false);
        boolean pass5 = java.util.Objects.equals(actual5, expected5);
        total++;
        if (pass5)
            passed++;
        System.out.println("=== CASE 5 ===");
        System.out.println("Input:");
        System.out.println("  candies=" + inputCandies5);
        System.out.println("  extraCandies=" + extraCandies5);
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
        public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
            List<Boolean> result = new java.util.ArrayList<>();
            int max = Arrays.stream(candies).max().orElse(0);
            for (int candie : candies) {
                result.add(candie + extraCandies >= max);
            }
            return result;
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
