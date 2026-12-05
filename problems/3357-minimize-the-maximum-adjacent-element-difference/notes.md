## The task

Some numbers are missing (−1). Choose one pair of positive numbers `(x, y)` and replace every −1 with `x` or `y`. Make the largest difference
between neighbours as small as possible.

## Background

**Binary search the answer `d`.** If the largest difference can be at most `d`, it can also be at most anything bigger.

**Which `x` and `y`?** Look at the known numbers next to a gap. The smallest of them, `lo`, must be within `d` of `x` or `y`, and so must the
biggest, `hi`. So the best choice is `x = lo + d` (as high as possible while still near `lo`) and `y = hi − d` (as low as possible while still
near `hi`). That keeps both values as useful as possible for everything in between.

**Checking a gap.** For each run of −1s with known neighbours `a` and `b`:

- one value (`x` or `y`) may fill the whole run if it is within `d` of both neighbours;
- a run of at least 2 cells may also start with one value and switch to the other, if `x` and `y` are within `d` of each other.

Differences between two known neighbours cannot change, so they set a lower limit for `d`.

## Approaches

### 1. Binary search the answer d; the smallest number next to a gap must be within d of one fill value, so x = (that smallest) + d and y = (the biggest such number) - d are the best choices; then check every gap: one cell must fit both neighbours with x or y, longer gaps may also go from x to y

**Complexity.** O(n log V).

<!-- code: search_with_two_values -->

## The general form

*"Fill the blanks to minimise the largest jump": binary search the jump, then choose the fill values greedily and check each blank run.*

- 3357 Minimize the Maximum Adjacent Element Difference.
- 1552 Magnetic Force Between Two Balls.

## Edge cases

- All numbers missing (0).
- Gaps at either end.

## Related problems

- 1552.
