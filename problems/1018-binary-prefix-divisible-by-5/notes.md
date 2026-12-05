## The task

For every prefix of a binary array, read as a binary number (most significant bit first), report whether it
is divisible by 5.

## Background

**Horner's rule with a modulus.** Appending a bit `b` to a number `x` gives `2x + b`. Divisibility by 5
depends only on the remainder, and remainders are compatible with `+` and `×`:

```text
r ← (2·r + b) mod 5
```

**Why the modulus is necessary.** The array has up to 10⁵ bits; the actual prefix values overflow a 64-bit
integer after 64 steps (and in Python become huge, making the loop quadratic). Carrying only the remainder
keeps every step O(1).

**A finite automaton.** The remainder is a state in `{0, 1, 2, 3, 4}`; each bit moves it by a fixed
transition. Divisibility by any `k` of a number read digit by digit is recognised by a `k`-state automaton:
the idea behind 1015 (repunits), 2575 (divisibility array), 1262 / 1363 (sums divisible by three with states
= remainders).

## Approaches

### 1. Keep the prefix value modulo 5: appending a bit doubles it and adds the bit

**Complexity.** O(n) time.

<!-- code: running_remainder -->

## The general form

See [problem 1015](../1015-smallest-integer-divisible-by-k/README.md): remainders of numbers built digit by
digit.

- 1018 Binary Prefix Divisible By 5.
- 2575 Find the Divisibility Array of a String (decimal digits, modulus m).
- 1015 Smallest Integer Divisible by K.
- 1290 Convert Binary Number in a Linked List to Integer (Horner without a modulus).

## Edge cases

- Leading zeros (the value 0 is divisible).
- Prefixes longer than 64 bits.
- A single bit.

## Related problems

- 2575, 1015, 1290.
