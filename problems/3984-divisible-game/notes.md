## The task

Alice picks `k > 1` and a subarray. Numbers in it divisible by `k` count for her, the rest count for Bob. She maximises (her total − Bob's total), and
on a tie picks the smallest `k`. Return (best difference) × `k`, modulo 10⁹ + 7.

## Background

**Primes are enough.** If `k` divides a number, every prime factor of `k` divides it too. So a prime factor `p` of `k` gives Alice at least the same
numbers, and its difference is at least as big. It is also smaller than `k`, so on a tie it wins anyway. The best `k` is therefore a prime.

**Which primes?** The prime factors of the numbers, plus the smallest prime that divides none of them (then every number counts for Bob, which can
still be the best when the array is short).

**Scoring one prime.** Give each number a sign (+ if divisible, − if not) and run Kadane's maximum subarray.

The difference can be negative; the modulo must still give a value from 0 to 10⁹ + 6.

## Approaches

### 1. If k divides a number, so does each prime factor of k, so a prime always scores at least as well as any multiple of it; try every prime factor of the numbers (plus the smallest prime dividing none), score each with Kadane, and keep the best (smallest prime on a tie)

**Complexity.** O(P · n + n · √V), with `P` the number of candidate primes.

<!-- code: try_each_prime -->

## The general form

*Choosing a divisor: a prime factor is never worse, so search over primes only.*

- 3984 Divisible Game.
- 53 Maximum Subarray.

## Edge cases

- A single number 1 (no `k` divides it; the answer is −1 × 2 modulo 10⁹ + 7).

## Related problems

- 53.
