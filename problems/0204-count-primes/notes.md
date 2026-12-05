## The task

Return the number of prime numbers **strictly less than** `n` (n up to 5 · 10⁶).

## Background

**Testing each number separately is too slow.** A single primality test by trial division costs up to √x
divisions; for all numbers below 5·10⁶ that is in the order of 10⁹⁻¹⁰ operations.

**Turn it around: instead of asking each number "are you prime?", let each prime cross out its multiples.** This
is the **Sieve of Eratosthenes**, more than 2000 years old and still the method of choice:

```text
start with 2, 3, 4, …, n − 1 all unmarked
for p = 2, 3, 4, …:
    if p is unmarked, p is prime: mark p·p, p·p + p, p·p + 2p, … as composite
```

**Why start at p².** Every multiple `k·p` with `k < p` has a prime factor smaller than `p` and was marked when
that smaller prime was processed. This also means the outer loop needs to run only while `p² < n`; any number
still unmarked after that is prime.

**The cost.** Prime `p` crosses out about `n / p` numbers. The total, `n · (1/2 + 1/3 + 1/5 + 1/7 + …)` over the
primes up to n, is about `n · ln ln n`: for n = 5·10⁶ roughly 2.7·n. Practically linear.

**Precompute once, answer many.** A sieve is the standard example of trading memory for time when many values of
the same kind are needed: one pass produces primality for *every* number below n. With small changes the same
loop yields the smallest prime factor of each number (fast factorisation of many numbers), the number of
divisors, Euler's totient, and so on.

**Details.** "Strictly less than n": `countPrimes(2) = 0` and a prime `n` itself is not counted. In Java,
`p * p` overflows `int` for `p > 46340`; compute it as `long`.

## Approaches

### 1. Sieve of Eratosthenes, crossing out from p · p

**Complexity.** O(n log log n) time, O(n) memory (one byte or bit per number).

**Choose it when** asked this question.

> [!NOTE]
> The Python version crosses out with a slice assignment, `prime[p*p::p] = bytearray(...)`, which runs inside the
> interpreter's C code; a Python-level inner loop over five million entries would be several times slower.

<!-- code: sieve -->

### 2. Trial division up to the square root for each number

**Complexity.** O(n·√n) in the worst case; too slow at the limit (marked slow) and used as the reference for
small inputs.

<!-- code: trial_division -->

## The general form

*Compute a number-theoretic property for all numbers up to n by sieving:*

- 204 Count Primes; 2523 Closest Prime Numbers in Range; 1175 Prime Arrangements.
- Smallest-prime-factor sieve: 952 Largest Component Size by Common Factor, 2521 Distinct Prime Factors of
  Product of Array, 1998 GCD Sort of an Array.
- Divisor-style sieves ("for each d, visit its multiples", total n ln n): 1952 Three Divisors, 2427 Number of
  Common Factors, 1819 Number of Different Subsequences GCDs.
- 264 Ugly Number II, 313 Super Ugly Number: generate numbers from their prime factors instead of testing.

## Edge cases

- n = 0, 1, 2 (no primes below).
- n itself prime (not counted).
- The upper limit (time, and `p · p` overflow in Java).

## Related problems

- 263 Ugly Number, 279 Perfect Squares, 2523 Closest Prime Numbers in Range, 952 Largest Component Size by Common
  Factor.
