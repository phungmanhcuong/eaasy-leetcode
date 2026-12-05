## The task

Given distinct points in the plane, count the *boomerangs*: ordered triples `(i, j, k)` such that the distance
from `i` to `j` equals the distance from `i` to `k`. The order of `j` and `k` matters.

## Background

**Fix the special element.** In the triple, point `i` plays a different role from the other two: it is the
centre from which both distances are measured. So loop over the centre and ask: *among the other points, how
many ordered pairs are equally far from it?*

**Group by distance, then count pairs.** For a fixed centre, count how many points lie at each distance (a hash
map distance → count). If `k` points are at the same distance, they form

```text
k · (k − 1)     ordered pairs
```

(`k` choices for `j`, `k − 1` for the other). Sum over all distances and all centres: O(n²) in total instead of
the O(n³) check of every triple.

*Counting "pairs within each group" by grouping first* is the same move as counting pairs of equal elements
with a frequency table (1512 Number of Good Pairs), applied once per centre.

**Use squared distances.** `dx² + dy²` is an integer and preserves equality; taking square roots would bring
floating-point comparisons for no benefit. With coordinates up to 10⁴ in absolute value the squared distance is
at most 8·10⁸: it fits in 32 bits.

The centre itself lands in the map at distance 0 with count 1 and contributes `1 · 0 = 0`, so it needs no
special handling.

## Approaches

### 1. For each point as the middle: count the other points by distance, add k(k-1) per distance

**Complexity.** O(n²) time, O(n) space.

**Choose it when** asked this question.

<!-- code: distance_counts -->

### 2. Check every ordered triple

**Complexity.** O(n³): too slow for n = 500 in Python (marked slow); the reference for the tests.

<!-- code: brute_force -->

## The general form

*Count tuples by fixing the element with the special role and grouping the rest in a hash map:*

- 447 Number of Boomerangs (fix the centre, group by distance).
- 149 Max Points on a Line (fix a point, group by slope).
- 1512 Number of Good Pairs, 2006 (group by value: k(k−1)/2 unordered pairs).
- 454 4Sum II (group pair sums of two arrays).
- 2013 Detect Squares, 939 Minimum Area Rectangle (fix a diagonal, look up the other corners).

## Edge cases

- Fewer than three points.
- Collinear, equally spaced points (the middle one is a centre).
- A point with many others on one circle (k(k−1) grows quadratically).

## Related problems

- 149 Max Points on a Line, 1512 Number of Good Pairs, 356 Line Reflection, 2013 Detect Squares.
