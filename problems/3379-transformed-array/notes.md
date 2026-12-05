## The task

The array is a circle. For each index `i`, move `nums[i]` steps (right if positive, left if negative) and take the number you land on. If
`nums[i]` is 0, the result is 0, which is the same as staying put.

## Background

**Wrap around with `%`.** The landing index is `(i + nums[i]) mod n`; in Java, add `n` once more so negative values wrap correctly.

## Approaches

### 1. Each result is the number found nums[i] steps away from i around the circle: nums[((i + nums[i]) mod n + n) mod n]

**Complexity.** O(n).

<!-- code: jump_and_read -->

## The general form

*Circular indexing: `((i + step) % n + n) % n`.*

- 3379 Transformed Array.
- 1652 Defuse the Bomb.

## Edge cases

- Steps longer than the array.

## Related problems

- 1652.
