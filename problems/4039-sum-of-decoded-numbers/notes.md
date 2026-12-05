## The task

Each number hides two numbers: its last digit is a width `w`; the other digits are split after the first `w` digits into `x` and `y`. Return the sum of
`x^y` over all numbers, modulo 10⁹ + 7.

## Background

**Split with text.** Take `v mod 10` as the width, write `v / 10` as text, and cut it after `w` characters.

**Big powers.** `y` can be up to 10⁹, so use fast modular exponentiation (square and multiply).

## Approaches

### 1. The last digit is the width w; the rest is split after its first w digits into x and y; add x to the power y with fast modular exponentiation

**Complexity.** O(n log y).

<!-- code: split_and_power -->

## The general form

*Decode, then compute a power mod a prime with fast exponentiation.*

- 4039 Sum of Decoded Numbers.
- 50 Pow(x, n).

## Edge cases

- `x` divisible by 10⁹ + 7 is impossible here (`x < 10⁹`), so no zero bases appear.

## Related problems

- 50, 372.
