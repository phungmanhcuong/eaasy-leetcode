## The task

Can `n` be written as a sum of **different** powers of three (1, 3, 9, 27, …)?

## Background

**Look at `n` in base 3.** Base 3 writes `n` as a sum of powers of three, each used 0, 1 or 2 times. Using
each power at most once means every base-3 digit is 0 or 1. So check that no digit is 2.

## Approaches

### 1. Write n in base 3; it is a sum of distinct powers of three exactly when every digit is 0 or 1

**Complexity.** O(log n).

<!-- code: base_three -->

## The general form

*"Sum of distinct powers of b": check the base-b digits.*

- 1780 Check if Number is a Sum of Powers of Three.
- 326 Power of Three.

## Edge cases

- `n = 2` (would need 1 twice).

## Related problems

- 326.
