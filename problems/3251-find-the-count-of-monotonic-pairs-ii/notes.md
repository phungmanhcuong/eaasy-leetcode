## The task

Same as [problem 3250](../3250-find-the-count-of-monotonic-pairs-i/README.md), with values up to 1000 and up to 2000 numbers.

## Background

**The same DP is fast enough.** Each step is O(V) thanks to prefix sums, so the total is about 2 · 10⁶ steps.

## Approaches

### 1. Same DP as 3250 (values up to 1000): ways[v] for arr1[i] = v, built from a prefix sum of the previous row

**Complexity.** O(n · V).

<!-- code: value_dp -->

## The general form

See [problem 3250](../3250-find-the-count-of-monotonic-pairs-i/README.md).

- 3251 Find the Count of Monotonic Pairs II.
- 3250 Find the Count of Monotonic Pairs I.

## Edge cases

- A big drop then a big rise (few or no ways).

## Related problems

- 3250.
