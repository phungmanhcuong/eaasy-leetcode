## The task

A hill is a group of equal neighbours whose closest different neighbours on both sides are lower; a valley, higher.
Count hills and valleys (a group needs different neighbours on both sides).

## Background

**Squash runs of equal numbers into one.** Equal neighbours belong to the same hill or valley. After squashing, count the
numbers that are higher than both neighbours or lower than both.

## Approaches

### 1. Equal neighbours belong to the same hill or valley, so compare each number with the last different number on its left and the next different one on its right; count the runs that are higher or lower than both

**Complexity.** O(n).

<!-- code: skip_equal_neighbours -->

## The general form

*Peaks with flat tops: collapse equal runs first.*

- 2210 Count Hills and Valleys in an Array.
- 162 Find Peak Element.

## Edge cases

- Flat runs.
- A run at the very edge (it has no neighbour on one side).

## Related problems

- 162.
