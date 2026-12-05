## The task

Place two squares of the same side `k` on cells marked 1, without sharing any cell. Return the largest possible `k²` (0 if impossible).

## Background

**Where can a side-k square go?** The classic DP `best[r][c]` (largest all-ones square ending at `(r, c)`) says a side-`k` square fits with
bottom-right corner `(r, c)` when `best[r][c] ≥ k`.

**Two squares apart.** Two side-`k` squares do not overlap when their corners differ by at least `k` rows or at least `k` columns. Among all valid
corners, the largest row difference is (max row − min row), and likewise for columns. So two squares fit exactly when the valid corners span at least
`k` rows or `k` columns.

**Binary search.** If side `k` works, smaller sides work too (shrink both squares), so binary-search the largest `k`.

## Approaches

### 1. best[r][c] = side of the largest all-ones square ending at (r, c); for a side k, the squares are the cells with best >= k as bottom-right corners, and two of them can be apart exactly when those corners span at least k rows or k columns; binary-search the largest k that works

**Complexity.** O(m · n · log min(m, n)).

<!-- code: search_side -->

## The general form

*"Two non-overlapping copies": check whether the valid positions are far enough apart, then binary-search the size.*

- 4016 Maximum Area of Two Non-Overlapping Square Submatrices.
- 221 Maximal Square.

## Edge cases

- Only one usable cell (0).
- One large square of ones (two smaller squares fit inside it).

## Related problems

- 221.
