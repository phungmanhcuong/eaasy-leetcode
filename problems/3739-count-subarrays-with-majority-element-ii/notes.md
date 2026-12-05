## The task

Same as [problem 3737](../3737-count-subarrays-with-majority-element-i/README.md) (count subarrays where `target` is more than half), with up to 10⁵
numbers.

## Background

**Turn it into a sum.** Score `+1` for `target` and `−1` for anything else. `target` is more than half of a subarray exactly when the subarray's score
is positive.

**Prefix sums.** A subarray's score is (prefix sum at its end) − (prefix sum at its start). So count the pairs where an earlier prefix sum is smaller
than a later one. A Fenwick tree over the (shifted) prefix values counts the smaller earlier ones for each end.

## Approaches

### 1. Score +1 for target and -1 for anything else; target is the majority of a subarray exactly when its score is positive, that is when its end prefix sum is bigger than its start prefix sum; count those pairs with a Fenwick tree over prefix sums

**Complexity.** O(n log n).

<!-- code: count_smaller_prefixes -->

## The general form

*"More than half" for one value: ±1 scores, then count prefix pairs with a Fenwick tree.*

- 3739 Count Subarrays With Majority Element II.
- 2031 Count Subarrays With More Ones Than Zeros (paid; not in this repo).

## Edge cases

- `target` everywhere (every subarray counts).

## Related problems

- 3737.
