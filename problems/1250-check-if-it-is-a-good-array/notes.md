## The task

An array of positive integers is *good* if some subset of it, each element multiplied by any integer
(positive, negative or zero), sums to 1. Decide whether the array is good.

## Background

**Bézout's identity.** For integers `a₁, …, a_k`, the set of all integer combinations `Σ cᵢ aᵢ` is exactly
the set of multiples of `g = gcd(a₁, …, a_k)`. So 1 is reachable iff `g = 1`.

Choosing a subset adds nothing: a coefficient of 0 removes an element. So the question is simply whether
**the gcd of the whole array is 1**.

**Pairwise coprimality is not needed.** `6, 10, 15` have no coprime pair, yet `gcd = 1`:
`6 · 1 + 10 · 1 + 15 · (−1) = 1`.

**Early exit.** Once the running gcd reaches 1 it stays 1.

**Bézout and gcd elsewhere.** 365 (water and jug: reachable amounts are multiples of the gcd), 914 (gcd of
counts), 1979, 2183, 2447.

## Approaches

### 1. An integer combination equal to 1 exists iff the gcd of all numbers is 1

**Complexity.** O(n log max) time, O(1) space.

<!-- code: gcd_is_one -->

## The general form

*What can integer combinations reach? Exactly the multiples of the gcd.*

- 1250 Check If It Is a Good Array.
- 365 Water and Jug Problem.
- 914 X of a Kind in a Deck of Cards.
- 1979 Find Greatest Common Divisor of Array.

## Edge cases

- The array contains 1.
- A single number greater than 1.
- No coprime pair, but gcd 1 overall.

## Related problems

- 365, 914, 1979.
