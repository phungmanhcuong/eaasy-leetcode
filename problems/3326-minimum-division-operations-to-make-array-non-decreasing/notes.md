## The task

One operation divides a number by its greatest proper divisor. Return the fewest operations to make the array non-decreasing, or −1.

## Background

**What one operation does.** `x / (greatest proper divisor)` is the smallest prime factor of `x`. After that the number is prime and cannot
shrink any more. So each number is either kept or replaced by its smallest prime factor.

**Walk from the right.** The last number should stay as big as possible, so keep it. Going left, shrink a number only if it is bigger than the
one after it. If even its smallest prime factor is too big, it is impossible.

## Approaches

### 1. Dividing a number by its greatest proper divisor leaves its smallest prime factor; walk from the right and shrink a number only when it is bigger than the one after it; if even its smallest prime factor is too big, it is impossible

**Complexity.** O(M log log M + n) for values up to `M`.

<!-- code: smallest_factor -->

## The general form

*Make an array non-decreasing by shrinking: go from the right, shrink only when needed.*

- 3326 Minimum Division Operations to Make Array Non Decreasing.
- 2366 Minimum Replacements to Sort the Array.

## Edge cases

- Primes cannot shrink.

## Related problems

- 2366.
