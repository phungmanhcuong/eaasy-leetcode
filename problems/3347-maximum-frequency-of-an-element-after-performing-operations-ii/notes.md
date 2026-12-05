## The task

Same as [problem 3346](../3346-maximum-frequency-of-an-element-after-performing-operations-i/README.md), with values up to 10⁹.

## Background

**Only a few targets are worth trying.**

- A value already in the array (its copies are free).
- Otherwise, the count of reachable numbers is biggest when the window `[v − k, v + k]` starts right at some number `x`, that is `v = x + k`.

So try `v = x` and `v = x + k` for every number. Sort once, and count the numbers in a range with binary search.

## Approaches

### 1. The best target is a value already in the array or a value at the edge of some number's reach (x + k); sort, and for each candidate count the numbers in [v - k, v + k] and the numbers equal to v with binary search

**Complexity.** O(n log n).

<!-- code: candidates -->

## The general form

*A continuous choice with a count that only changes at a few points: try just those points.*

- 3347 Maximum Frequency of an Element After Performing Operations II.
- 2779 Maximum Beauty of an Array After Applying Operation.

## Edge cases

- Huge values and huge `k`.

## Related problems

- 3346, 2779.
