## The task

For each window of length `k`, its *beauty* is its `x`-th smallest number if that number is negative, otherwise 0. Return
the beauty of every window.

## Background

**Values are small** (−50 to 50). Keep a count of each value inside the window, updated as the window slides. To find the
`x`-th smallest negative number, walk the negative values from −50 upwards, adding counts, until `x` numbers are passed.

## Approaches

### 1. Values only go from -50 to 50, so keep a count of each value in the window; for each window walk the negative values from smallest up until x of them are passed

**Complexity.** O(n · 50).

<!-- code: window_counts -->

## The general form

*k-th smallest in sliding windows with a small value range: count each value.*

- 2653 Sliding Subarray Beauty.
- 480 Sliding Window Median.

## Edge cases

- Fewer than `x` negative numbers (0).

## Related problems

- 480.
