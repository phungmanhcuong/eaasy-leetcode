## The task

Cut the array into `k` pieces; a piece costs its first number. The second piece and the last piece must start at most `dist` apart.
Return the smallest total cost.

## Background

**Choose start positions.** The first piece starts at 0 and costs `nums[0]`. We choose `k − 1` more start indexes, all within a window
of length `dist + 1`. The best choice inside a window is its `k − 1` smallest numbers.

**Slide the window.** As the window moves right, one number enters and one leaves. We need the sum of the `k − 1` smallest numbers in
it, fast.

**A Fenwick tree over sorted values** keeps, for every value, how many window numbers have it and their sum. Walking down the tree
finds the sum of the smallest `t` numbers in O(log n).

## Approaches

### 1. The other k - 1 pieces start at indexes that fit in a window of length dist + 1; slide that window and keep the sum of its k - 1 smallest numbers with a Fenwick tree over the sorted values (counts and sums)

**Complexity.** O(n log n).

<!-- code: fenwick_window -->

## The general form

*"Sum of the t smallest in a sliding window": a Fenwick tree (or two heaps) over the values.*

- 3013 Divide an Array Into Subarrays With Minimum Cost II.
- 480 Sliding Window Median.

## Edge cases

- `dist` covers the whole array.

## Related problems

- 3010, 480.
