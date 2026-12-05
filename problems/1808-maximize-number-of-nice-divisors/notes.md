## The task

Build a number `n` with at most `primeFactors` prime factors (counted with repeats). A divisor of `n` is *nice*
if it is divisible by every prime that divides `n`. Maximise the number of nice divisors, modulo 10⁹ + 7.

## Background

**Count nice divisors.** If `n = p₁^a · p₂^b · …`, a nice divisor must use each prime at least once: it has
`a` choices for `p₁`, `b` for `p₂`, and so on. So the count is `a · b · …`, where `a + b + … = primeFactors`.

**Now it is a known puzzle: split a number into parts with the biggest product.** Use as many 3s as possible
(see [problem 343](../0343-integer-break/README.md)):

- remainder 0: all 3s;
- remainder 1: replace one `3 + 1` by `2 + 2` (4 beats 3);
- remainder 2: one extra 2.

**`primeFactors` can be 10⁹**, so compute `3^k` with fast modular power.

## Approaches

### 1. The number of nice divisors is the product of the prime counts, which add up to primeFactors; that product is largest using parts of 3 (with a 2 or two 2s for the remainder); fast modular power

**Complexity.** O(log n).

<!-- code: power_of_three -->

## The general form

See [problem 343](../0343-integer-break/README.md): the biggest product of parts with a fixed sum uses 3s.

- 1808 Maximize Number of Nice Divisors.
- 343 Integer Break.

## Edge cases

- 1, 2, 3 (return as is).
- Remainder 1 (use two 2s).

## Related problems

- 343.
