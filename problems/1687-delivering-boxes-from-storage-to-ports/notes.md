## The task

A ship delivers boxes **in order**. Each box has a port and a weight. One load can carry at most `maxBoxes`
boxes and `maxWeight` total weight. Every trip between two places (storage to a port, port to port, port back
to storage) counts as one trip. Return the fewest trips to deliver all boxes and end back at storage.

## Background

**A load is a block of consecutive boxes.** Delivering boxes `j+1 … i` in one load costs:

```text
2 (out and back) + (number of times the port changes inside the block)
```

With a prefix count `changes[i]` of port changes, the changes inside the block are
`changes[i] − changes[j + 1]`.

**DP over the last load.**

```text
dp[i] = min over allowed j of  dp[j] − changes[j + 1]  +  changes[i] + 2
```

`j` is allowed when the block `j+1 … i` keeps within the box and weight limits.

**The allowed `j` form a sliding window**, moving right as `i` grows. So the minimum of
`dp[j] − changes[j + 1]` over the window comes from a **monotonic deque**, as in
[problem 239](../0239-sliding-window-maximum/README.md). O(n) in total.

**Related "DP + sliding window minimum" problems:** 1425, 1696, 2944.

## Approaches

### 1. dp[i] = fewest trips to deliver the first i boxes; the last ship load is boxes j+1..i and costs 2 + port changes inside it; a monotonic deque keeps the best j inside the box and weight limits

**Complexity.** O(n) time and space.

<!-- code: dp_deque -->

## The general form

*Split a sequence into blocks under limits, cost per block from prefix sums: DP + monotonic deque.*

- 1687 Delivering Boxes from Storage to Ports.
- 1696 Jump Game VI.
- 1425 Constrained Subsequence Sum.

## Edge cases

- One box (2 trips).
- Consecutive boxes for the same port (no extra trips between them).

## Related problems

- 1696, 1425.
