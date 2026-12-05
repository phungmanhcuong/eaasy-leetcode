## The task

Build `nums3` by taking, at each index, either `nums1[i]` or `nums2[i]`. Return the longest non-decreasing subarray
`nums3` can have.

## Background

**Two states per index.** The longest non-decreasing run ending at `i` depends on which value we took at `i`. Keep both:

- `a`: the run ending at `i` if we take `nums1[i]`.
- `b`: the same if we take `nums2[i]`.

Each extends the run from either choice at `i − 1` when that value is not bigger, otherwise it starts again at 1.

## Approaches

### 1. Keep the longest non-decreasing run ending here if we take nums1[i] and if we take nums2[i]; each extends from either choice at i - 1 when it is not bigger

**Complexity.** O(n).

<!-- code: two_choices_dp -->

## The general form

*Choose one of two values per position: DP with one state per choice.*

- 2771 Longest Non-decreasing Subarray From Two Arrays.
- 801 Minimum Swaps To Make Sequences Increasing.

## Edge cases

- One element (1).

## Related problems

- 801.
