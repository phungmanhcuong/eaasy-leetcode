## The task

Count pairs `i < j` where, with `a = nums[i]` and `b = nums[j]`, both hold: `min(|a − b|, |a + b|) ≤ min(|a|, |b|)` and
`max(|a − b|, |a + b|) ≥ max(|a|, |b|)`.

## Background

**Only sizes matter.** Let `x = |a| ≤ y = |b|`. Then `{|a − b|, |a + b|}` is `{y − x, y + x}`. The second rule always holds (`y + x ≥ y`). The
first becomes `y − x ≤ x`, that is `y ≤ 2x`.

**Count with two pointers.** Sort the absolute values. For each `y`, the partners are the earlier values at least `y / 2`; a pointer moves forward as
`y` grows.

## Approaches

### 1. With x = |a| <= y = |b|, the conditions reduce to y <= 2x; sort the absolute values and, for each one, count the earlier values at least half of it with a moving pointer

**Complexity.** O(n log n).

<!-- code: within_double -->

## The general form

*Simplify the condition first (here: only absolute values matter), then count pairs with two pointers.*

- 3649 Number of Perfect Pairs.
- 2563 Count the Number of Fair Pairs.

## Edge cases

- Zeros (a 0 only pairs with another 0).

## Related problems

- 2563.
