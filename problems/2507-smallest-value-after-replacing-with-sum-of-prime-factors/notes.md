## The task

Replace `n` by the sum of its prime factors (counting repeats, so 12 → 2 + 2 + 3), again and again. Return the smallest
value `n` reaches.

## Background

**The sum never grows past `n`**, and it shrinks until it stops changing. Primes map to themselves, and so does 4
(2 + 2 = 4). So repeat until the value stays the same; that last value is the smallest.

## Approaches

### 1. Replace n by the sum of its prime factors (with repeats) until that no longer changes it; a prime stays the same, and 4 maps to itself

**Complexity.** O(√n · log n).

<!-- code: sum_prime_factors -->

## The general form

*Repeat a shrinking step until it stops changing.*

- 2507 Smallest Value After Replacing With Sum of Prime Factors.
- 258 Add Digits.

## Edge cases

- A prime (no change).
- 4 (it maps to itself).

## Related problems

- 258.
