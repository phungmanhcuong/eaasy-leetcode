## The task

Same as [4011](../4011-count-subarrays-with-even-odd-ratio-i/) with up to 10⁵ numbers: count subarrays with at least one odd number and
(even count) / (odd count) ≤ `a / b`.

## Background

**The same weights.** Even numbers weigh `b`, odd numbers `−a`; a subarray is valid when its weight sum is at most 0 (all-even subarrays never are).
So count pairs `i < j` of prefix sums with `P[i] ≥ P[j]`.

**Counting pairs fast.** Go through the prefix sums in order. For each `P[j]`, count the earlier ones that are not smaller, using a Fenwick tree over
the ranks of the prefix sums. Weights can be up to 10⁹, so prefix sums need 64 bits.

## Approaches

### 1. Give each even number the weight b and each odd number the weight -a; a subarray is valid exactly when its weight sum is at most 0, so count pairs of prefix sums with P[i] >= P[j] for i < j, using a Fenwick tree over the ranks of the prefix sums

**Complexity.** O(n log n).

<!-- code: count_with_fenwick -->

## The general form

*Count subarrays with sum ≤ 0: count "reversed" pairs of prefix sums with a Fenwick tree (or merge sort).*

- 4013 Count Subarrays With Even-Odd Ratio II.
- 493 Reverse Pairs.

## Edge cases

- Equal prefix sums (count them: sum exactly 0 is valid).

## Related problems

- 4011, 327.
