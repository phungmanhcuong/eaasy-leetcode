## The task

You may add 1 to numbers. Make every number at an even index prime and every number at an odd index not prime. Return the fewest additions.

## Background

**Each number on its own.** Move each number up to the nearest value of the kind it needs.

- Even index: the next prime. Gaps between primes below 10⁵ are small, so stepping up one at a time is fast.
- Odd index: a prime `p` becomes `p + 1`, which is even and not prime, except `2 → 3` is prime, so 2 needs two steps.

A sieve up to 100,100 covers every case (the next prime after 10⁵ is 100,003).

## Approaches

### 1. Mark primes up to a bit above 10^5 with a sieve; an even index moves up to the next prime; an odd index that holds a prime moves up to the next non-prime (one step, except 2 which needs two)

**Complexity.** O(M log log M + n · gap), with `M ≈ 10⁵`.

<!-- code: sieve_and_step -->

## The general form

*Many prime questions on small numbers: sieve once, then look up.*

- 3896 Minimum Operations to Transform Array into Alternating Prime.
- 2523 Closest Prime Numbers in Range.

## Edge cases

- 1 at an even index (becomes 2).
- 2 at an odd index (becomes 4).

## Related problems

- 2523.
