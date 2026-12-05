## The task

Find a number `x` such that exactly `x` numbers in the array are at least `x`. Return it, or −1. (If it
exists, it is unique.)

## Background

**Only `x` from 0 to `n` can work**, since at most `n` numbers can be at least `x`. With `n ≤ 100`, simply
try each `x` and count.

**Faster:** sort in decreasing order; `x` works when the `x`-th largest number is at least `x` and the
`(x + 1)`-th is smaller than `x` (the same idea as the h-index, 274).

## Approaches

### 1. x can only be 0..n; for each x count the numbers that are at least x

**Complexity.** O(n²) time, O(1) space.

<!-- code: count_for_each_x -->

## The general form

*"x items are at least x": the h-index idea.*

- 1608 Special Array With X Elements Greater Than or Equal X.
- 274 H-Index.

## Edge cases

- All zeros (−1).
- One large number (`x = 1`).

## Related problems

- 274.
