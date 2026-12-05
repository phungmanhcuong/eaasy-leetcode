## The task

In a tree rooted at node 0, you may *invert* some nodes: inverting a node multiplies every value in its subtree by −1. If one inverted node is an
ancestor of another, they must be at least `k` edges apart. Return the largest possible sum of all values.

## Background

**What a node needs to know from above.**

- The current sign (an odd or even number of inverted ancestors).
- The distance to the nearest inverted ancestor, capped at `k` (once it is `k`, the exact number no longer matters).

**Choices at a node.** Leave it: its value keeps the current sign, and the distance grows by 1 for the children. Or, if the distance is at least
`k`, invert it: the sign flips for it and everything below, and the distance resets to 1.

**Tree DP.** Compute the best value of each subtree for each (distance, sign), children first. The root starts with no inverted ancestor
(distance `k`, positive sign).

## Approaches

### 1. Tree DP with two extra values per node: the distance to the nearest flipped ancestor (capped at k) and the current sign; a node may be flipped only if that distance is at least k, which flips the sign below it and resets the distance to 1

**Complexity.** O(n · k).

<!-- code: distance_and_sign -->

## The general form

*Tree choices limited by the distance to the last chosen ancestor: carry that distance (capped) down as a DP state.*

- 3544 Subtree Inversion Sum.
- 337 House Robber III.

## Edge cases

- `k` larger than the tree height (at most one inversion on any root path).

## Related problems

- 337.
