## The task

Decide whether an integer is a power of two (1, 2, 4, 8, …). The follow-up asks for a solution without loops or
recursion.

## Background

**In binary, a power of two is a single 1 bit.** `8 = 1000₂`, `16 = 10000₂`. So "is `n` a power of two?" is
"does `n` have exactly one set bit (and is it positive)?"

**`n & (n − 1)` clears the lowest set bit** (problem 191). If `n` has exactly one set bit, clearing it leaves 0;
if it has more, something remains:

```text
n = 16:  10000 & 01111 = 00000        n = 12:  1100 & 1011 = 1000 ≠ 0
```

**The sign check is part of the answer.** 0 has no set bit and satisfies `0 & (−1) == 0`; the most negative
`int`, `−2³¹`, has exactly one set bit in two's complement and is not a power of two. `n > 0` excludes both.

**Other constant-time forms** of the same fact:

- `n & −n == n`: the lowest set bit *is* the number.
- `Integer.bitCount(n) == 1`.
- `2³⁰ % n == 0` for positive `n`: the largest power of two in range is divisible only by powers of two. This
  "largest power is divisible exactly by the smaller powers" trick is the standard loop-free answer for powers
  of a **prime** base (problem 326, Power of Three, uses 3¹⁹).

**The general method** (divide out the base while it divides, then check for 1) works for any base and is the
honest starting point.

## Approaches

### 1. n > 0 and n & (n − 1) == 0

**Complexity.** O(1).

**Choose it when** asked this question.

<!-- code: bit_trick -->

### 2. Divide by 2 while even

**Complexity.** O(log n).

**Choose it when** the base is not 2, or as the version to derive first.

<!-- code: divide -->

## The general form

*Is n a power of b?*

| Base | Loop-free test |
|---|---|
| 2 (231) | `n > 0 and n & (n − 1) == 0` |
| 4 (342) | power of two, and the bit is at an even position: `n & 0x55555555 != 0` (or `n % 3 == 1`) |
| 3 (326) | `n > 0 and 3¹⁹ % n == 0` |
| any b | divide repeatedly, or compare with a precomputed list |

The single-bit idea also gives "largest power of two ≤ n" (the highest set bit), rounding up to a power of two
(hash-table sizes), and the low-bit steps of Fenwick trees.

## Edge cases

- 1 = 2⁰ (true).
- 0 and negative numbers (false), in particular −2³¹.
- 2³⁰, the largest power of two that fits in a signed 32-bit integer.

## Related problems

- 191 Number of 1 Bits, 326 Power of Three, 342 Power of Four, 201 Bitwise AND of Numbers Range.
