# Index Pairs of a String

- Difficulty: Easy
- Slug: `index-pairs-of-a-string`

You are given a string `text` and an array of strings `words`.

Return all index pairs `[i, j]` such that `text.substring(i, j + 1)` is in `words`.

The result should be sorted by start index first, then by end index.

## Example 1

```
Input: text = "thestoryofleetcodeandme", words = ["story","fleet","leetcode"]
Output: [[3,7],[9,13],[10,17]]
```

## Example 2

```
Input: text = "ababa", words = ["aba","ab"]
Output: [[0,1],[0,2],[2,3],[2,4]]
```

## Constraints

- `1 <= text.length <= 100`
- `1 <= words.length <= 20`
- `1 <= words[i].length <= 50`
- `text` and `words[i]` consist only of lowercase English letters.

## Notes

- Use a trie where each edge represents one lowercase letter from `a` to `z`.
- Insert every word into the trie first.
- For each start index in `text`, walk the trie forward until the next character is missing.
- Whenever the current trie node marks the end of a word, add `[start, end]` to the result.
- Scanning start index from left to right and end index from left to right naturally keeps the output sorted.
