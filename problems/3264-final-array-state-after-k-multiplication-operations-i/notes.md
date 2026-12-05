## The task

`k` times: multiply the smallest number (the first one if there are ties) by `multiplier`. Return the final array.

## Background

**Just simulate** with a min-heap of (value, index). For huge `k`, see
[problem 3266](../3266-final-array-state-after-k-multiplication-operations-ii/README.md).

## Approaches

### 1. k is small, so just repeat: take the smallest number (the first one on ties) from a heap and multiply it

**Complexity.** O((n + k) log n).

<!-- code: heap_repeat -->

## The general form

*"Repeatedly change the smallest": a min-heap.*

- 3264 Final Array State After K Multiplication Operations I.
- 3266 Final Array State After K Multiplication Operations II.

## Edge cases

- Ties (the lower index goes first).

## Related problems

- 3266.
