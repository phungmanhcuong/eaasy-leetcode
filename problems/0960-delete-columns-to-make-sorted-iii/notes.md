## The task

Equal-length strings are written one per row. Delete the minimum number of **columns** so that **every row**,
read left to right, is non-decreasing.

## Background

**Keep as many columns as possible.** The kept columns `c₁ < c₂ < … < c_k` must satisfy, for every
consecutive pair and **every row**: `row[cᵢ] ≤ row[cᵢ₊₁]`. Define a relation on columns:

```text
i ≼ j   ⇔   i < j and row[i] ≤ row[j] for all rows
```

It is transitive, so the kept columns form a chain, and the longest chain is found by the classic **longest
increasing subsequence** DP with "≤ in every row" as the comparison:

```text
longest[j] = 1 + max(longest[i] for i < j with i ≼ j)          answer = m − max(longest)
```

With a single row this *is* the LIS (non-decreasing) of the string.

**Cost.** O(m²) column pairs, each compared in O(n): 100² · 100 = 10⁶.

**Why the O(n log n) LIS trick does not apply.** Patience sorting needs a **total** order (any two elements
comparable). Columns under "≤ in every row" are only **partially** ordered, so the quadratic DP (longest path
in a DAG) is the right tool. The same remark applies to 354 (Russian dolls, where a clever sort restores a
total order) and 1691 (stack of cuboids).

See the comparison of the three "delete columns" problems in
[problem 944](../0944-delete-columns-to-make-sorted/README.md).

## Approaches

### 1. Longest chain of columns such that every row is non-decreasing along the chain; delete the rest

**Complexity.** O(m² · n) time, O(m) space.

<!-- code: lis_over_columns -->

## The general form

*Longest chain under a partial order: quadratic LIS / longest path in a DAG.*

- 960 Delete Columns to Make Sorted III (columns dominated in every row).
- 300 Longest Increasing Subsequence (total order: O(n log n) possible).
- 354 Russian Doll Envelopes, 1691 Maximum Height by Stacking Cuboids.
- 368 Largest Divisible Subset (divisibility order).
- 1048 Longest String Chain.

## Edge cases

- One column (0).
- A single row (m − LIS).
- Equal letters (allowed).
- Rows whose best chains differ (the chain must work for all rows).

## Related problems

- 300 Longest Increasing Subsequence, 354, 368, 944, 955.
