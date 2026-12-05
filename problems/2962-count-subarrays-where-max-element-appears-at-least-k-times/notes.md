## The task

Count the subarrays in which the largest number of the **whole array** appears at least `k` times.

## Background

**Count the starts that work.** For a fixed right end, if a start works, every earlier start works too. Move the left end forward
while the window still has `k` copies. After that, the starts `0 … left − 1` are the ones that work.

## Approaches

### 1. Only the largest value matters; for each right end, move the left end while the window still has at least k copies of it; every start before the left end works

**Complexity.** O(n).

<!-- code: count_starts -->

## The general form

See [problem 2799](../2799-count-complete-subarrays-in-an-array/README.md): count subarrays that contain "enough": shrink while
still enough, then add the number of starts before the left end.

- 2962 Count Subarrays Where Max Element Appears at Least K Times.
- 2799 Count Complete Subarrays in an Array.

## Edge cases

- Fewer than `k` copies in the whole array (0).

## Related problems

- 2799.
