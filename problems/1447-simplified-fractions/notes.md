## The task

List all fractions strictly between 0 and 1 whose denominator is at most `n`, each written in lowest terms
(like `"1/2"`, not `"2/4"`). Any order.

## Background

**A fraction is in lowest terms when the top and bottom share no factor**, that is, when their greatest
common divisor (gcd) is 1. So try every pair `num < den ≤ n` and keep those with `gcd = 1`. Each value then
appears exactly once.

**The gcd** comes from Euclid's method: `gcd(a, b) = gcd(b, a mod b)`, ending at `gcd(a, 0) = a`.

## Approaches

### 1. List every numerator/denominator pair with denominator up to n and keep those whose gcd is 1

**Complexity.** O(n² log n).

<!-- code: gcd_check -->

## The general form

*Count or list reduced fractions: test gcd = 1.*

- 1447 Simplified Fractions.
- 1071 Greatest Common Divisor of Strings.

## Edge cases

- `n = 1` (empty).

## Related problems

- 1071.
