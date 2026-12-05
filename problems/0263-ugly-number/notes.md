## The task

An *ugly number* is a positive integer whose prime factors are only 2, 3 and 5. Decide whether a given integer
is ugly. (1 has no prime factors and counts as ugly.)

## Background

**Test a property of the prime factorisation by dividing factors out.** Every positive integer has a unique
factorisation into primes. "Only the primes 2, 3, 5 occur" means: after removing all factors 2, all factors 3
and all factors 5, **nothing but 1 is left**. If something larger than 1 remains, it is a product of other
primes.

No general factorisation is needed, only repeated division by three fixed numbers. Each division at least halves
the value, so the loop runs at most about 31 times for a 32-bit input.

**The guard `n > 0` is not optional.** For `n = 0` the loop `while n % 2 == 0: n /= 2` never ends (0 is
divisible by everything and stays 0). Negative numbers are excluded by definition; in Java `−6 % 2 == 0` holds,
so without the guard the loop would run on them and end at −1.

This is the one-number test. Generating the ugly numbers in order (problem 264) needs a different idea, because
testing every integer in turn is far too slow: ugly numbers thin out quickly.

## Approaches

### 1. Divide out 2, 3 and 5; 1 must remain

**Complexity.** O(log n) divisions.

<!-- code: divide_out -->

## The general form

*Decide something about a number's prime factors by stripping primes:*

- 263 Ugly Number (only 2, 3, 5 allowed).
- 231 / 326 / 342 Power of Two / Three / Four (one prime, and a condition on its exponent).
- 172 Factorial Trailing Zeroes (count the factors 5 in a product).
- 507 Perfect Number, 1492 The kth Factor of n: divisors up to the square root.
- 2507 Smallest Value After Replacing With Sum of Prime Factors, 952 Largest Component Size by Common Factor:
  full factorisation, by trial division or a smallest-prime-factor sieve (problem 204).

## Edge cases

- 1 (ugly); 0 and negative numbers (not ugly; 0 would loop for ever without the guard).
- Large primes and large ugly numbers.
- An ugly number multiplied by 7.

## Related problems

- 264 Ugly Number II, 313 Super Ugly Number, 1201 Ugly Number III, 231 Power of Two.
