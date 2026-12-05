## The task

Pick one subarray and add the same number `x` to all of its elements, once. Return the most copies of `k` the array can have.

## Background

**What adding `x` does.** Inside the subarray, copies of `v = k − x` become `k` (+1 each), and copies of `k` stop being `k` (−1 each). Outside,
nothing changes.

**Try each value `v`.** Values are at most 50. For each `v`, find the subarray with the best score of (+1 for `v`, −1 for `k`): that is Kadane's
algorithm. The answer is the number of `k`s plus the best gain (at least 0).

## Approaches

### 1. Adding x to a subarray turns every copy of v = k - x into k but every k inside into something else; so for each value v, the gain is the best subarray of (+1 for v, -1 for k); answer = count of k + the best gain

**Complexity.** O(50 · n).

<!-- code: best_gain_per_value -->

## The general form

*"Change one subarray to gain the most": score each element as +1 / −1 / 0 and run Kadane.*

- 3434 Maximum Frequency After Subarray Operation.
- 53 Maximum Subarray.

## Edge cases

- Every number already equals `k`.

## Related problems

- 53.
