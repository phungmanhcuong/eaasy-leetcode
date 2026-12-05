## The task

One step appends any letter to `s` or to `t`. Return the fewest steps to make them anagrams of each other.

## Background

**Letters can only be added.** For each letter, the side with fewer copies must catch up. So the answer is the sum, over
all letters, of the difference in counts.

## Approaches

### 1. Each letter must end with the same count in both strings; adding to the shorter side costs one step per missing copy, so add up the count differences

**Complexity.** O(n + m).

<!-- code: count_difference -->

## The general form

See [problem 1347](../1347-minimum-number-of-steps-to-make-two-strings-anagram/README.md): anagram fixes are count
differences.

- 2186 Minimum Number of Steps to Make Two Strings Anagram II.
- 1347 Minimum Number of Steps to Make Two Strings Anagram.

## Edge cases

- Already anagrams (0).

## Related problems

- 1347.
