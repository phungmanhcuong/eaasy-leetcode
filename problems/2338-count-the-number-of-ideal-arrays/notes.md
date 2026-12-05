## The task

An array of length `n` is *ideal* if every value is between 1 and `maxValue` and each value divides the next one. Count
the ideal arrays, modulo 10⁹ + 7.

## Background

**Fix the last value `v`.** Walking along the array, each step multiplies the value by some whole number (possibly 1).
So the array is a way to hand out the prime factors of `v` over the steps.

**Each prime is handled on its own.** Say `v` contains the prime `p` exactly `e` times. Those `e` copies of `p` are added
at some positions of the array: the first value may already include some, and each of the `n − 1` steps may add some.
That is placing `e` identical items into `n` boxes: `C(n − 1 + e, e)` ways (stars and bars). Different primes do not
affect each other, so multiply.

**Add up over all last values `v`.** Exponents are tiny (`2¹³ < 10⁴`), so the binomials are cheap.

## Approaches

### 1. An ideal array ending at value v is a chain of divisors; for each prime p^e in v, the e steps where p is added can be spread over the n positions in C(n - 1 + e, e) ways, independently per prime; add the product over all v

**Complexity.** O(maxValue · √maxValue) with simple factoring.

<!-- code: prime_exponents -->

## The general form

*Divisor chains: split by prime; each prime's exponent is placed with stars and bars.*

- 2338 Count the Number of Ideal Arrays.
- 1735 Count Ways to Make Array With Product.

## Edge cases

- `n = 1` (every value alone).
- Large `n` with small values.

## Related problems

- 1735.
