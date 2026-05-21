// On a single-threaded CPU, we execute a program containing n functions. Each function has a unique ID between 0 and n-1.
//
// Function calls are stored in a call stack: when a function call starts, its ID is pushed onto the stack, and when a function call ends, its ID is popped off the stack. The function whose ID is at the top of the stack is the current function being executed. Each time a function starts or ends, we write a log with the ID, whether it started or ended, and the timestamp.
//
// You are given a list logs, where logs[i] represents the ith log message formatted as a string "{function_id}:{"start" | "end"}:{timestamp}". For example, "0:start:3" means a function call with function ID 0 started at the beginning of timestamp 3, and "1:end:2" means a function call with function ID 1 ended at the end of timestamp 2. Note that a function can be called multiple times, possibly recursively.
//
// A function's exclusive time is the sum of execution times for all function calls in the program. For example, if a function is called twice, one call executing for 2 time units and another call executing for 1 time unit, the exclusive time is 2 + 1 = 3.
//
// Return the exclusive time of each function in an array, where the value at theithindex represents the exclusive time for the function with IDi.
//
// Example 1:
//
// diag1b.png
//
// Input: n = 2, logs = ["0:start:0","1:start:2","1:end:5","0:end:6"]
// Output: [3,4]
// Explanation:
// Function 0 starts at the beginning of time 0, then it executes 2 for units of time and reaches the end of time 1.
// Function 1 starts at the beginning of time 2, executes for 4 units of time, and ends at the end of time 5.
// Function 0 resumes execution at the beginning of time 6 and executes for 1 unit of time.
// So function 0 spends 2 + 1 = 3 units of total time executing, and function 1 spends 4 units of total time executing.
//
// Example 2:
//
// Input: n = 1, logs = ["0:start:0","0:start:2","0:end:5","0:start:6","0:end:6","0:end:7"]
// Output: [8]
// Explanation:
// Function 0 starts at the beginning of time 0, executes for 2 units of time, and recursively calls itself.
// Function 0 (recursive call) starts at the beginning of time 2 and executes for 4 units of time.
// Function 0 (initial call) resumes execution then immediately calls itself again.
// Function 0 (2nd recursive call) starts at the beginning of time 6 and executes for 1 unit of time.
// Function 0 (initial call) resumes execution at the beginning of time 7 and executes for 1 unit of time.
// So function 0 spends 2 + 4 + 1 + 1 = 8 units of total time executing.
//
// Example 3:
//
// Input: n = 2, logs = ["0:start:0","0:start:2","0:end:5","1:start:6","1:end:6","0:end:7"]
// Output: [7,1]
// Explanation:
// Function 0 starts at the beginning of time 0, executes for 2 units of time, and recursively calls itself.
// Function 0 (recursive call) starts at the beginning of time 2 and executes for 4 units of time.
// Function 0 (initial call) resumes execution then immediately calls function 1.
// Function 1 starts at the beginning of time 6, executes 1 unit of time, and ends at the end of time 6.
// Function 0 resumes execution at the beginning of time 6 and executes for 2 units of time.
// So function 0 spends 2 + 4 + 1 = 7 units of total time executing, and function 1 spends 1 unit of total time executing.
//
// Constraints:
//
// - 1 <= n <= 100
// - 2 <= logs.length <= 500
// - 0 <= function_id < n
// - 0 <= timestamp <= 109
// - No two start events will happen at the same timestamp.
// - No two end events will happen at the same timestamp.
// - Each function has an "end" log for each "start" log.

package com.kienroro.leetcode.editor.en;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

public class ExclusiveTimeOfFunctions {
    public static void main(String[] args) {
        ExclusiveTimeOfFunctions outer = new ExclusiveTimeOfFunctions();
        Solution solution = outer.new Solution();

        int passed = 0;
        int total = 0;

        boolean pass1 = runCase(
                1,
                solution,
                2,
                List.of("0:start:0", "1:start:2", "1:end:5", "0:end:6"),
                new int[] { 3, 4 });
        total++;
        if (pass1)
            passed++;

        boolean pass2 = runCase(
                2,
                solution,
                1,
                List.of("0:start:0", "0:start:2", "0:end:5", "0:start:6", "0:end:6", "0:end:7"),
                new int[] { 8 });
        total++;
        if (pass2)
            passed++;

        boolean pass3 = runCase(
                3,
                solution,
                2,
                List.of("0:start:0", "0:start:2", "0:end:5", "1:start:6", "1:end:6", "0:end:7"),
                new int[] { 7, 1 });
        total++;
        if (pass3)
            passed++;

        boolean pass4 = runCase(
                4,
                solution,
                1,
                List.of("0:start:0", "0:end:0"),
                new int[] { 1 });
        total++;
        if (pass4)
            passed++;

        boolean pass5 = runCase(
                5,
                solution,
                2,
                List.of("0:start:0", "0:end:1", "1:start:2", "1:end:3"),
                new int[] { 2, 2 });
        total++;
        if (pass5)
            passed++;

        boolean pass6 = runCase(
                6,
                solution,
                3,
                List.of("0:start:0", "1:start:2", "1:end:3", "2:start:4", "2:end:7", "0:end:8"),
                new int[] { 3, 2, 4 });
        total++;
        if (pass6)
            passed++;

        System.out.println("SUMMARY -> passed: " + passed + "/" + total + ", failed: " + (total - passed));
    }

    private static boolean runCase(int caseNumber, Solution solution, int n, List<String> logs, int[] expected) {
        int[] actual = null;
        RuntimeException error = null;
        try {
            actual = solution.exclusiveTime(n, logs);
        } catch (RuntimeException e) {
            error = e;
        }

        boolean pass = error == null && java.util.Arrays.equals(actual, expected);
        System.out.println("=== CASE " + caseNumber + " ===");
        System.out.println("Input:");
        System.out.println("  n=" + n);
        System.out.println("  logs=" + logs);
        System.out.println("Actual:");
        if (error == null) {
            System.out.println("  " + java.util.Arrays.toString(actual));
        } else {
            System.out.println("  Exception: " + error);
        }
        System.out.println("Expected:");
        System.out.println("  " + java.util.Arrays.toString(expected));
        System.out.println("Pass:");
        System.out.println("  " + pass);
        return pass;
    }

    // leetcode submit region begin(Prohibit modification and deletion)
    class Solution {
        class Log {
            int id;
            boolean isStart;
            int timestamp;

            public Log(String log) {
                String[] parts = log.split(":");
                this.id = Integer.parseInt(parts[0]);
                this.isStart = parts[1].equals("start");
                this.timestamp = Integer.parseInt(parts[2]);
            }
        }

        public int[] exclusiveTime(int n, List<String> logs) {
            int[] ans = new int[n];
            Deque<Log> stack = new ArrayDeque<>();
            for (String log : logs) {
                Log logObj = new Log(log);
                if (stack.isEmpty()) {
                    stack.push(logObj);
                    continue;
                }
                Log top = stack.peek();
                if (logObj.isStart) {
                    ans[top.id] += logObj.timestamp - top.timestamp;
                    stack.push(logObj);
                } else {
                    ans[top.id] += logObj.timestamp - top.timestamp + 1;
                    stack.pop();
                    if (!stack.isEmpty()) {
                        stack.peek().timestamp = logObj.timestamp + 1;
                    }
                }
            }
            return ans;
        }
    }
    // leetcode submit region end(Prohibit modification and deletion)
}
