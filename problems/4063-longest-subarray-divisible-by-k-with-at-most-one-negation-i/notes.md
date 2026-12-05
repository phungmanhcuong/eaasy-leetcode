## The task

A subarray is valid if its sum is divisible by `k`, or becomes divisible after flipping the sign of one of its elements. Return the length of the
longest valid subarray (0 if none).

## Background

**Flipping one sign.** Turning `x` into `−x` changes the sum `S` by `−2x`. So the subarray is valid when `S ≡ 0` or `S ≡ 2x (mod k)` for some element
`x` inside.

**Small input.** With at most 1000 numbers, grow every subarray from its start, keeping its sum and the set of `2x mod k` values inside.

## Approaches

### 1. Negating x changes the sum by -2x; so a subarray works when its sum is 0 mod k, or equals 2x mod k for one of its elements; grow every subarray from its start, keeping its sum and the set of 2x mod k values inside it

**Complexity.** O(n²).

<!-- code: grow_with_residues -->

## The general form

*"Divisible after one change": turn the change into a residue condition.*

- 4063 Longest Subarray Divisible by K With at Most One Negation I.
- 974 Subarray Sums Divisible by K.

## Edge cases

- Negative numbers (use a non-negative remainder).

## Related problems

- 4064, 974.
