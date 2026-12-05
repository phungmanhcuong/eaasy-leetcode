## The task

A pizza has `3n` slices in a circle. You pick a slice; then Alice takes the slice to its left and Bob the slice
to its right. Repeat until no slices are left. Return the largest total size of the slices **you** can get.

## Background

**What can you end up with?** You get exactly `n` slices. It turns out that **any** choice of `n` slices with
no two next to each other (on the circle) can be achieved by picking in a good order, and no other choice is
possible. So the question becomes:

> choose `n` slices, no two adjacent on the circle, with the largest total.

**That is "House Robber" with a count.** For a straight line: `best[i][k]` = most total using the first `i`
slices with exactly `k` chosen. At slice `i`, either skip it, or take it (and then slice `i − 1` must be
skipped):

```text
best[i][k] = max(best[i−1][k], best[i−2][k−1] + slice[i])
```

**The circle.** The first and last slices are neighbours, so they cannot both be chosen. Solve two straight
lines, one without the first slice and one without the last, and take the better result (the trick from 213,
House Robber II).

**Related:** 198, 213 (house robber), 2560, 337.

## Approaches

### 1. Choose n slices, no two neighbours, on a circle: solve the straight-line version twice (without the first slice, without the last) with DP over (position, slices chosen)

**Complexity.** O(n²) time, O(n) space.

<!-- code: dp_choose_n_non_adjacent -->

## The general form

*Pick items with no two neighbours: house-robber DP; on a circle, split into two lines.*

- 1388 Pizza With 3n Slices.
- 213 House Robber II (circle).
- 198 House Robber.
- 2560 House Robber IV.

## Edge cases

- Three slices (you get the largest one).
- Two big slices next to each other across the "seam" of the circle.
- All slices equal.

## Related problems

- 213, 198.
