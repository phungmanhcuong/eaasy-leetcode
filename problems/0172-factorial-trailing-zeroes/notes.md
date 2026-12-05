## The task

Return the number of zeros at the end of `n!` (n factorial). The follow-up asks for logarithmic time.

## Background

**Do not compute the factorial.** `10000!` has more than 35 000 digits. The question is about its **prime
factorisation**, not its value.

**A trailing zero is a factor 10 = 2 × 5.** The number of trailing zeros is the number of times 10 divides `n!`,
which is `min(number of factors 2, number of factors 5)`. Factors of 2 are plentiful (every second number is
even), factors of 5 are rarer, so the answer is **the number of factors 5 in 1 · 2 · … · n**.

**Counting the factors of 5 (Legendre's formula).**

- every multiple of 5 contributes one factor: ⌊n/5⌋ of them;
- every multiple of 25 contributes one **more** (it has two): ⌊n/25⌋;
- every multiple of 125 one more again: ⌊n/125⌋; and so on.

```text
zeros(n) = ⌊n/5⌋ + ⌊n/25⌋ + ⌊n/125⌋ + …
```

For any prime `p`, the exponent of `p` in `n!` is `Σ ⌊n / pᵏ⌋`. The loop computes it by dividing `n` by 5
repeatedly and adding the quotients, which avoids forming the powers (and any overflow in them).

Typical mistake: counting only ⌊n/5⌋, which is wrong from n = 25 on (25! has 6 trailing zeros, not 5).

## Approaches

### 1. Count the factors of 5 in 1..n: n/5 + n/25 + n/125 + …

**Complexity.** log₅ n steps: O(log n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: count_fives -->

### 2. Add the factors of 5 of every multiple of 5

Go through 5, 10, 15, … and count how often each is divisible by 5.

**Complexity.** O(n) time. The direct translation of the argument, and the reference for the formula.

<!-- code: per_number -->

## The general form

*Questions about a huge product answered through its prime factors:*

- 172 Factorial Trailing Zeroes: exponent of 5 in n!.
- 793 Preimage Size of Factorial Zeroes Function: the function above is monotone; binary search on `n`.
- Trailing zeros of n! in base b: factorise `b`, apply Legendre's formula per prime, take the minimum of
  `exponent / multiplicity`.
- 2 / 5 counting in products of array elements or grid paths (2245 Maximum Trailing Zeros in a Cornered Path):
  track the counts of 2 and 5 instead of the product.
- Binomial coefficients modulo a prime (Kummer's and Lucas' theorems) rest on the same formula.

## Edge cases

- n = 0 (0! = 1: no zeros) and n < 5.
- Powers of 5: 25, 125, 625 add several factors at once.

## Related problems

- 793 Preimage Size of Factorial Zeroes Function, 233 Number of Digit One, 204 Count Primes, 263 Ugly Number.
