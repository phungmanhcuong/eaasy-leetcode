## The task

Count the values `x` in `arr1` that are **farther than `d`** from **every** value in `arr2` (that is,
`|x − y| > d` for all `y`).

## Background

**Rephrase:** `x` counts when no value of `arr2` lies in the window `[x − d, x + d]`.

**Sort `arr2` and look up the window.** Binary search finds the first value `≥ x − d`. If there is none, or
it is already `> x + d`, the window is empty and `x` counts. O(log n) per value instead of checking all of
`arr2`.

**Related:** 2300 (successful pairs: count with binary search), 1170, 658 (closest elements).

## Approaches

### 1. Sort arr2; for each value of arr1 find the nearest arr2 values by binary search and check they are farther than d

**Complexity.** O((m + n) log n).

<!-- code: sort_and_search -->

## The general form

*"Is anything within distance d?": sort, then binary search the window.*

- 1385 Find the Distance Value Between Two Arrays.
- 2300 Successful Pairs of Spells and Potions.
- 658 Find K Closest Elements.

## Edge cases

- A distance of exactly `d` (too close).
- `d = 0`.
- Negative values.

## Related problems

- 2300, 658.
