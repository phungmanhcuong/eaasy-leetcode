## The task

Return the greatest common divisor of the smallest and the largest number.

## Background

**Find both, then Euclid's method:** `gcd(a, b) = gcd(b, a mod b)` until one is 0.

## Approaches

### 1. Find the smallest and the largest number and return their greatest common divisor (Euclid)

**Complexity.** O(n + log max).

<!-- code: gcd_of_extremes -->

## The general form

*GCD questions: Euclid's method.*

- 1979 Find Greatest Common Divisor of Array.
- 1071 Greatest Common Divisor of Strings.

## Edge cases

- All numbers equal.

## Related problems

- 1071.
