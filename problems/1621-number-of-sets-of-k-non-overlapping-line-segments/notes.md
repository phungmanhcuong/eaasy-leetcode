## The task

There are `n` points on a line, at 0, 1, …, n − 1. Draw exactly `k` segments that do not overlap (they may
share an end point). Each segment starts and ends at points and covers at least one unit. Count the ways,
modulo 10⁹ + 7.

## Background

**A small DP works**: for each point, track how many segments are finished and whether one is open. But there
is a neat formula.

**The trick: make shared end points separate.** Segments may touch, so the `2k` end points are not always
different. Add one extra point after each of the first `k − 1` segment ends: now there are `n + k − 1`
points, and the `2k` end points are always **different**. Going back is just as easy (remove the extra
points). So every set of segments matches exactly one way to **choose `2k` points out of `n + k − 1`**:

```text
answer = C(n + k − 1, 2k)
```

**Example.** `n = 4, k = 2`: `C(5, 4) = 5`.

**Computing it modulo a prime.** Use factorials and modular inverses (Java), or exact big numbers and reduce
at the end (Python).

## Approaches

### 1. Stretching each segment end gives a one-to-one match with choosing 2k points out of n + k - 1, so the answer is C(n + k - 1, 2k)

**Complexity.** O(n + k) for the factorials, plus O(log p) for each inverse.

<!-- code: binomial_formula -->

## The general form

*Counting arrangements: look for a one-to-one match with a simple choice ("stars and bars").*

- 1621 Number of Sets of K Non-Overlapping Line Segments.
- 62 Unique Paths.
- 1641 Count Sorted Vowel Strings.

## Edge cases

- `k = n − 1` (only one way: every unit is its own segment).
- `k = 1`.

## Related problems

- 62, 1641.
