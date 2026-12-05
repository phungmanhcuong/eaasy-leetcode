## The task

Two strings denote non-negative rational numbers, possibly with a repeating part in parentheses
(`"0.1(6)"` = 0.1666…). Decide whether they denote the same number.

## Background

**Compare exact fractions, not digits.** The same number has many spellings (`0.5 = 0.50 = 0.4(9)`,
`0.(52) = 0.5(25)`), so comparing strings or truncated floating-point values is fragile. Every such string is
a rational number: convert it to a fraction in lowest terms.

**Three parts:** `integer . nonRepeating ( repeating )`.

```text
value = integer + nonRepeating / 10^a + repeating / (10^a · (10^b − 1))
        a = length of the non-repeating part,  b = length of the repeating block
```

**Where `10^b − 1` comes from.** A block `R` of length `b` repeated forever is a geometric series:

```text
0.RRR… = R/10^b + R/10^(2b) + … = R / (10^b − 1)            0.(6) = 6/9,   0.(52) = 52/99
```

and the non-repeating digits shift it right by `a` places.

**That is why `0.(9) = 1`:** `9 / 9`. No special case is needed.

**Number sizes.** Each part has at most 4 digits: denominators stay below `10⁴ · 9999`, numerators below
about `10¹²`: 64-bit integers suffice. Compare after reducing by the gcd (cross-multiplying could overflow).

**Alternative.** Expand the repeating block to 20 or so digits and compare as doubles with a tolerance: short,
and accepted because the inputs are short, but it relies on a numeric argument about how close two different
inputs can be.

**The inverse direction** is 166 (fraction to recurring decimal): long division with a map from remainders to
positions to find the repeating block.

## Approaches

### 1. Convert each string to an exact fraction (integer part + non-repeating part + geometric series of the repeating part) and compare

**Complexity.** O(length) time, O(1) space.

<!-- code: to_fraction -->

## The general form

*Exact arithmetic with rationals: numerator / denominator and gcd.*

- 972 Equal Rational Numbers (repeating decimal → fraction).
- 166 Fraction to Recurring Decimal (fraction → repeating decimal).
- 592 Fraction Addition and Subtraction.
- 149 Max Points on a Line (slopes as reduced fractions).
- 1447 Simplified Fractions.

## Edge cases

- `0.(9)` and `1`; `9.(9)` and `10`.
- No fractional part, or a dot with nothing after it (`"1."`).
- A repeating block of zeros.
- The same block written with a different phase (`0.(52)` vs `0.5(25)`).

## Related problems

- 166 Fraction to Recurring Decimal, 592, 1447.
