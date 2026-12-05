## The task

Decide whether the binary representation of a positive integer has alternating bits: no two adjacent bits are
equal.

## Background

**The direct way** walks through the bits from the lowest, comparing each with the previous one: `n & 1`
extracts a bit, `n >>= 1` moves on. O(number of bits).

**The bit trick: compare all neighbours at once.** Shifting `n` right by one aligns every bit with its left
neighbour; XOR marks the positions where they **differ**:

```text
n        = 1 0 1 0 1
n >> 1   = 0 1 0 1 0
x = XOR  = 1 1 1 1 1          all ones  ⇔  every pair of neighbours differs
```

So `n` alternates exactly when `x` consists only of ones (the highest bit of `n` is compared with a zero above
it and always gives 1).

**Testing "all ones".** A number of the form `0…011…1` plus 1 is a power of two `0…100…0`, which shares no bit
with it: `x & (x + 1) == 0`. (The sibling of the power-of-two test `x & (x − 1) == 0` from problem 231.)

**Overflow corner.** For the 31-bit pattern `0101…01`, `x` is `2³¹ − 1` and `x + 1` overflows to the minimum
int in Java; the AND is still 0, so the test remains correct.

**Idioms worth keeping:**

| Expression | Meaning |
|---|---|
| `x & (x − 1)` | clear the lowest set bit (0 ⇔ power of two or zero) |
| `x & (x + 1)` | 0 ⇔ x is a block of ones from bit 0 |
| `x & −x` | isolate the lowest set bit |
| `n ^ (n >> 1)` | where neighbouring bits differ (also the Gray code of n, problem 89) |

## Approaches

### 1. n XOR (n >> 1) must be all ones: test x & (x + 1) == 0

**Complexity.** O(1).

**Choose it when** you can explain both steps.

<!-- code: xor_shift -->

### 2. Compare each bit with the next one

**Complexity.** O(log n).

**Choose it when** asked this question plainly.

<!-- code: compare_adjacent_bits -->

## The general form

*Properties of neighbouring bits via a shifted copy:*

- 693 Binary Number with Alternating Bits (`n ^ (n >> 1)` all ones).
- 89 Gray Code (`n ^ (n >> 1)` as the code).
- 600 Non-negative Integers without Consecutive Ones (`n & (n >> 1) == 0`; counting needs digit DP).
- 231 Power of Two, 342 Power of Four (single-bit tests).
- 868 Binary Gap (distances between set bits).

## Edge cases

- 1 (a single bit alternates trivially).
- Patterns starting with 1 and ending with 0 or 1 (`1010`, `101`).
- All ones (`7`, `2³¹ − 1`).

## Related problems

- 231 Power of Two, 89 Gray Code, 191 Number of 1 Bits, 600.
