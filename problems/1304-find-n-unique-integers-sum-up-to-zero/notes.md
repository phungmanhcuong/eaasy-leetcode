## The task

Return any `n` **different** integers that add up to 0.

## Background

**Pairs that cancel.** `1` and `−1`, `2` and `−2`, … each pair adds to 0 and all numbers are different.
Use `n / 2` such pairs. If `n` is odd, add a single `0`.

**Checking.** Many answers are valid: the tests check the count, that the numbers are distinct, and the sum.

## Approaches

### 1. Use pairs i and -i; add 0 when n is odd

**Complexity.** O(n).

<!-- code: plus_minus_pairs -->

## The general form

*Construct any valid answer by a simple symmetric pattern.*

- 1304 Find N Unique Integers Sum up to Zero.
- 1374 Generate a String With Characters That Have Odd Counts.

## Edge cases

- `n = 1` (`[0]`).
- Even and odd `n`.

## Related problems

- 1374.
