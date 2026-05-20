# Recover Numbers From Digit Trie

- Difficulty: Medium
- Slug: `recover-numbers-from-digit-trie`

You are given an integer array `nums`. Build a digit trie from every number in `nums`, then convert the trie back into the numbers that were inserted.

Return an array containing the same multiset of numbers as `nums`.

The output order does not matter.

## Example 1

```
Input: nums = [12,3,45]
Output: [3,12,45]
Explanation: Insert "12", "3", and "45" into the trie. A DFS over terminal nodes can recover all inserted numbers.
```

## Example 2

```
Input: nums = [7,7,70,700]
Output: [7,7,70,700]
Explanation: Duplicate numbers must be preserved.
```

## Constraints

- `1 <= nums.length <= 10^4`
- `0 <= nums[i] <= 10^6`

## Notes

- Use a digit trie where each edge represents one decimal digit from `0` to `9`.
- Terminal nodes need a count so duplicate numbers are recovered correctly.
