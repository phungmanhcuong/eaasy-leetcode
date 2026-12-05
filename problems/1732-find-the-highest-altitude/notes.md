## The task

A biker starts at height 0; `gain[i]` is the change in height between point `i` and `i + 1`. Return the
highest point reached.

## Background

**Running sum, keep the maximum.** Remember to count the starting height 0.

## Approaches

### 1. Add the gains one by one and keep the highest height reached (starting at 0)

**Complexity.** O(n) time, O(1) space.

<!-- code: running_height -->

## The general form

*Highest point of a walk: the maximum prefix sum.*

- 1732 Find the Highest Altitude.
- 1480 Running Sum of 1d Array.

## Edge cases

- Only going down (0).

## Related problems

- 1480.
