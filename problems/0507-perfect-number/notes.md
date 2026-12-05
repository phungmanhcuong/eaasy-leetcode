## The task

A *perfect number* equals the sum of its positive divisors excluding itself (`28 = 1 + 2 + 4 + 7 + 14`). Decide
whether `num` (up to 10⁸) is perfect.

## Background

**Sum the divisors in pairs.** Testing every `d` from 1 to `num − 1` is 10⁸ steps. Divisors come in pairs
`(d, num / d)` with one member at most `√num` (problem 492), so it suffices to try `d` up to the square root
and add **both** members of each pair: about 10⁴ steps.

Three details:

- start the sum at 1 (the divisor 1) and do **not** add its partner, which is `num` itself;
- when `d · d = num`, the pair is one divisor counted once (`d != num / d` guards it);
- `num = 1` must be rejected up front (its only divisor is itself, and the initial sum of 1 would otherwise
  match).

**What mathematics knows.** The Euclid-Euler theorem states that the **even** perfect numbers are exactly the
numbers

```text
2^(p−1) · (2^p − 1)        where 2^p − 1 is prime (a Mersenne prime)
```

For `p = 2, 3, 5, 7, 13` this gives 6, 28, 496, 8128 and 33 550 336; the next one (p = 17) is 8 589 869 056,
beyond the input range. Whether any **odd** perfect number exists is an open problem; none exists below
10¹⁵⁰⁰, far beyond any input. So within the constraints the answer is a comparison with five constants. The
divisor-sum loop is the solution to write; the theorem is what explains why so few numbers pass.

## Approaches

### 1. Sum the divisors in pairs (d, n / d) for d up to sqrt(n)

**Complexity.** O(√n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: sum_divisor_pairs -->

### 2. Even perfect numbers are 2^(p-1) * (2^p - 1) with 2^p - 1 prime: compare with the few that fit

**Complexity.** O(1).

**Choose it when** showing the number theory; say that it relies on a theorem and on the input range.

<!-- code: euclid_euler -->

## The general form

See the divisor list in [problem 492](../0492-construct-the-rectangle/README.md). *Enumerate divisors in
O(√n) by pairs:*

- 507 Perfect Number (sum of proper divisors).
- 1390 Four Divisors (count and sum with an early exit).
- 2427 Number of Common Factors, 1952 Three Divisors.
- 204 Count Primes (for many numbers at once: a sieve).
- 829 Consecutive Numbers Sum (odd divisors).

## Edge cases

- 1 (not perfect).
- Perfect squares (the square root is one divisor, not two).
- Primes (the proper divisors sum to 1).
- The five perfect numbers in range.

## Related problems

- 1390 Four Divisors, 492 Construct the Rectangle, 204 Count Primes, 728 Self Dividing Numbers.
