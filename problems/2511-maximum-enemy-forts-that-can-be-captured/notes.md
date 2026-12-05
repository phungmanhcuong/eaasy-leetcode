## The task

`1` is your fort, `0` an enemy fort, `−1` an empty spot. Your army can march from one of your forts to an empty spot,
passing only over enemy forts, and captures all of them. Return the most enemy forts one march can capture.

## Background

**A march runs between a `1` and a `−1`** with only `0`s in between. Walk the array remembering the last non-zero
position; when the next non-zero value is the opposite kind, the gap between them counts.

## Approaches

### 1. Walk the forts remembering the last non-empty one; when the next non-empty fort is the opposite kind (1 and -1), the empty cells between them can all be captured

**Complexity.** O(n).

<!-- code: between_forts -->

## The general form

*Stretches between two kinds of markers: remember the last marker seen.*

- 2511 Maximum Enemy Forts That Can Be Captured.
- 2315 Count Asterisks.

## Edge cases

- No fort of yours, or no empty spot (0).

## Related problems

- 2315.
