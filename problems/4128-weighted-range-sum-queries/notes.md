## The task

Handle point updates and queries for `nums[l] + 2·nums[l + 1] + … + (r − l + 1)·nums[r]`.

## Background

**Split the weight.** Element `j` has weight `j − l + 1`. So the sum is `Σ j · nums[j] − (l − 1) · Σ nums[j]` over `[l, r]`. Both parts are plain range
sums that do not depend on `l` inside the sum.

**Two Fenwick trees.** One stores `nums[j]`, the other `j · nums[j]`. An update adds the change to both; a query reads both ranges.

## Approaches

### 1. The weighted sum over [l, r] equals sum(j * nums[j]) - (l - 1) * sum(nums[j]) using global positions j; keep both sums in Fenwick trees so updates and queries are O(log n)

**Complexity.** O((n + q) log n).

<!-- code: two_fenwick_trees -->

## The general form

*Range sums with position weights: split into Σ j·x and Σ x, each in its own Fenwick tree.*

- 4128 Weighted Range Sum Queries.
- 307 Range Sum Query - Mutable.

## Edge cases

- No queries of type 2 (empty list).

## Related problems

- 307.
