## The task

`s` and `t` have the same length. In one step you replace one letter of `t` with any letter. Return the
fewest steps to make `t` an anagram of `s` (same letters, any order).

## Background

**Only letter counts matter.** Compare the counts of each letter. Where `s` has more of a letter than `t`,
`t` is missing those copies, and each missing copy needs one replaced letter. The extra letters of `t` are
exactly the ones that get replaced, and their total equals the total missing (the lengths are equal).

```text
steps = sum over letters of max(0, count_s − count_t)
```

**Related:** 242 (valid anagram), 2186 (steps when you may add letters to both), 1657.

## Approaches

### 1. Count letters of s minus letters of t; the sum of the positive differences is the number of letters to change

**Complexity.** O(n) time, O(1) space.

<!-- code: count_surplus -->

## The general form

*Anagram questions: compare letter counts.*

- 1347 Minimum Number of Steps to Make Two Strings Anagram.
- 242 Valid Anagram.
- 2186 Minimum Number of Steps to Make Two Strings Anagram II.

## Edge cases

- Already anagrams (0).
- No letters in common (the length).

## Related problems

- 242, 2186.
