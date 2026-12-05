## The task

`k` is *sortable* if `k` divides `n` and, after cutting the array into blocks of length `k` and rotating each block as you like, the array is sorted.
Return the sum of the sortable `k`.

## Background

**Each block must become its part of the sorted array.** Rotation keeps a block's numbers, so block `j` must hold exactly the `j`-th block of the
sorted array.

**When is a block a rotation of a sorted block?** Read it in a circle (the last number wraps to the first). A rotation of a sorted list has at most
one place where the numbers drop. Start right after that drop and compare with the sorted block. With no drop, all numbers are equal.

**Divisors.** Check every divisor `k` of `n`; there are at most 128 of them for `n ≤ 10⁵`, and each check is O(n).

## Approaches

### 1. For each divisor k of n, each block of length k must become the matching block of the sorted array by rotation alone: the block may have at most one 'drop' when read in a circle, and starting right after the drop it must equal the sorted block

**Complexity.** O(n · d(n)), where `d(n)` is the number of divisors.

<!-- code: rotation_per_block -->

## The general form

*"Is this a rotation of a sorted list?": at most one drop in a circle.*

- 3886 Sum of Sortable Integers.
- 1752 Check if Array Is Sorted and Rotated.

## Edge cases

- `k = n` (one block).
- `k = 1` (only works if already sorted).

## Related problems

- 1752.
