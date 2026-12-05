## The task

A rotation is *good* if the sum of its first half is bigger than the sum of its second half. Count the good rotations.

## Background

**Only the first half matters.** The second half is the total minus the first half, so a rotation is good when `2 · (first half) > total`.

**Slide around the circle.** The first half of the rotation starting at `r` is the `n/2` numbers from `r`, wrapping around. Moving to `r + 1` drops
`nums[r]` and adds `nums[r + n/2]`.

## Approaches

### 1. A rotation is good when its first half sums to more than half the total; slide a window of length n/2 around the circle and count the starts where 2 * window > total

**Complexity.** O(n).

<!-- code: half_window -->

## The general form

*Every rotation's window sum: slide once around the circle.*

- 4044 Count Good Cyclic Rotations.
- 1423 Maximum Points You Can Obtain from Cards.

## Edge cases

- Halves with equal sums (not good).

## Related problems

- 1423.
