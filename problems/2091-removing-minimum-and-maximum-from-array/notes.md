## The task

Numbers are all different. One deletion removes the first or the last number. Return the fewest deletions to remove
both the smallest and the largest number.

## Background

**Only three plans make sense.** Let the two targets sit at positions `i ≤ j`.

- Delete from the front until both are gone: `j + 1`.
- Delete from the back until both are gone: `n − i`.
- Take the left one from the front and the right one from the back: `(i + 1) + (n − j)`.

## Approaches

### 1. With the minimum and maximum at positions i <= j: delete both from the front (j + 1), both from the back (n - i), or one from each side (i + 1 + n - j); take the smallest

**Complexity.** O(n).

<!-- code: three_ways -->

## The general form

*Removing from both ends: only a few ways to split the work between the ends.*

- 2091 Removing Minimum and Maximum From Array.
- 1423 Maximum Points You Can Obtain from Cards.

## Edge cases

- One number (1).

## Related problems

- 1423.
