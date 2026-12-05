## The task

Convert a 32-bit integer to its hexadecimal representation (lowercase, no leading zeros). Negative numbers use
**two's complement**. Library conversion functions are not allowed.

## Background

**Hexadecimal is binary read four bits at a time.** 16 = 2⁴, so each hex digit corresponds to exactly one group
of four bits (a *nibble*):

```text
26 = 0001 1010₂ = 1 a₁₆
```

No division is needed: mask the lowest four bits (`num & 15`) to get a digit, shift right by four, repeat.
Digits come out lowest first; reverse at the end.

**Two's complement means: do nothing special.** A negative `int` already *is* its two's complement bit pattern
in memory (`−1` is 32 one bits). Reading that pattern four bits at a time gives `ffffffff` directly. The only
care needed is in the shift:

- **Java:** `>>` is an *arithmetic* shift that copies the sign bit in from the left; a negative number would
  never become 0 and the loop would not end. `>>>` is the *logical* (unsigned) shift that brings in zeros.
- **Python:** integers are unbounded and negative numbers behave as if they had infinitely many leading ones.
  First reduce to the 32-bit pattern with `num & 0xFFFFFFFF`, which yields the non-negative number with the same
  low 32 bits.

**Why the division method is awkward.** The school method (`num % 16`, `num / 16`) works for non-negative
numbers; for negative ones the remainder and quotient follow language-specific sign rules and do not produce
the two's complement digits. Working on the bit pattern avoids the issue.

**Zero** has no digits by the loop's logic and must be returned explicitly.

## Approaches

### 1. Take 4 bits at a time with a mask and an unsigned shift

**Complexity.** At most 8 iterations: O(1).

<!-- code: four_bits_at_a_time -->

## The general form

*Base conversion:*

| Problem | Base | Note |
|---|---|---|
| 405 Convert a Number to Hexadecimal | 16 | bit groups; two's complement for negatives |
| 504 Base 7 | 7 | repeated division; sign handled separately |
| 168 Excel Sheet Column Title | 26, without a zero digit | subtract 1 before each division |
| 1017 Convert to Base -2 | −2 | adjust the remainder to be non-negative |
| 67 Add Binary, 190 Reverse Bits | 2 | bit by bit |

## Edge cases

- 0.
- −1 (all digits `f`) and the smallest integer (`80000000`).
- Hex digits that are zero in the middle of the number.

## Related problems

- 504 Base 7, 168 Excel Sheet Column Title, 190 Reverse Bits, 191 Number of 1 Bits.
