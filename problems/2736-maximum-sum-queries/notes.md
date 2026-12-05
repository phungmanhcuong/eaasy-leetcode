## The task

For each query `(x, y)`, return the largest `nums1[j] + nums2[j]` over the indexes with `nums1[j] ≥ x` and `nums2[j] ≥ y`, or
−1.

## Background

**Answer the queries in a smart order.** Sort the queries by `x` from large to small, and add the pairs with `nums1 ≥ x` as
`x` drops. Then the first condition is handled by "which pairs are added so far".

**Keep only useful pairs.** Among the added pairs, a pair is useless if another pair has a bigger (or equal) `nums2` **and**
a bigger (or equal) sum. The useful ones form a list where `nums2` rises and the sum falls. A stack keeps this list as pairs
arrive.

**Answering a query.** Binary search the first entry with `nums2 ≥ y`. Because sums fall along the list, that first entry has
the biggest sum among all entries that qualify.

## Approaches

### 1. Answer queries from the largest x down, adding pairs with nums1 >= x as you go; keep a stack where nums2 rises and the sum falls (dominated pairs removed); binary search the first entry with nums2 >= y

**Complexity.** O((n + q) log n).

<!-- code: sorted_queries_stack -->

## The general form

*Two-condition queries: sort by one condition offline, keep a monotonic structure for the other.*

- 2736 Maximum Sum Queries.
- 1847 Closest Room.

## Edge cases

- No pair qualifies (−1).

## Related problems

- 1847.
