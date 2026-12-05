## The task

Count the substrings that contain every vowel (a, e, i, o, u) at least once and exactly `k` consonants.

## Background

**The word is short** (at most 250 letters), so check every substring by growing it from each start. Stop early once there are more than `k`
consonants. For long words, see
[problem 3306](../3306-count-of-substrings-containing-every-vowel-and-k-consonants-ii/README.md).

## Approaches

### 1. The word is short: from each start, grow the substring, tracking the vowels seen and the number of consonants; count it when all 5 vowels are there and there are exactly k consonants

**Complexity.** O(n²).

<!-- code: grow_each_start -->

## The general form

*Small input: grow every substring, stop early when it can no longer count.*

- 3305 Count of Substrings Containing Every Vowel and K Consonants I.
- 3306 Count of Substrings Containing Every Vowel and K Consonants II.

## Edge cases

- `k = 0` (only vowels).

## Related problems

- 3306.
