## The task

Return the largest prime number on either diagonal of a square matrix, or 0.

## Background

**Check each diagonal number for being prime** (trial division up to its square root) and keep the largest.

## Approaches

### 1. Look at the numbers on both diagonals and keep the largest prime among them (0 if none)

**Complexity.** O(n · √max).

<!-- code: diagonal_primes -->

## The general form

*Diagonals of a square: `nums[i][i]` and `nums[i][n − 1 − i]`.*

- 2614 Prime In Diagonal.
- 1572 Matrix Diagonal Sum.

## Edge cases

- No primes (0).

## Related problems

- 1572.
