## The task

Flip bits of `n` (in its binary form, without leading zeros) so that it becomes its own reverse binary string. Return the number of flips.

## Background

**Compare with the mirror.** Every bit that differs from the bit at the mirrored position must be flipped to match the reversed string.

## Approaches

### 1. Write n in binary, reverse that bit string, and count the positions where the two differ

**Complexity.** O(log n).

<!-- code: compare_with_reverse -->

## The general form

*Compare a string with its reverse, position by position.*

- 3750 Minimum Number of Flips to Reverse Binary String.
- 190 Reverse Bits.

## Edge cases

- Palindromic binary forms (0).

## Related problems

- 190.
