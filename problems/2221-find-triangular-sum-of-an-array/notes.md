## The task

Repeatedly replace the array by the sums of neighbouring pairs, each taken mod 10, until one digit is left. Return it.

## Background

**With at most 1,000 numbers, simulating is fine** (about 500,000 additions). The rows can be written over the same
array, since each new value only needs values to its right.

(The result equals `Σ C(n − 1, i) · nums[i]` mod 10, a row of Pascal's triangle, but computing that mod 10 is fiddly.)

## Approaches

### 1. Replace the array by the sums of neighbouring pairs (mod 10) until one number is left

**Complexity.** O(n²).

<!-- code: shrink_rows -->

## The general form

*Pyramids of pairwise sums: simulate row by row, or use binomial coefficients.*

- 2221 Find Triangular Sum of an Array.
- 118 Pascal's Triangle.

## Edge cases

- One number.

## Related problems

- 118.
