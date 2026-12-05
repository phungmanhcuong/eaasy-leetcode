## The task

Flip as few bits of `a` and `b` as possible so that `a OR b == c`. Return the number of flips.

## Background

**Bits are independent.** OR works bit by bit, so handle each bit position on its own:

| c's bit | a's bit, b's bit | Flips needed |
|---|---|---|
| 1 | at least one is 1 | 0 |
| 1 | both 0 | 1 (turn either on) |
| 0 | both 0 | 0 |
| 0 | one or both are 1 | one per 1 bit (turn them off) |

Add up over all bit positions.

**Bit tricks:** `x >> i & 1` reads bit `i`. The whole thing can also be done with whole-number operations:
`popcount((a | b) ^ c)` plus `popcount(a & b & ~c)` for the bits where both must be switched off.

**Related bit problems:** 461 (Hamming distance), 191, 2220 (flips to convert a number).

## Approaches

### 1. Look at each bit: if c's bit is 1, need one flip when both a and b are 0; if c's bit is 0, flip every 1 in a and b

**Complexity.** O(number of bits).

<!-- code: per_bit -->

## The general form

*Bitwise conditions: handle each bit separately.*

- 1318 Minimum Flips to Make a OR b Equal to c.
- 461 Hamming Distance.
- 2220 Minimum Bit Flips to Convert Number.

## Edge cases

- Already equal (0).
- A bit where both `a` and `b` are 1 but `c` is 0 (2 flips).

## Related problems

- 461, 2220.
