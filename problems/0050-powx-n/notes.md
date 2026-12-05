## The task

Compute `x` raised to the integer power `n`, where `n` covers the whole signed 32-bit range.

## Background

**Exponentiation by squaring.** Multiplying `x` by itself `n` times takes up to 2³¹ steps. But powers can be
reused:

```text
x^n = (x^(n/2))^2            n even
x^n = (x^((n-1)/2))^2 · x    n odd
```

Each step halves the exponent: about log₂ n multiplications (31 at most) instead of n.

**The binary view.** Write `n` in binary, for example 13 = 1101₂ = 8 + 4 + 1. Then `x¹³ = x⁸ · x⁴ · x¹`. Square
`x` repeatedly to get `x, x², x⁴, x⁸, …` and multiply into the result the ones whose bit is set. This is the
iterative form and needs no stack.

The idea is not about numbers. It works for anything with an **associative** multiplication: integers modulo m
(372, RSA and Diffie-Hellman use it), matrices (Fibonacci in O(log n)), permutations, and with "addition" in
place of multiplication it is the doubling method of problem 29.

**Details.** A negative exponent is the reciprocal: `x⁻ⁿ = (1/x)ⁿ`. Negating `n` overflows a 32-bit integer when
`n = −2³¹`; use a 64-bit variable, or peel off one factor first.

## Approaches

### 1. Square and multiply, bit by bit

**Complexity.** One iteration per bit of the exponent: O(log n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: iterative -->

### 2. Recursion on n / 2

Compute the half power **once**, then square it. Calling the function twice (`myPow(x, n/2) * myPow(x, n/2)`)
would bring the cost back to O(n).

**Complexity.** O(log n) time, O(log n) stack.

**Choose it when** the recursive identity is what you want to show.

<!-- code: recursive -->

## The general form

*Apply an associative operation n times in O(log n) steps:*

- 50 Pow(x, n): real multiplication.
- 372 Super Pow, modular inverse by Fermat: multiplication modulo m.
- 509 Fibonacci, 70 Climbing Stairs, 1220 Count Vowels Permutation for huge n: 2 × 2 or k × k matrix powers.
- 29 Divide Two Integers: doubling with addition.
- 1483 Kth Ancestor of a Tree Node: "jump 2ᵏ steps" tables (binary lifting).

## Edge cases

- `n = 0` (result 1, also for `x = 0`).
- Negative `n`, in particular −2³¹.
- Negative base with odd and even exponents.
- Results that underflow to 0.

## Related problems

- 29 Divide Two Integers, 69 Sqrt(x), 372 Super Pow, 509 Fibonacci Number.
