## The task

Start at index 0 and move only to the right, visiting some indexes. You gain each visited number. Each move between numbers of
different parity (even/odd) costs `x`. Return the best score.

## Background

**Only the last parity matters.** Keep two values: the best score of a path ending on an even number, and one ending on an odd
number. A new number extends the path ending on the same parity for free, or the other one at cost `x`. Skipping a number is
allowed, so the best only gets updated if the new path is better.

## Approaches

### 1. Keep the best score of a path that ends on an even number and one that ends on an odd number; each new number extends the same-parity best for free or the other one paying x

**Complexity.** O(n).

<!-- code: best_by_parity -->

## The general form

*Moves with a cost that depends on a small property: DP with one state per property value.*

- 2786 Visit Array Positions to Maximize Score.
- 1911 Maximum Alternating Subsequence Sum.

## Edge cases

- All the same parity (take everything).

## Related problems

- 1911.
