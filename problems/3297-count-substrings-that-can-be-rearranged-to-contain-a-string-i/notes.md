## The task

Count the substrings of `word1` whose letters can be rearranged so that `word2` is a prefix. That means: the substring has at least as many
of every letter as `word2` does.

## Background

**From each start, grow until it works.** Once a substring has enough of every letter, every longer one (same start) does too. So find the
first good end for each start and count all ends from there.

The strings are small here. For long strings, see
[problem 3298](../3298-count-substrings-that-can-be-rearranged-to-contain-a-string-ii/README.md).

## Approaches

### 1. A substring works if it has at least as many of every letter as word2; from each start, grow the substring until it has enough letters, then every longer one works too

**Complexity.** O(n²).

<!-- code: grow_and_check -->

## The general form

*"Contains enough of each letter": once true, longer windows stay true.*

- 3297 Count Substrings That Can Be Rearranged to Contain a String I.
- 3298 Count Substrings That Can Be Rearranged to Contain a String II.

## Edge cases

- `word2` longer than `word1` (0).

## Related problems

- 3298.
