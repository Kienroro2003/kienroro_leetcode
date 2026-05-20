# Recover Numbers From Binary Trie

- Difficulty: Medium
- Slug: `recover-numbers-from-binary-trie`

You are given an integer array `nums`. Build a binary trie from every number in `nums`, then convert the trie back into the numbers that were inserted.

Return an array containing the same multiset of numbers as `nums`.

The output order does not matter.

A number should be inserted using its normal binary representation without leading zeros. For example, `5` is inserted as `"101"`, and `0` is inserted as `"0"`.

## Example 1

```
Input: nums = [5,2,7]
Output: [2,5,7]
Explanation: Insert "101", "10", and "111" into the trie. A DFS over terminal nodes can recover all inserted numbers.
```

## Example 2

```
Input: nums = [1,3,7,15]
Output: [1,3,7,15]
Explanation: Some binary strings are prefixes of others, so terminal nodes must store a count.
```

## Constraints

- `1 <= nums.length <= 10^4`
- `0 <= nums[i] <= 10^6`

## Notes

- Use a binary trie where each edge represents bit `0` or bit `1`.
- Terminal nodes need a count so duplicate numbers are recovered correctly.
- To recover a number during DFS, update the path value with `nextValue = value * 2 + bit`.
