## The task

Return the `n`-th smallest positive number whose binary form has exactly `k` ones. The answer is below 2⁵⁰.

## Background

**Count instead of listing.** Look at the highest bit, bit 49. Numbers with that bit at 0 and `k` ones in the 49 bits below: there are `C(49, k)` of
them, and they are all smaller than any number with that bit at 1.

- If `n ≤ C(49, k)`, the answer keeps bit 49 at 0.
- Otherwise, the answer has bit 49 set: skip those `C(49, k)` numbers (`n −= C(49, k)`) and place `k − 1` ones below.

Repeat for every bit down to bit 0.

## Approaches

### 1. Decide bits from the top: with b lower bits free and k ones still to place, C(b, k) numbers leave this bit at 0; if n is larger than that, set the bit, subtract the count and place one fewer one

**Complexity.** O(50) steps, plus a small table of binomials.

<!-- code: bit_by_bit_counting -->

## The general form

*The n-th item in sorted order: decide one position at a time, counting how many items each choice covers.*

- 3821 Find Nth Smallest Integer With K One Bits.
- 60 Permutation Sequence.

## Edge cases

- `n = 1` (the lowest `k` bits all set).

## Related problems

- 60.
