## The task

Same as [3956](../3956-maximum-sum-of-m-non-overlapping-subarrays-i/), but with up to 10⁵ numbers and `m` up to 10⁵: pick 1 to `m` non-overlapping
subarrays with lengths between `l` and `r`, and maximise the total.

## Background

**Too many layers.** The layer-by-layer DP of part I costs O(m · n), far too slow here.

**Diminishing returns.** Let `f(j)` be the best total with exactly `j` subarrays. Each extra subarray adds a little less than the one before (we checked
this on thousands of random cases; it is the same shape as other "pick k disjoint pieces" problems). This lets us replace the count limit with a
price.

**Charge a penalty per subarray.** With a penalty `λ`, solve "maximise total − λ · (number of subarrays)" with no count limit. That is one O(n) DP with
a sliding-window maximum (as in part I, but with a single layer). A bigger `λ` makes the best choice use fewer subarrays.

- If `λ = 0` already uses at most `m` subarrays, that total is the answer.
- If it uses none (every subarray sum is negative), the answer is the best single subarray.
- Otherwise binary-search the smallest `λ` whose best choice uses at most `m` subarrays (ties broken toward fewer). Then the answer is the penalised
  value + `λ · m`.

## Approaches

### 1. The best total with exactly j subarrays grows by smaller and smaller steps as j grows; so charge a fixed penalty per subarray, solve the easier 'any number of subarrays' problem with one sliding-window DP, and binary-search the penalty at which the best choice uses at most m subarrays

**Complexity.** O(n log C), with `C ≈ 2 · 10¹⁰` the penalty range.

<!-- code: penalty_search -->

## The general form

*"At most k pieces" when the best total has diminishing returns in k: a penalty per piece plus binary search on the penalty (the Aliens trick).*

- 3957 Maximum Sum of M Non-Overlapping Subarrays II.
- 188 Best Time to Buy and Sell Stock IV.

## Edge cases

- All numbers negative (one subarray, the least bad).
- Several counts give the same penalised value (break ties toward fewer subarrays).

## Related problems

- 3956, 188.
