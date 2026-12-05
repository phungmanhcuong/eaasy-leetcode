## The task

A string of moves `U`, `D`, `L`, `R` starts at the origin. Remove exactly one substring of length `k`, then follow the rest. Count the different end
points you can get.

## Background

**End point = full walk − removed part.** Prefix sums of the x and y moves give the removed window's movement in O(1). Put each end point in a set.

## Approaches

### 1. The end point is the full walk minus the moves inside the removed window; prefix sums of x and y give each window's moves in O(1), and a set collects the different end points

**Complexity.** O(n).

<!-- code: remove_each_window -->

## The general form

*"Remove one window, what is left?": total minus window, with prefix sums.*

- 3694 Distinct Points Reachable After Substring Removal.
- 1658 Minimum Operations to Reduce X to Zero.

## Edge cases

- Removing the whole string (one end point: the origin).

## Related problems

- 1658.
