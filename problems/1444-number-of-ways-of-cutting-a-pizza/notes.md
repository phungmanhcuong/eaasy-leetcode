## The task

A rectangular pizza has some cells with apples. Make `k − 1` straight cuts. Each cut is horizontal (give away
the **top** part) or vertical (give away the **left** part). Every piece given away, and the last remaining
piece, must contain at least one apple. Count the ways, modulo 10⁹ + 7.

## Background

**The remaining piece is always a bottom-right corner.** Since you always give away the top or the left part,
what remains starts at some cell `(r, c)` and goes to the bottom-right corner. So the state is just
`(r, c, pieces still to make)`.

**Fast apple checks.** Precompute `apples[r][c]` = apples in the corner piece starting at `(r, c)` (a 2D
suffix sum). The part given away by a horizontal cut at row `nr` has
`apples[r][c] − apples[nr][c]` apples; similarly for a vertical cut.

**The recurrence.**

```text
ways(1 piece, r, c)  = 1 if the corner piece has an apple, else 0
ways(p pieces, r, c) = sum over cuts whose given-away part has an apple of ways(p − 1, new corner)
```

With a 50 × 50 pizza and `k ≤ 10`: about 10 · 2,500 · 100 = 2.5 million steps.

**Related 2D DP with prefix sums:** 1314 (matrix block sum), 304, 2088.

## Approaches

### 1. The remaining piece is always the bottom-right part from (r, c); ways[k][r][c] tries every cut whose cut-off part has an apple, using 2D suffix counts

**Complexity.** O(k · rows · cols · (rows + cols)) time.

<!-- code: dp_cut_remaining -->

## The general form

*Repeated cuts that always leave the same kind of shape: DP over that shape's corner, with prefix sums for
fast checks.*

- 1444 Number of Ways of Cutting a Pizza.
- 1314 Matrix Block Sum.
- 304 Range Sum Query 2D - Immutable.

## Edge cases

- No apple at all (0).
- More pieces than apples (0).
- `k = 1`.

## Related problems

- 1314, 304.
