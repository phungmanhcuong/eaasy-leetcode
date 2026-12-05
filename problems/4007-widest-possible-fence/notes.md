## The task

Each plank can be used as it is, or glued to exactly one other plank (heights add up). Build the widest fence whose planks all have the same height.

## Background

**Fix the height `H`.** Every plank of height `H` is used as it is. The other planks pair up into sums of `H`: a plank of height `v` needs a partner of
height `H − v`. Different values never compete for the same partner, so the best number of pairs is `min(count[v], count[H − v])` for `v < H − v`,
and `count[H/2] / 2` for two equal halves.

**Every `H` at once.** Loop over all pairs of distinct values and add their pair count to the height `v + w`. With at most 1000 distinct values that is
about half a million additions. The answer is the best `count[H] + pairs[H]`.

## Approaches

### 1. For a target height H, the fence uses every plank of height H plus as many pairs adding up to H as possible: min(count[v], count[H - v]) for v below H/2, and count[H/2] / 2; adding these over all pairs of distinct values gives every H at once

**Complexity.** O(D²) for `D` distinct heights.

<!-- code: count_by_height -->

## The general form

*Best target value for pairing items: accumulate the pair counts for every possible sum.*

- 4007 Widest Possible Fence.
- 1679 Max Number of K-Sum Pairs.

## Edge cases

- Only pairs reach the best height (no single plank has it).

## Related problems

- 1679.
