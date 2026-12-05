## The task

A cut is either a straight line through the centre (a diameter) or a line from the centre to the edge (a radius). Return
the fewest cuts to split a circle into `n` equal pieces.

## Background

**Even `n`:** each diameter makes two piece edges at once, so `n / 2` cuts.

**Odd `n`:** opposite piece edges never line up, so each cut makes only one edge: `n` cuts.

**`n = 1`:** no cut.

## Approaches

### 1. With an even number of pieces, each straight cut through the centre makes two of them: n / 2 cuts; with an odd number, every cut is a single radius: n cuts; one piece needs no cut

**Complexity.** O(1).

<!-- code: even_or_odd -->

## The general form

*Small geometry puzzles: check what one move can do in each case.*

- 2481 Minimum Cuts to Divide a Circle.
- 2396 Strictly Palindromic Number.

## Edge cases

- `n = 1` (0).

## Related problems

- 2396.
