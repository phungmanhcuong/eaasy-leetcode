## The task

A subsequence is *effective* if removing it from the array makes the bitwise OR of what is left strictly smaller than the OR of the whole array.
Count the effective subsequences, modulo 10⁹ + 7.

## Background

**When does the OR drop?** Exactly when some bit of the total OR disappears, that is, when the removed set takes every number that has that bit.

**Inclusion–exclusion over bits.** For a group `B` of bits, the sets that take every holder of all of them are: those holders are forced in, and every
other number (one with none of `B`'s bits) is free, giving `2^(count of such numbers)` sets. Add these over groups of odd size and subtract over groups
of even size.

**Counting "numbers with none of these bits".** A sum-over-subsets table gives, for every mask, how many numbers have all their OR-bits inside it; use
the mask of the remaining bits. The OR has at most about 20 bits.

## Approaches

### 1. Removing a set lowers the total OR exactly when it takes every number that has some bit of the OR; count those sets with inclusion-exclusion over groups of bits, where a sum-over-subsets table gives how many numbers avoid a group

**Complexity.** O(n + B · 2^B).

<!-- code: bits_inclusion_exclusion -->

## The general form

*"At least one condition holds" over a few bits: inclusion–exclusion, with sum-over-subsets counts.*

- 3757 Number of Effective Subsequences.
- 1879 Minimum XOR Sum of Two Arrays.

## Edge cases

- All numbers 0 (nothing can drop: 0).

## Related problems

- 3670.
