## The task

Return the base-7 representation of an integer as a string (with a minus sign for negative numbers).

## Background

**Base conversion by repeated division.** A number is `d_k·7ᵏ + … + d₁·7 + d₀`. The last digit is the
remainder modulo 7; dividing by 7 drops it and shifts the others down. Repeating yields the digits from the
least significant to the most significant: collect them and reverse.

```text
100 = 14·7 + 2   →  digit 2
 14 =  2·7 + 0   →  digit 0
  2 =  0·7 + 2   →  digit 2          reversed: "202"
```

**Three details.**

- **Zero** produces no digits in the loop: return `"0"` explicitly.
- **Negative numbers.** Convert the absolute value and prepend the sign. Dividing a negative number directly is
  language-dependent: Java truncates towards zero (remainders can be negative), Python floors (remainders are
  never negative, and `−1 // 7` is `−1`, so the loop would not even terminate on `n > 0` logic adapted naively).
  Handling the sign separately avoids both behaviours.
- **Digit order.** Digits appear lowest first; reverse once at the end.

The method works for any base 2 … 10 as written, and beyond with a digit alphabet (`"0123456789abcdef"`).
Bases that are powers of two can use shifts and masks instead (problem 405), which also gives two's complement
for free.

## Approaches

### 1. Divide by 7 repeatedly and collect the remainders

**Complexity.** O(log₇ |num|) digits.

<!-- code: repeated_division -->

## The general form

See the base-conversion table in [problem 405](../0405-convert-a-number-to-hexadecimal/README.md).

- 504 Base 7 (the plain algorithm).
- 405 Convert a Number to Hexadecimal (bit groups, two's complement).
- 168 Excel Sheet Column Title, 171 (a base without a zero digit).
- 1017 Convert to Base -2 (a negative base).
- 2396 Strictly Palindromic Number, 1837 Sum of Digits in Base K (use the digits).

## Edge cases

- 0.
- Negative numbers.
- Exact powers of 7 (a 1 followed by zeros).

## Related problems

- 405 Convert a Number to Hexadecimal, 168 Excel Sheet Column Title, 1837 Sum of Digits in Base K, 67 Add Binary.
