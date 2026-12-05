## The task

Pick between 1 and `m` non-overlapping subarrays, each of length between `l` and `r`. Return the largest possible total of their sums.

## Background

**Layers by count.** `best[j][i]` = best total using exactly `j` subarrays inside the first `i` numbers. Either number `i` is unused
(`best[j][i − 1]`), or the last subarray is `t .. i − 1` with `l ≤ i − t ≤ r`, giving `best[j − 1][t] + P[i] − P[t]` (prefix sums `P`).

**Sliding window.** For a fixed `j`, the allowed starts `t` form a window that moves right with `i`. A monotonic deque keeps the best `best[j − 1][t] −
P[t]` in the window, so each layer costs O(n).

The answer is the best `best[j][n]` over `j = 1 .. m` (at least one subarray, even if every sum is negative).

## Approaches

### 1. best[j][i] = best total using exactly j subarrays inside the first i numbers; the last subarray ends at i and starts at t with i - r <= t <= i - l, so best[j][i] = max(best[j][i - 1], P[i] + max(best[j - 1][t] - P[t])); a sliding-window maximum gives the inner max in O(1)

**Complexity.** O(m · n).

<!-- code: layers_with_window -->

## The general form

*Several non-overlapping pieces with length limits: DP by number of pieces, with a sliding-window maximum over the allowed starts.*

- 3956 Maximum Sum of M Non-Overlapping Subarrays I.
- 1031 Maximum Sum of Two Non-Overlapping Subarrays.

## Edge cases

- All numbers negative (still one subarray).
- `m` larger than the number of subarrays that fit.

## Related problems

- 3957, 1031.
