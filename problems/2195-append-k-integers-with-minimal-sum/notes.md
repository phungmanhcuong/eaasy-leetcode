## The task

Add `k` different positive integers that are not already in `nums`, so that their sum is as small as possible. Return
that sum.

## Background

**Use the smallest missing numbers.** Going up from 1, every number not in the array is free to use. The free numbers
come in runs between the array's (sorted, distinct) values.

**Sum a whole run at once.** A run of `t` consecutive numbers starting at `a` sums to `(a + (a + t − 1)) · t / 2`. Since
`k` can be 10⁸, looping over single numbers would be too slow. The sums need 64 bits.

## Approaches

### 1. Use the smallest numbers not in the array: go through the sorted distinct numbers and fill the gap before each one (a run of consecutive numbers, summed with a formula) until k numbers are used

**Complexity.** O(n log n).

<!-- code: fill_gaps -->

## The general form

*Smallest missing numbers: sort, walk the gaps, sum each gap with the arithmetic-series formula.*

- 2195 Append K Integers With Minimal Sum.
- 1539 Kth Missing Positive Number.

## Edge cases

- Duplicates in `nums`.
- A huge `k`.

## Related problems

- 1539.
