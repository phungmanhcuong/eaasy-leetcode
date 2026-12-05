## The task

A dessert has exactly one base and, for each topping, 0, 1 or 2 portions. Return the total cost closest to
`target` (the lower cost on ties).

## Background

**There are at most 10 toppings**, so `3¹⁰ ≈ 59,000` combinations per base. Try them all with a small DFS.

**A quick cut.** Once the cost is already at or above the target, adding more toppings only moves further away,
so stop that branch.

## Approaches

### 1. For each base, try 0, 1 or 2 of every topping (3^m combinations); keep the cost closest to the target, the lower one on ties

**Complexity.** O(n · 3ᵐ).

<!-- code: dfs_toppings -->

## The general form

*Few choices per item, few items: try every combination; prune branches that can only get worse.*

- 1774 Closest Dessert Cost.
- 1755 Closest Subsequence Sum.

## Edge cases

- Every base is above the target.
- Ties (the cheaper one).

## Related problems

- 1755.
