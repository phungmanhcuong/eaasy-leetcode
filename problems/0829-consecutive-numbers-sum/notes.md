## The task

Return the number of ways to write `n` as a sum of **consecutive positive integers** (a single number counts
as one way).

## Background

**Parametrise by the number of terms.** A run of `k` consecutive integers starting at `a ≥ 1` has sum

```text
a + (a + 1) + … + (a + k − 1) = k·a + k(k − 1)/2
```

So `k` terms work exactly when `n − k(k − 1)/2` is **positive and divisible by `k`**; the start is then
determined. For each `k` there is at most one representation, and `k(k − 1)/2 < n` bounds `k` by about `√(2n)`:
44 721 candidates for `n = 10⁹`.

```text
ways = #{ k ≥ 1 :  k(k − 1)/2 < n  and  (n − k(k − 1)/2) mod k = 0 }
```

**Enumerating the right variable** is the idea: the start `a` ranges up to `n`, but the length `k` only up to
`√(2n)`.

**The number-theoretic answer: odd divisors.** Multiply the equation by 2: `2n = k(2a + k − 1)`. The two
factors `k` and `2a + k − 1` have **opposite parity** and the second is larger. So representations correspond
to ways of writing `2n` as a product of an odd and an even factor, i.e. to the **odd divisors of `n`**:

```text
ways = number of odd divisors of n
```

Strip the factors of 2, factorise the rest by trial division, and multiply `(exponent + 1)` over the odd
primes. Checks: `15 = 3 · 5` has 4 odd divisors; a power of two has exactly 1 (only itself); `10⁹ = 2⁹ · 5⁹`
has 10.

## Approaches

### 1. For each number of terms k, check whether n - k(k-1)/2 is a positive multiple of k

**Complexity.** O(√n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: try_each_length -->

### 2. The answer equals the number of odd divisors of n

**Complexity.** O(√n) for the factorisation.

**Choose it when** the divisor argument is wanted.

<!-- code: count_odd_divisors -->

## The general form

*Turn a question about sums of runs into arithmetic on the run's length:*

- 829 Consecutive Numbers Sum.
- 441 Arranging Coins, 754 Reach a Number (triangular numbers).
- 2485 Find the Pivot Integer (sum of 1..x equals sum of x..n).
- 1569-style counting via closed forms; 507 Perfect Number (divisor sums).
- 560 Subarray Sum Equals K (runs in an arbitrary array: prefix sums + hash map).

## Edge cases

- Powers of two (only the number itself).
- `n = 1`.
- Large `n` (intermediate products need 64 bits).

## Related problems

- 441 Arranging Coins, 754 Reach a Number, 2485 Find the Pivot Integer.
