## The task

Pick numbers from the array, keeping their order, with chosen positions at least `k` apart. Their values must zigzag strictly (up, down, up, … or down,
up, down, …). Return the largest possible sum.

## Background

**Two DP values per index.**

- `up[i]`: best sum of a valid pick that ends at `i`, where the last step went up (or `i` alone).
- `down[i]`: the same, where the last step went down (or `i` alone).

A step up into `i` must follow a pick whose last step went down: `up[i] = nums[i] + max down[j]` over `j ≤ i − k` with `nums[j] < nums[i]` (or 0 if
there is none, meaning `i` starts alone). `down[i]` is the mirror image.

**Fast maximums.** As `i` moves right, index `i − k` becomes allowed; add it to two Fenwick trees keyed by value. One answers "best `down` among smaller
values", the other (with values reversed) "best `up` among larger values". All numbers are positive, so starting alone is never worse than 0.

## Approaches

### 1. up[i] = best sum ending at i after a step up, down[i] after a step down (or i alone); up[i] adds nums[i] to the best down[j] with a smaller value, down[i] to the best up[j] with a larger value, where j <= i - k; two Fenwick trees over values give these maximums as j becomes allowed

**Complexity.** O(n log V), with `V = 10⁵`.

<!-- code: up_down_fenwick -->

## The general form

*DP where each step looks back at "smaller values" or "larger values" only: Fenwick trees keyed by value.*

- 3915 Maximum Sum of Alternating Subsequence With Distance at Least K.
- 376 Wiggle Subsequence.

## Edge cases

- All values equal (one number only).
- `k` larger than the array (one number only).

## Related problems

- 376, 1696.
