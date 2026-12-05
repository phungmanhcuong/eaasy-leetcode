## The task

Same as [problem 2829](../2829-determine-the-minimum-sum-of-a-k-avoiding-array/README.md), with `n` and `target` up to 10⁹:
pick `n` different positive integers, no two adding up to `target`, with the smallest sum (modulo 10⁹ + 7).

## Background

**Take the lower half, then jump.** Use `1 … target / 2`, then `target, target + 1, …`. With huge `n` we cannot loop, so add
each part with the formula `1 + 2 + … + m = m(m + 1) / 2`. The total is below 10¹⁹, so it fits in a 64-bit integer before
taking the remainder.

## Approaches

### 1. Same idea as 2829: take 1 up to target / 2, then continue from target upwards; add both parts with the formula for a range sum, modulo 10^9 + 7

**Complexity.** O(1).

<!-- code: two_ranges -->

## The general form

See [problem 2829](../2829-determine-the-minimum-sum-of-a-k-avoiding-array/README.md).

- 2834 Find the Minimum Possible Sum of a Beautiful Array.
- 2829 Determine the Minimum Sum of a k-avoiding Array.

## Edge cases

- Huge `n` (formula, not a loop).

## Related problems

- 2829.
