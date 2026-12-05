## The task

Count the subarrays whose sum is at least `k` away from `goal`.

## Background

**Count the opposite.** A subarray is *near* if its sum `s` satisfies `goal − k < s < goal + k`. The answer is (all subarrays) − (near ones). If `k = 0`,
nothing is near.

**Near subarrays are prefix-sum pairs.** The subarray between prefix sums `q` (earlier) and `p` has sum `p − q`. It is near when `p − hi < q < p − lo`.
Go through the prefix sums in order, and for each one count the earlier ones in that open range with a Fenwick tree over sorted prefix sums. Sums can
reach 10¹⁴, so use 64-bit integers.

## Approaches

### 1. Count the subarrays whose sum is strictly between goal - k and goal + k (the 'near' ones), and subtract from the total; near subarrays are pairs of prefix sums whose difference lies in that open range, counted with a Fenwick tree over the sorted prefix sums

**Complexity.** O(n log n).

<!-- code: count_near_and_subtract -->

## The general form

*Count subarrays with sum in a range: pairs of prefix sums, counted with a Fenwick tree (or merge sort).*

- 4051 Count Subarrays With Distant Sums.
- 327 Count of Range Sum.

## Edge cases

- `k = 0` (every subarray counts).
- Negative numbers (prefix sums are not sorted, hence the Fenwick tree).

## Related problems

- 327.
