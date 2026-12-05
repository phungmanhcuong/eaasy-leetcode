## The task

Remove exactly one point. Return the smallest possible value of the largest Manhattan distance between two of the remaining points.

## Background

**A trick for Manhattan distance.** `|x₁ − x₂| + |y₁ − y₂|` equals the larger of `|s₁ − s₂|` and `|d₁ − d₂|`, where `s = x + y` and
`d = x − y`. So the largest distance among a group of points is

```text
max(maxS - minS, maxD - minD)
```

**Which point to remove?** Removing a point that is not one of these 4 extremes changes nothing. So try removing each of the 4 extreme
points, and recompute in one pass.

## Approaches

### 1. The largest Manhattan distance is max(maxS - minS, maxD - minD) with s = x + y and d = x - y; only removing one of the 4 points that set those extremes can help, so try each and recompute in one pass

**Complexity.** O(n).

<!-- code: try_extremes -->

## The general form

*Largest Manhattan distance: rotate to `x + y` and `x − y`, then take max minus min.*

- 3102 Minimize Manhattan Distances.
- 1131 Maximum of Absolute Value Expression.

## Edge cases

- All points the same (0).

## Related problems

- 1131.
