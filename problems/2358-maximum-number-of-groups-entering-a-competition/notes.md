## The task

Split students into ordered groups so that each group has more students **and** a bigger total grade than the group
before. Leftover students can join the last group. Return the most groups.

## Background

**Only the count matters.** Sort the grades and make groups of sizes 1, 2, 3, … from the smallest grades up. Each group is
bigger and every grade in it is at least as big as those before, so the total is bigger too. So the answer is the largest
`k` with `1 + 2 + … + k ≤ n`.

## Approaches

### 1. Sort students; groups of sizes 1, 2, 3, ... with the smallest grades in the first group always work; so find the largest k with 1 + 2 + ... + k <= n

**Complexity.** O(√n).

<!-- code: triangle_count -->

## The general form

*Strictly growing group sizes: the triangular numbers 1 + 2 + … + k.*

- 2358 Maximum Number of Groups Entering a Competition.
- 441 Arranging Coins.

## Edge cases

- Leftover students (they join the last group).

## Related problems

- 441.
