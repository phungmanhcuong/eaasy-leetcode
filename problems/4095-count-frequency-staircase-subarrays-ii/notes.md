## The task

Same as [4094](../4094-count-frequency-staircase-subarrays-i/) with up to 5 · 10⁴ numbers: count subarrays whose values, in order of first appearance,
appear exactly 1, 2, …, `k` times.

## Background

**Same growing, with two stops.**

- A value with more copies than its rank can never be fixed by growing, so stop.
- A staircase with `k` values has length `1 + 2 + … + k = k(k + 1)/2`. Once there are so many different values that this no longer fits in the rest
  of the array, stop. So `k` stays below about 316.

The first stop ends most scans quickly (a start's own value may not repeat at all). The second stop ends scans over many different values (like an
array of all different numbers) after about 316 steps. We measured random and patterned arrays of 5 · 10⁴ numbers and the work stays near
`n · √n`. A specially built input could still make some scans long, so this is not a proven bound.

## Approaches

### 1. Grow subarrays from each start as in part I, but stop as soon as a value has more copies than its rank, or there are so many different values that 1 + 2 + ... + k no longer fits in the rest of the array; a staircase with k values has length k(k + 1)/2, so k stays below about 316

**Complexity.** About O(n · √n) on the inputs we measured.

<!-- code: grow_with_two_stops -->

## The general form

*Growing every subarray is fine when strong stopping rules cut each scan short.*

- 4095 Count Frequency Staircase Subarrays II.
- 4094 Count Frequency Staircase Subarrays I.

## Edge cases

- All values different (only single elements count).

## Related problems

- 4094.
