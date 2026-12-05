## The task

Reverse the order of the 32 bits of an unsigned integer: bit 0 becomes bit 31, bit 1 becomes bit 30, and so on.
The follow-up: the function is called very often; how would you make it faster?

## Background

**Bit by bit.** Reversing bits is reversing digits (problem 7) in base 2: repeatedly take the lowest bit of the
input (`n & 1`), append it to the result (`res = res << 1 | bit`), and drop it from the input (`n >> 1`). The
loop must run exactly 32 times, even after `n` has become 0: the remaining shifts move the bits already placed
to their final positions. (Problem 7 stopped when the number ran out, because leading zeros of a decimal number
do not count; here the width is fixed.)

**Signed versus unsigned.** Java has no unsigned `int`. The 32 bits are the same; only shifts and printing
differ. Use the **unsigned** right shift `>>>`, which shifts in zeros; `>>` copies the sign bit and would smear
ones into the high bits of a negative `n`. Python integers are unbounded: a left shift never drops bits, so
results must be cut back with `& 0xFFFFFFFF` where a 32-bit register would have dropped them.

**Divide and conquer on bits.** A reversal can be done in `log₂ 32 = 5` steps, all bits in parallel: swap the two
16-bit halves; inside each half swap the two bytes; inside each byte the two nibbles; then pairs; then single
bits. Each step is two masks and two shifts.

```text
abcdefgh → efgh abcd → gh ef cd ab → h g f e d c b a          (shown for 8 bits: 3 steps)
```

This is the same recursion as reversing an array by "swap the halves, then reverse each half", unrolled. The
masks `0x55555555`, `0x33333333`, `0x0f0f0f0f`, `0x00ff00ff` (alternating blocks of 1, 2, 4, 8 bits) are the
standard toolkit for word-parallel bit tricks; the population count of problem 191 uses the same ones.

**The follow-up.** For many calls, precompute the reversal of every **byte** (a table of 256 entries) and combine
four lookups; or use the 5-step version, which is branch-free. `Integer.reverse` in Java is the 5-step method.

## Approaches

### 1. Move the bits across one at a time

**Complexity.** 32 iterations: O(1) for a fixed width.

**Choose it when** asked this question.

<!-- code: bit_by_bit -->

### 2. Swap halves, quarters, … with masks (5 steps)

**Complexity.** 5 steps of constant work, no loop.

**Choose it when** the follow-up is asked.

<!-- code: swap_halves -->

## The general form

*Word-parallel bit manipulation: process all bits at once with masks and shifts.*

- 190 Reverse Bits, 191 Number of 1 Bits (count by adding neighbouring fields), 338 Counting Bits.
- 231 Power of Two (`n & (n − 1) == 0`), 342 Power of Four (plus a mask of even positions).
- 201 Bitwise AND of Numbers Range (common prefix), 461 Hamming Distance (XOR, then count).
- 7 Reverse Integer: the same loop in base 10 with an overflow check.

## Edge cases

- 0 and all ones.
- The lowest bit set (the result's highest bit: negative as a Java `int`).
- Inputs with the highest bit set (Java receives a negative `int`; `>>>` is required).

## Related problems

- 191 Number of 1 Bits, 7 Reverse Integer, 338 Counting Bits, 2 / 67 digit-wise arithmetic.
