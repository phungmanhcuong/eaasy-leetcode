## The task

Return the smallest number at least `n` whose binary form is all 1s.

## Background

**Same number of bits, all set.** Any number with fewer bits is smaller than `n`, and the all-ones number with `n`'s bit count is at least `n`.

## Approaches

### 1. The smallest all-ones number that is at least n has as many bits as n: 2^(bits of n) - 1

**Complexity.** O(1).

<!-- code: all_ones -->

## The general form

*All-ones numbers: `2^b − 1`.*

- 3370 Smallest Number With All Set Bits.
- 191 Number of 1 Bits.

## Edge cases

- `n` already all ones.

## Related problems

- 191.
