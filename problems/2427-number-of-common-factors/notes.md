## The task

Count the numbers that divide both `a` and `b`.

## Background

**Common factors are the divisors of the greatest common divisor.** Count the divisors of `gcd(a, b)`. Checking up to the
square root finds them in pairs (`d` and `g / d`).

## Approaches

### 1. A common factor of a and b is exactly a divisor of gcd(a, b); count the divisors of the gcd

**Complexity.** O(√min(a, b)).

<!-- code: divisors_of_gcd -->

## The general form

*"Divides both": a divisor of the gcd.*

- 2427 Number of Common Factors.
- 1979 Find Greatest Common Divisor of Array.

## Edge cases

- Coprime numbers (only 1).

## Related problems

- 1979.
