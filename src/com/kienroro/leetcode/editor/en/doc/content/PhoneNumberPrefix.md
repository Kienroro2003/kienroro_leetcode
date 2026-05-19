# Phone Number Prefix

- Difficulty: Medium
- Slug: `phone-number-prefix`

You are given a list of phone numbers. A phone list is **consistent** if no phone number is the prefix of another phone number in the list.

Return `true` if the phone list is consistent, otherwise return `false`.

Duplicate phone numbers are considered inconsistent because each duplicate is a prefix of the other duplicate.

## Example 1

```
Input: phoneNumbers = ["911","97625999","91125426"]
Output: false
Explanation: "911" is a prefix of "91125426".
```

## Example 2

```
Input: phoneNumbers = ["113","12340","123440","12345","98346"]
Output: true
Explanation: No phone number is a prefix of another phone number.
```

## Constraints

- `1 <= phoneNumbers.length <= 10^4`
- `1 <= phoneNumbers[i].length <= 20`
- `phoneNumbers[i]` consists only of digits `'0'` through `'9'`.

## Notes

- Use a digit trie where each edge represents one digit from `0` to `9`.
- While inserting a phone number, detect both directions of conflict:
  - An existing shorter number is already a prefix of the current number.
  - The current number becomes a prefix of an existing longer number.
