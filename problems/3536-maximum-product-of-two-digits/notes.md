## The task

Pick two digits of `n` (two different positions) and return the largest product.

## Background

**Take the two largest digits.** Digits are never negative, so bigger digits give a bigger product.

## Approaches

### 1. The biggest product of two digits uses the two largest digits; sort the digits and multiply the top two

**Complexity.** O(d log d) for `d` digits.

<!-- code: two_largest_digits -->

## The general form

*Largest product of two non-negative items: the two largest.*

- 3536 Maximum Product of Two Digits.
- 1464 Maximum Product of Two Elements in an Array.

## Edge cases

- Repeated digits (both copies can be used).

## Related problems

- 1464.
