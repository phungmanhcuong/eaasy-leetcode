## The task

Return the smallest positive number that is a multiple of both 2 and `n`.

## Background

**That is the least common multiple of 2 and `n`:** `n` itself if it is even, otherwise `2n`.

## Approaches

### 1. The smallest multiple of both 2 and n is n if n is even, otherwise 2n

**Complexity.** O(1).

<!-- code: even_or_double -->

## The general form

*Least common multiple: `a · b / gcd(a, b)`.*

- 2413 Smallest Even Multiple.
- 1979 Find Greatest Common Divisor of Array.

## Edge cases

- `n = 1` (2).

## Related problems

- 1979.
