## The task

A stick of length `n` must be cut at the given positions, in any order. Each cut costs the length of the
piece being cut. Return the smallest total cost.

## Background

**The order matters.** Cutting the middle first makes later cuts work on shorter pieces.

**Interval DP on cut points.** Put the two ends and all cuts in a sorted list `p`. For a piece from `p[i]` to
`p[j]`, some cut `p[k]` inside it is made **first**. It costs the piece's length `p[j] − p[i]`, and then the
two halves are independent:

```text
best[i][j] = (p[j] − p[i]) + min over k of ( best[i][k] + best[k][j] )
```

A piece with no cut inside costs 0. Fill shorter pieces before longer ones.

**Size.** At most 100 cuts: about 10⁶ steps. (Working on cut positions instead of every unit of length is
what keeps it small; `n` can be 10⁶.)

**Related interval DPs:** 312 (burst balloons), 1000 (merge stones), 1039.

## Approaches

### 1. Sort the cuts and add the two ends; best[i][j] = cheapest way to make every cut strictly between points i and j = (points[j] - points[i]) + min over the first cut m of best[i][m] + best[m][j]

**Complexity.** O(m³) time, O(m²) space for `m` cuts.

<!-- code: interval_dp -->

## The general form

*Order of splits matters, and each split leaves two independent parts: interval DP over the "first split".*

- 1547 Minimum Cost to Cut a Stick.
- 312 Burst Balloons.
- 1000 Minimum Cost to Merge Stones.

## Edge cases

- One cut (cost `n`).
- Cuts given out of order.

## Related problems

- 312, 1000.
