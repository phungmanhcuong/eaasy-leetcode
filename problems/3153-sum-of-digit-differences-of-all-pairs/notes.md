## The task

All numbers have the same number of digits. For every pair of numbers, count the positions where their digits differ. Return the sum over
all pairs.

## Background

**Each digit position on its own.** At one position, the pairs that differ are all pairs minus the pairs with the same digit. Counting how
many numbers have each digit gives the "same" pairs directly.

## Approaches

### 1. Handle each digit position on its own: count how many numbers have each digit there; pairs that differ there are all pairs minus pairs with the same digit

**Complexity.** O(n · d).

<!-- code: per_position -->

## The general form

*Sum over all pairs of a per-position difference: count per position, use "all pairs minus equal pairs".*

- 3153 Sum of Digit Differences of All Pairs.
- 477 Total Hamming Distance.

## Edge cases

- All numbers equal (0).

## Related problems

- 477.
