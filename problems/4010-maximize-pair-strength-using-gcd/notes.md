## The task

Pick two different indices. The strength is `a · b / gcd(a, b)²`. Return the largest strength.

## Background

**Simplify.** With `g = gcd(a, b)`, the strength is `(a / g) · (b / g)`, a whole number. With at most 2000 numbers, about 2 million pairs can be tried
directly.

## Approaches

### 1. The strength a * b / gcd^2 equals (a / g) * (b / g) with g = gcd(a, b); try every pair

**Complexity.** O(n² log V).

<!-- code: lcm_over_gcd -->

## The general form

*Pair scores built from gcd: simplify the formula, then try all pairs when n is small.*

- 4010 Maximize Pair Strength Using GCD.
- 2001 Number of Pairs of Interchangeable Rectangles.

## Edge cases

- Equal numbers (strength 1).

## Related problems

- 1979.
