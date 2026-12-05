## The task

A set of 1-based indexes is *complete* if the product of every two of them is a perfect square. Return the biggest sum of
`nums` over a complete set.

## Background

**When is `a · b` a perfect square?** Write each index as (square-free part) × (a square), like 12 = 3 × 4. Then `a · b` is a
square exactly when `a` and `b` have the same square-free part.

**So the groups are `i · 1, i · 4, i · 9, i · 16, …`** for each `i`. Every two numbers in such a list multiply to
`i² · (a square)`, which is a square. Add up each list and keep the biggest. The lists are short, so the total work is about
`n · (1 + 1/4 + 1/9 + …)`, which is O(n).

## Approaches

### 1. Two 1-based indexes multiply to a perfect square exactly when they share the same 'square-free part'; every group looks like i * 1, i * 4, i * 9, ...; add up each group and keep the biggest

**Complexity.** O(n).

<!-- code: square_groups -->

## The general form

*"Product is a perfect square": group numbers by their square-free part.*

- 2862 Maximum Element-Sum of a Complete Subset of Indices.
- 1735 Count Ways to Make Array With Product.

## Edge cases

- One number.

## Related problems

- 1735.
