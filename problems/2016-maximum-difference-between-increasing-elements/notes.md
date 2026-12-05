## The task

Return the largest `nums[j] − nums[i]` with `i < j` and `nums[i] < nums[j]`, or −1.

## Background

**This is [problem 121](../0121-best-time-to-buy-and-sell-stock/README.md)** (buy low, sell later). Keep the smallest
value so far; every later larger value gives a candidate.

## Approaches

### 1. Keep the smallest value so far; each later bigger value gives a candidate difference

**Complexity.** O(n).

<!-- code: running_min -->

## The general form

See [problem 121](../0121-best-time-to-buy-and-sell-stock/README.md): best later-minus-earlier with a running minimum.

- 2016 Maximum Difference Between Increasing Elements.
- 121 Best Time to Buy and Sell Stock.

## Edge cases

- Never increasing (−1).

## Related problems

- 121.
