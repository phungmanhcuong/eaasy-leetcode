## The task

Compute `aᵇ mod 1337`, where `a` is a positive integer and the exponent `b` is extremely large and given as an
array of its decimal digits.

## Background

Two facts make this tractable.

**1. Reduce as you go.** `(x · y) mod m = ((x mod m) · (y mod m)) mod m`. Intermediate results never need to
grow: reduce after every multiplication. With `m = 1337` every product is below 1337² ≈ 1.8 million.

**2. The exponent can be consumed digit by digit** (Horner's rule in the exponent). If `e` is the number read so
far and `d` the next digit:

```text
a^(10·e + d) = (a^e)^10 · a^d
```

So keep `res = a^e mod m`; for each digit, raise `res` to the 10th power and multiply by `a^d`. Both powers have
tiny exponents (≤ 10). The whole computation is linear in the number of digits, and the huge exponent is never
materialised.

Each small power uses **exponentiation by squaring** (problem 50): `x^e` from the binary digits of `e`, squaring
at each step.

**The number-theory alternative: shrink the exponent.** Euler's theorem: if `gcd(a, m) = 1` then
`a^φ(m) ≡ 1 (mod m)`, so the exponent only matters modulo `φ(m)`. Here `1337 = 7 · 191` and
`φ(1337) = 6 · 190 = 1140`. The exponent modulo 1140 can be computed from the digit array (`e = (10·e + d) mod
1140`), followed by a single fast power.

The catch is the coprimality condition: `a` may be a multiple of 7 or 191. Because 1337 is **square-free**, a
stronger statement holds for every `a`: `a^(k + 1140) ≡ a^k` for all `k ≥ 1`. So use the exponent
`(b mod 1140) + 1140`, and treat `b = 0` separately. Forgetting this is the classic wrong answer of the
"Euler" solution (`7^1140 mod 1337` is not 1).

## Approaches

### 1. Process the exponent digit by digit: result = result^10 * a^digit (mod 1337)

**Complexity.** O(number of digits), with a constant number of multiplications per digit.

**Choose it when** asked this question; it needs no number theory beyond modular multiplication.

<!-- code: digit_by_digit -->

### 2. Reduce the exponent modulo 1140 (Euler / Carmichael), then one fast power

**Complexity.** O(number of digits) for the reduction, then O(log 2280) multiplications.

**Choose it when** you can state the condition under which the exponent may be reduced.

<!-- code: reduce_exponent -->

## The general form

*Powers and big numbers under a modulus:*

- 50 Pow(x, n) (fast power on reals).
- 372 Super Pow (exponent as a digit array).
- 1922 Count Good Numbers, 1808, 2550 (fast power modulo 10⁹ + 7 with exponents up to 10¹⁵).
- 1015 Smallest Integer Divisible by K, 1018 (build a huge number digit by digit, keeping only the remainder).
- Modular inverses by Fermat's little theorem (`a^(p−2) mod p`) in counting problems.

## Edge cases

- Exponent 0 (the result is 1).
- A base divisible by 7, by 191, or by 1337.
- Base 1.
- An exponent with thousands of digits.

## Related problems

- 50 Pow(x, n), 1922 Count Good Numbers, 1015 Smallest Integer Divisible by K, 43 Multiply Strings.
