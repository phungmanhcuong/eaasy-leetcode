## The task

Pick `k` (odd) separate subarrays, in order. Their *strength* is `sum₁ · k − sum₂ · (k − 1) + sum₃ · (k − 2) − …`: subarray `j` gets
weight `k − j + 1`, with signs `+, −, +, …`. Return the largest strength.

## Background

**DP while walking the array.** For each `j` keep two best totals:

- `open[j]`: subarray `j` is still going, and the current number is in it;
- `done[j]`: `j` subarrays are finished.

**Each number `x`, for each `j`:** it either extends subarray `j` (from `open[j]`), or starts subarray `j` right after `j − 1` finished
subarrays (from `done[j − 1]`). Either way it adds `weight_j · x`. Subarray `j` may also end here, so `done[j]` can take the new `open[j]`.

Going through `j` from high to low makes sure `done[j − 1]` is still the value from before `x`.

## Approaches

### 1. Subarray j gets weight (k - j + 1) with alternating signs; walk the array keeping, for each j, the best total with subarray j still open (the current number is in it) and with j subarrays finished; each number either extends the open subarray or starts subarray j

**Complexity.** O(n · k).

<!-- code: open_closed_dp -->

## The general form

*Pick k separate subarrays with a value per subarray: DP with "open" and "finished" states for each count.*

- 3077 Maximum Strength of K Disjoint Subarrays.
- 1191 K-Concatenation Maximum Sum.

## Edge cases

- All numbers negative.

## Related problems

- 1191.
