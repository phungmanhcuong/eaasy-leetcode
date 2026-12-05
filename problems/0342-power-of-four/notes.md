## The task

Decide whether an integer `n` is a power of four (`n = 4ˣ`, `x ≥ 0`). The follow-up asks for a solution without
loops or recursion.

## Background

**Powers of four are special powers of two.** `4ˣ = 2²ˣ`: in binary, a single 1 bit at an **even position**
(counting from 0).

```text
1 = …0001     4 = …0100     16 = …1 0000     64 = …100 0000          (bit positions 0, 2, 4, 6)
2 = …0010     8 = …1000     32 = …10 0000                             (odd positions: not powers of four)
```

So the test has two parts:

1. **exactly one bit set:** `n > 0` and `n & (n − 1) == 0` (problem 231);
2. **that bit is at an even position:** `n & 0x55555555 != 0`, where `0x55555555 = 0101…0101` selects the even
   positions.

**An arithmetic alternative for part 2:** `4ˣ mod 3 = 1` (because `4 ≡ 1 mod 3`), while `2·4ˣ mod 3 = 2`. So a
power of two is a power of four exactly when `n % 3 == 1`.

**Why problem 326's trick does not carry over.** "n divides the largest power" worked for 3 because 3 is prime.
The divisors of `4¹⁵` include 2, 8, 32, …, which are not powers of four. A mask of positions (or the mod-3
test) replaces it.

## Approaches

### 1. A power of two whose single bit is at an even position

**Complexity.** O(1).

**Choose it when** asked this question.

<!-- code: bit_mask -->

### 2. Divide by 4 while the remainder is zero

**Complexity.** O(log₄ n).

**Choose it when** you want the version that works for any base.

<!-- code: divide_loop -->

## The general form

See the table in [problem 326](../0326-power-of-three/README.md). Masks that select bit positions are a general
tool: `0x55555555` (even positions), `0xAAAAAAAA` (odd positions), `0x33333333`, `0x0F0F0F0F` (pairs, nibbles)
are the constants behind bit reversal (190) and parallel bit counting (191).

## Edge cases

- 1 (`4⁰`).
- 0 and negative numbers; the smallest integer (one bit set, but negative).
- Powers of two that are not powers of four (2, 8, 32).

## Related problems

- 231 Power of Two, 326 Power of Three, 191 Number of 1 Bits, 190 Reverse Bits.
