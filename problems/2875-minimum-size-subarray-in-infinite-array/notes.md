## The task

The array repeats forever: `nums, nums, nums, …`. Return the length of the shortest subarray of this infinite array with sum
exactly `target`, or −1.

## Background

**Whole copies first.** A long subarray contains some full rounds of `nums`. Each round adds `sum(nums)`. So it contains
`target / sum` whole rounds, and the remaining `target % sum` must come from a piece shorter than one round.

**The remaining piece.** It may wrap around the end of `nums`, so search in `nums + nums`. All numbers are positive, so a
sliding window finds the shortest piece with exactly that sum.

## Approaches

### 1. Whole copies of the array cover target / sum; the rest (target % sum) must come from a short window; find the shortest window with exactly that sum in nums + nums (all numbers are positive)

**Complexity.** O(n).

<!-- code: copies_and_window -->

## The general form

*Repeating arrays: take whole rounds with division, then handle the remainder inside two copies.*

- 2875 Minimum Size Subarray in Infinite Array.
- 209 Minimum Size Subarray Sum.

## Edge cases

- `target` is an exact multiple of the sum.
- No window fits (−1).

## Related problems

- 209.
