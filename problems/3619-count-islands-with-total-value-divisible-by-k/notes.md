## The task

An island is a group of positive cells connected up, down, left or right. Count the islands whose cell values add up to a multiple of `k`.

## Background

**Flood fill.** From each unvisited positive cell, visit its whole island with a stack, adding up the values.

## Approaches

### 1. Flood-fill each island of positive cells, add up its values, and count the islands whose total is divisible by k

**Complexity.** O(m · n).

<!-- code: island_sums -->

## The general form

*Per-island totals: flood fill and add up.*

- 3619 Count Islands With Total Value Divisible by K.
- 695 Max Area of Island.

## Edge cases

- No islands (0).

## Related problems

- 695.
