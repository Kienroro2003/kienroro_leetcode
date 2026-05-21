//Given a string s, find the length of the longest substring without duplicate 
//characters. 
//
// 
// Example 1: 
//
// 
//Input: s = "abcabcbb"
//Output: 3
//Explanation: The answer is "abc", with the length of 3. Note that "bca" and 
//"cab" are also correct answers.
// 
//
// Example 2: 
//
// 
//Input: s = "bbbbb"
//Output: 1
//Explanation: The answer is "b", with the length of 1.
// 
//
// Example 3: 
//
// 
//Input: s = "pwwkew"
//Output: 3
//Explanation: The answer is "wke", with the length of 3.
//Notice that the answer must be a substring, "pwke" is a subsequence and not a 
//substring.
// 
//
// 
// Constraints: 
//
// 
// 0 <= s.length <= 5 * 10⁴ 
// s consists of English letters, digits, symbols and spaces. 
// 
//
// Related Topics Hash Table String Sliding Window 👍 44987 👎 2214

package com.kienroro.leetcode.editor.en;

import java.util.HashMap;
import java.util.Map;

public class LongestSubstringWithoutRepeatingCharacters {
    public static void main(String[] args) {
        LongestSubstringWithoutRepeatingCharacters outer = new LongestSubstringWithoutRepeatingCharacters();
        Solution solution = outer.new Solution();

        String s = "abcabcbb";
        int result = solution.lengthOfLongestSubstring(s);

        System.out.println(result);

        int passed = 0;
        int total = 0;

        String sCase1 = "abcabcbb";
        int actual1 = solution.lengthOfLongestSubstring(sCase1);
        int expected1 = 3;
        boolean pass1 = actual1 == expected1;
        total++;
        if (pass1)
            passed++;
        System.out.println("=== CASE 1 ===");
        System.out.println("Input:");
        System.out.println("  s=\"" + sCase1 + "\"");
        System.out.println("Actual:");
        System.out.println("  " + actual1);
        System.out.println("Expected:");
        System.out.println("  " + expected1);
        System.out.println("Pass:");
        System.out.println("  " + pass1);

        String sCase2 = "bbbbb";
        int actual2 = solution.lengthOfLongestSubstring(sCase2);
        int expected2 = 1;
        boolean pass2 = actual2 == expected2;
        total++;
        if (pass2)
            passed++;
        System.out.println("=== CASE 2 ===");
        System.out.println("Input:");
        System.out.println("  s=\"" + sCase2 + "\"");
        System.out.println("Actual:");
        System.out.println("  " + actual2);
        System.out.println("Expected:");
        System.out.println("  " + expected2);
        System.out.println("Pass:");
        System.out.println("  " + pass2);

        String sCase3 = "pwwkew";
        int actual3 = solution.lengthOfLongestSubstring(sCase3);
        int expected3 = 3;
        boolean pass3 = actual3 == expected3;
        total++;
        if (pass3)
            passed++;
        System.out.println("=== CASE 3 ===");
        System.out.println("Input:");
        System.out.println("  s=\"" + sCase3 + "\"");
        System.out.println("Actual:");
        System.out.println("  " + actual3);
        System.out.println("Expected:");
        System.out.println("  " + expected3);
        System.out.println("Pass:");
        System.out.println("  " + pass3);

        String sCase4 = "";
        int actual4 = solution.lengthOfLongestSubstring(sCase4);
        int expected4 = 0;
        boolean pass4 = actual4 == expected4;
        total++;
        if (pass4)
            passed++;
        System.out.println("=== CASE 4 ===");
        System.out.println("Input:");
        System.out.println("  s=\"" + sCase4 + "\"");
        System.out.println("Actual:");
        System.out.println("  " + actual4);
        System.out.println("Expected:");
        System.out.println("  " + expected4);
        System.out.println("Pass:");
        System.out.println("  " + pass4);

        String sCase5 = " ";
        int actual5 = solution.lengthOfLongestSubstring(sCase5);
        int expected5 = 1;
        boolean pass5 = actual5 == expected5;
        total++;
        if (pass5)
            passed++;
        System.out.println("=== CASE 5 ===");
        System.out.println("Input:");
        System.out.println("  s=\"" + sCase5 + "\"");
        System.out.println("Actual:");
        System.out.println("  " + actual5);
        System.out.println("Expected:");
        System.out.println("  " + expected5);
        System.out.println("Pass:");
        System.out.println("  " + pass5);

        String sCase6 = "dvdf";
        int actual6 = solution.lengthOfLongestSubstring(sCase6);
        int expected6 = 3;
        boolean pass6 = actual6 == expected6;
        total++;
        if (pass6)
            passed++;
        System.out.println("=== CASE 6 ===");
        System.out.println("Input:");
        System.out.println("  s=\"" + sCase6 + "\"");
        System.out.println("Actual:");
        System.out.println("  " + actual6);
        System.out.println("Expected:");
        System.out.println("  " + expected6);
        System.out.println("Pass:");
        System.out.println("  " + pass6);

        String sCase7 = "abba";
        int actual7 = solution.lengthOfLongestSubstring(sCase7);
        int expected7 = 2;
        boolean pass7 = actual7 == expected7;
        total++;
        if (pass7)
            passed++;
        System.out.println("=== CASE 7 ===");
        System.out.println("Input:");
        System.out.println("  s=\"" + sCase7 + "\"");
        System.out.println("Actual:");
        System.out.println("  " + actual7);
        System.out.println("Expected:");
        System.out.println("  " + expected7);
        System.out.println("Pass:");
        System.out.println("  " + pass7);

        String sCase8 = "tmmzuxt";
        int actual8 = solution.lengthOfLongestSubstring(sCase8);
        int expected8 = 5;
        boolean pass8 = actual8 == expected8;
        total++;
        if (pass8)
            passed++;
        System.out.println("=== CASE 8 ===");
        System.out.println("Input:");
        System.out.println("  s=\"" + sCase8 + "\"");
        System.out.println("Actual:");
        System.out.println("  " + actual8);
        System.out.println("Expected:");
        System.out.println("  " + expected8);
        System.out.println("Pass:");
        System.out.println("  " + pass8);

        String sCase9 = "aab";
        int actual9 = solution.lengthOfLongestSubstring(sCase9);
        int expected9 = 2;
        boolean pass9 = actual9 == expected9;
        total++;
        if (pass9)
            passed++;
        System.out.println("=== CASE 9 ===");
        System.out.println("Input:");
        System.out.println("  s=\"" + sCase9 + "\"");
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
        public int lengthOfLongestSubstring(String s) {
            Map<Character, Integer> map = new HashMap<>();
            int left = -1;
            int ans = 0;
            int right = 0;
            for (right = 0; right < s.length(); right++) {
                char c = s.charAt(right);
                if (!map.containsKey(c)) {
                    map.put(c, right);
                } else {
                    left = Math.max(left, map.get(c));
                    map.put(c, right);
                }

                ans = Math.max(ans, right - left);
            }
            return ans;
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)

}
