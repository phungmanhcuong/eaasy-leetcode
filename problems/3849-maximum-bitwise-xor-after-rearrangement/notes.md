## The task

Rearrange the bits of `t` (keep `s` fixed) to make `s XOR t` as large as possible. Return that XOR as a binary string.

## Background

**The leftmost bit matters most.** A 1 in a higher position beats any lower bits together, so go left to right and make each bit 1 when possible: put
the opposite of `s`'s bit there if `t` still has one, otherwise the other bit.

## Approaches

### 1. Count the ones and zeros of t; going from the left, give each position the bit that makes the XOR 1 (the opposite of s's bit) while any is left, otherwise the other bit

**Complexity.** O(n).

<!-- code: greedy_bits -->

## The general form

*Largest binary result: greedy from the top bit with the resources left.*

- 3849 Maximum Bitwise XOR After Rearrangement.
- 2571 Minimum Operations to Reduce an Integer to 0.

## Edge cases

- `t` all zeros (the XOR is `s`).

## Related problems

- 421.
