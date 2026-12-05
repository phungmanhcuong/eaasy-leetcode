## The task

Count the pairs `i < j` with `|nums[i] − nums[j]| = k` (`k ≥ 1`).

## Background

**Count as you go.** A new number `x` pairs with every earlier `x − k` and every earlier `x + k`.

## Approaches

### 1. Walk the numbers; each one pairs with earlier numbers equal to x - k or x + k

**Complexity.** O(n).

<!-- code: count_partners -->

## The general form

*Pairs with a fixed difference: count partners already seen.*

- 2006 Count Number of Pairs With Absolute Difference K.
- 532 K-diff Pairs in an Array.

## Edge cases

- No pairs (0).

## Related problems

- 532.
