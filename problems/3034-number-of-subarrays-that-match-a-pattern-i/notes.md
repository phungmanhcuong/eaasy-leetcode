## The task

The pattern is a list of 1, 0 and −1 (up, same, down). Count the subarrays of length `m + 1` whose steps follow the pattern.

## Background

**Turn the array into steps.** Compare each number with the next: up (1), same (0), or down (−1). Then count where the pattern appears in
the list of steps. The array is tiny, so check every window. For the big version, see
[problem 3036](../3036-number-of-subarrays-that-match-a-pattern-ii/README.md).

## Approaches

### 1. The array is tiny, so check every window of length m + 1: each step must go up, stay or go down as the pattern says

**Complexity.** O(n · m).

<!-- code: check_windows -->

## The general form

*Matching a shape: turn neighbours into up/same/down steps, then search for the pattern.*

- 3034 Number of Subarrays That Match a Pattern I.
- 3036 Number of Subarrays That Match a Pattern II.

## Edge cases

- Equal neighbours (step 0).

## Related problems

- 3036.
