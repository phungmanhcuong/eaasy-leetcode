## The task

Each operation adds a number from `−k` to `k` to an index not chosen before. With at most `numOperations` operations, return the highest
possible count of one value.

## Background

**Fix the target value `v`.** Numbers already equal to `v` cost nothing. Numbers within `k` of `v` can each be moved to `v` with one operation,
but only `numOperations` of them. So the count is `equal + min(numOperations, near − equal)`.

**Values are small** (up to 10⁵), so try every `v` and use prefix counts to get "how many numbers are in `[v − k, v + k]`" in O(1). For big
values, see [problem 3347](../3347-maximum-frequency-of-an-element-after-performing-operations-ii/README.md).

## Approaches

### 1. Try every target value v; numbers already equal to v are free, and numbers within k of v can each be moved there with one operation (at most numOperations of them); prefix counts over the values give both numbers fast

**Complexity.** O(n + V).

<!-- code: sweep_values -->

## The general form

*"Make the most items equal" with limited moves: fix the target, count free items and reachable items.*

- 3346 Maximum Frequency of an Element After Performing Operations I.
- 3347 Maximum Frequency of an Element After Performing Operations II.

## Edge cases

- `numOperations = 0` (just the most common value).

## Related problems

- 3347.
