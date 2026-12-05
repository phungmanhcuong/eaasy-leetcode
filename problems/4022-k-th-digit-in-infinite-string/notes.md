## The task

Write the positive integers in blocks of ten: block `b` holds `10b` to `10b + 9` (block 0 holds just 1 to 9), forwards for even `b` and backwards for
odd `b`. Return the `k`-th digit of the result (`k` up to 10¹⁵).

## Background

**Every block after block 0 is uniform.** Its 10 numbers all have the same number of digits. Blocks whose numbers have `L` digits are `10^(L−2)` to
`10^(L−1) − 1`: that is `9 · 10^(L−2)` blocks of `10 · L` digits each.

**Skip, then zoom in.**

1. Skip block 0 (9 digits).
2. Skip whole groups of blocks with the same length until `k` lands inside one.
3. Find the block, the number inside it (counting backwards in odd blocks), and the digit inside that number.

## Approaches

### 1. Block 0 holds 1 to 9; every later block holds 10 numbers of the same length; skip whole groups of blocks with the same number length, then find the block, the number inside it (counting backwards in odd blocks), and the digit

**Complexity.** O(log k).

<!-- code: skip_blocks -->

## The general form

*The k-th digit of a long written sequence: skip whole groups with the same digit length, then index inside.*

- 4022 K-th Digit in Infinite String.
- 400 Nth Digit.

## Edge cases

- `k ≤ 9` (block 0).
- Odd blocks (written backwards).

## Related problems

- 400.
