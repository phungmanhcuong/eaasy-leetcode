## The task

Same as [problem 3034](../3034-number-of-subarrays-that-match-a-pattern-i/README.md), but with up to 10⁶ numbers: count the subarrays whose
up/same/down steps follow the pattern.

## Background

**It is a string search.** The steps of the array form a long "text"; the pattern is what we look for. KMP finds every match, including
overlapping ones, in O(n + m).

## Approaches

### 1. Turn the array into a list of steps (1 up, 0 same, -1 down), then count where the pattern appears in it with KMP

**Complexity.** O(n + m).

<!-- code: kmp_steps -->

## The general form

*Pattern matching on anything (not only letters): turn it into a sequence, then KMP or the Z-function.*

- 3036 Number of Subarrays That Match a Pattern II.
- 28 Find the Index of the First Occurrence in a String.

## Edge cases

- Overlapping matches.

## Related problems

- 3034.
