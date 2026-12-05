## The task

Count the pairs of points (A, B) where A is on the upper-left side of B (`A.x ≤ B.x` and `A.y ≥ B.y`) and no other point lies inside or
on the rectangle they make.

## Background

**Few points** (at most 50), so try every pair and check every other point. For the big version, see
[problem 3027](../3027-find-the-number-of-ways-to-place-people-ii/README.md).

## Approaches

### 1. There are at most 50 points, so for every pair where A is up and to the left of B, check that no other point lies in the rectangle between them (borders included)

**Complexity.** O(n³).

<!-- code: check_each_pair -->

## The general form

*Small input: try every pair, check the rest.*

- 3025 Find the Number of Ways to Place People I.
- 3027 Find the Number of Ways to Place People II.

## Edge cases

- Points on the same row or column.

## Related problems

- 3027.
