## The task

A sequence of `m` indexes into `nums` is *magical* if `2^seq[0] + 2^seq[1] + … ` has exactly `k` bits set. Its value is the product of the
`nums[seq[i]]`. Return the sum of the values of all magical sequences, modulo 10⁹ + 7.

## Background

**Only the counts matter.** If index `i` is used `c_i` times, the sum is `Σ c_i · 2^i` and the value is `Π nums[i]^c_i`. The number of sequences
with those counts is `m! / Π c_i!`.

**Read the sum like adding in binary.** Go through the indexes from 0 up, as binary digits. At index `i`, add `c_i` to the carry; the lowest bit of
that is digit `i` of the sum, and the rest carries on. At the end, the leftover carry adds its own set bits.

**DP state:** (indexes used so far, carry, set bits so far), holding the total of `Π nums^c / c!`. Multiply by `m!` at the end.

## Approaches

### 1. A sequence only matters through how many times each index is used; go through the indexes as binary digits, choosing a count c for each (weight nums^c / c!), adding it to the carry and reading off one bit; at the end the leftover carry adds its own bits; multiply by m! for the orders

**Complexity.** O(n · m³ · k).

<!-- code: bits_with_carry -->

## The general form

*Conditions on the bits of a sum of powers of two: DP digit by digit with a carry.*

- 3539 Find Sum of Array Product of Magical Sequences.
- 2827 Number of Beautiful Integers in the Range.

## Edge cases

- A carry that is still left after the last index.

## Related problems

- 2827.
