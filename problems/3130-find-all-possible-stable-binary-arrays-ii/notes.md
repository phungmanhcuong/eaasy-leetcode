## The task

Same as [problem 3129](../3129-find-all-possible-stable-binary-arrays-i/README.md), with counts up to 1000: count the arrays of `zero` 0s
and `one` 1s with no run longer than `limit`.

## Background

**The same DP works.** Each state is filled in O(1) thanks to the "subtract the run that got too long" step, so the total is
O(zero · one), about 10⁶ steps.

## Approaches

### 1. Same DP as 3129: count arrays by (zeros used, ones used, last number) and subtract the arrays that would get a run of limit + 1

**Complexity.** O(zero · one).

<!-- code: ends_with_dp -->

## The general form

See [problem 3129](../3129-find-all-possible-stable-binary-arrays-i/README.md).

- 3130 Find All Possible Stable Binary Arrays II.
- 3129 Find All Possible Stable Binary Arrays I.

## Edge cases

- `limit = 1` (the numbers must alternate).

## Related problems

- 3129.
