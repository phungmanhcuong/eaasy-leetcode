## The task

One operation adds or subtracts 1 from a number. Make at least `k` non-overlapping subarrays of length exactly `x` whose numbers are all equal.
Return the fewest operations.

## Background

**Cost of one window.** Making `x` numbers equal is cheapest at their median: the cost is the sum of distances to it.

**Every window's cost, fast.** Slide a window of size `x`. Two Fenwick trees indexed by value rank hold the counts and the sums of the window's
numbers. The median is the `⌈x/2⌉`-th smallest (a Fenwick descent finds it). Then
`cost = med · (count below) − (sum below) + (sum above) − med · (count above)`.

**Pick `k` windows.** `best[j][i]` is the least cost of `j` windows inside the first `i` numbers: either number `i` is not used, or the last
window ends at `i`.

## Approaches

### 1. Making a window equal is cheapest at its median, costing the sum of distances to it; slide a window of size x with two Fenwick trees (counts and sums by value) to get every window's cost; then best[j][i] = least cost of j windows inside the first i numbers

**Complexity.** O(n log n + k · n).

<!-- code: median_cost_then_pick -->

## The general form

*"Make a window equal" costs: sliding median with counts and sums; then a DP picks non-overlapping windows.*

- 3505 Minimum Operations to Make Elements Within K Subarrays Equal.
- 480 Sliding Window Median.

## Edge cases

- One window covering everything.
- Negative numbers.

## Related problems

- 480, 462.
