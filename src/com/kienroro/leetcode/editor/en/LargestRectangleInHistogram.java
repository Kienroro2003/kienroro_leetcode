// Given an array of integers heights representing the histogram's bar height where the width of each bar is 1, return the area of the largest rectangle in the histogram.
//
// Example 1:
//
// histogram.jpg
//
// Input: heights = [2,1,5,6,2,3]
// Output: 10
// Explanation: The above is a histogram where width of each bar is 1.
// The largest rectangle is shown in the red area, which has an area = 10 units.
//
// Example 2:
//
// histogram-1.jpg
//
// Input: heights = [2,4]
// Output: 4
//
// Constraints:
//
// - 1 <= heights.length <= 105
// - 0 <= heights[i] <= 104

package com.kienroro.leetcode.editor.en;

public class LargestRectangleInHistogram {
    public static void main(String[] args) {
        LargestRectangleInHistogram outer = new LargestRectangleInHistogram();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        int[] heights1 = { 2, 1, 5, 6, 2, 3 };
        int actual1 = solution.largestRectangleArea(heights1);
        int expected1 = 10;
        boolean pass1 = actual1 == expected1;
        total++;
        if (pass1)
            passed++;
        System.out.println("=== CASE 1 ===");
        System.out.println("Input:");
        System.out.println("  heights=" + java.util.Arrays.toString(heights1));
        System.out.println("Actual:");
        System.out.println("  " + actual1);
        System.out.println("Expected:");
        System.out.println("  " + expected1);
        System.out.println("Pass:");
        System.out.println("  " + pass1);

        int[] heights2 = { 2, 4 };
        int actual2 = solution.largestRectangleArea(heights2);
        int expected2 = 4;
        boolean pass2 = actual2 == expected2;
        total++;
        if (pass2)
            passed++;
        System.out.println("=== CASE 2 ===");
        System.out.println("Input:");
        System.out.println("  heights=" + java.util.Arrays.toString(heights2));
        System.out.println("Actual:");
        System.out.println("  " + actual2);
        System.out.println("Expected:");
        System.out.println("  " + expected2);
        System.out.println("Pass:");
        System.out.println("  " + pass2);

        int[] heights3 = { 1 };
        int actual3 = solution.largestRectangleArea(heights3);
        int expected3 = 1;
        boolean pass3 = actual3 == expected3;
        total++;
        if (pass3)
            passed++;
        System.out.println("=== CASE 3 ===");
        System.out.println("Input:");
        System.out.println("  heights=" + java.util.Arrays.toString(heights3));
        System.out.println("Actual:");
        System.out.println("  " + actual3);
        System.out.println("Expected:");
        System.out.println("  " + expected3);
        System.out.println("Pass:");
        System.out.println("  " + pass3);

        int[] heights4 = { 2, 1, 2 };
        int actual4 = solution.largestRectangleArea(heights4);
        int expected4 = 3;
        boolean pass4 = actual4 == expected4;
        total++;
        if (pass4)
            passed++;
        System.out.println("=== CASE 4 ===");
        System.out.println("Input:");
        System.out.println("  heights=" + java.util.Arrays.toString(heights4));
        System.out.println("Actual:");
        System.out.println("  " + actual4);
        System.out.println("Expected:");
        System.out.println("  " + expected4);
        System.out.println("Pass:");
        System.out.println("  " + pass4);

        int[] heights5 = { 0, 0 };
        int actual5 = solution.largestRectangleArea(heights5);
        int expected5 = 0;
        boolean pass5 = actual5 == expected5;
        total++;
        if (pass5)
            passed++;
        System.out.println("=== CASE 5 ===");
        System.out.println("Input:");
        System.out.println("  heights=" + java.util.Arrays.toString(heights5));
        System.out.println("Actual:");
        System.out.println("  " + actual5);
        System.out.println("Expected:");
        System.out.println("  " + expected5);
        System.out.println("Pass:");
        System.out.println("  " + pass5);

        int[] heights6 = { 4, 2, 0, 3, 2, 5 };
        int actual6 = solution.largestRectangleArea(heights6);
        int expected6 = 6;
        boolean pass6 = actual6 == expected6;
        total++;
        if (pass6)
            passed++;
        System.out.println("=== CASE 6 ===");
        System.out.println("Input:");
        System.out.println("  heights=" + java.util.Arrays.toString(heights6));
        System.out.println("Actual:");
        System.out.println("  " + actual6);
        System.out.println("Expected:");
        System.out.println("  " + expected6);
        System.out.println("Pass:");
        System.out.println("  " + pass6);

        int[] heights7 = { 1, 2, 3, 4, 5 };
        int actual7 = solution.largestRectangleArea(heights7);
        int expected7 = 9;
        boolean pass7 = actual7 == expected7;
        total++;
        if (pass7)
            passed++;
        System.out.println("=== CASE 7 ===");
        System.out.println("Input:");
        System.out.println("  heights=" + java.util.Arrays.toString(heights7));
        System.out.println("Actual:");
        System.out.println("  " + actual7);
        System.out.println("Expected:");
        System.out.println("  " + expected7);
        System.out.println("Pass:");
        System.out.println("  " + pass7);

        int[] heights8 = { 5, 4, 3, 2, 1 };
        int actual8 = solution.largestRectangleArea(heights8);
        int expected8 = 9;
        boolean pass8 = actual8 == expected8;
        total++;
        if (pass8)
            passed++;
        System.out.println("=== CASE 8 ===");
        System.out.println("Input:");
        System.out.println("  heights=" + java.util.Arrays.toString(heights8));
        System.out.println("Actual:");
        System.out.println("  " + actual8);
        System.out.println("Expected:");
        System.out.println("  " + expected8);
        System.out.println("Pass:");
        System.out.println("  " + pass8);

        int[] heights9 = { 2, 2, 2, 2 };
        int actual9 = solution.largestRectangleArea(heights9);
        int expected9 = 8;
        boolean pass9 = actual9 == expected9;
        total++;
        if (pass9)
            passed++;
        System.out.println("=== CASE 9 ===");
        System.out.println("Input:");
        System.out.println("  heights=" + java.util.Arrays.toString(heights9));
        System.out.println("Actual:");
        System.out.println("  " + actual9);
        System.out.println("Expected:");
        System.out.println("  " + expected9);
        System.out.println("Pass:");
        System.out.println("  " + pass9);

        System.out.println("SUMMARY -> passed: " + passed + "/" + total + ", failed: " + (total - passed));
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        public int largestRectangleArea(int[] heights) {
            int max = 0;
            int n = heights.length;
            for (int height : heights) {
                max = Math.max(max, height);
            }
            int ans = 0;
            for (int i = 1; i <= max; i++) {
                int total = 0;
                for (int right = 0; right < n; right++) {
                    int height = heights[right];
                    if (height >= i) {
                        total += i;
                    } else {
                        ans = Math.max(ans, total);
                        total = 0;
                    }
                }
                ans = Math.max(ans, total);
            }
            return ans;
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
