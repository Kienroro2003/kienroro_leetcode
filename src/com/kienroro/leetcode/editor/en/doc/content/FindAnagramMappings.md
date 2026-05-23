# 760. Find Anagram Mappings

- Difficulty: Easy
- Link: https://leetcode.com/problems/find-anagram-mappings/
- Slug: `find-anagram-mappings`

Given two integer arrays `nums1` and `nums2`, where `nums2` is an anagram of `nums1`, return an index mapping array from `nums1` to `nums2`.

For each index `i`, `mapping[i] = j` means `nums1[i] == nums2[j]`. Both arrays may contain duplicates. If more than one valid mapping exists, return any valid one.

An array is an anagram of another array when it contains the same values, possibly in a different order.

## Example 1

```
Input: nums1 = [12,28,46,32,50], nums2 = [50,12,32,46,28]
Output: [1,4,3,2,0]
```

## Example 2

```
Input: nums1 = [84,46], nums2 = [84,46]
Output: [0,1]
```

## Constraints

- `1 <= nums1.length <= 100`
- `nums2.length == nums1.length`
- `0 <= nums1[i], nums2[i] <= 100000`
- `nums2` is an anagram of `nums1`.
