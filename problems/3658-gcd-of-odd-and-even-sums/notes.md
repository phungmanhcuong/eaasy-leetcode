## The task

Return the gcd of the sum of the first `n` odd numbers and the sum of the first `n` even numbers.

## Background

**The sums have formulas.** `1 + 3 + … + (2n − 1) = n²` and `2 + 4 + … + 2n = n(n + 1)`. Both contain `n`, and what is left (`n` and `n + 1`) shares
no factor. So the gcd is `n`.

## Approaches

### 1. The first n odd numbers add up to n^2 and the first n even numbers to n(n + 1); their gcd is n, since n and n + 1 share no factor

**Complexity.** O(1).

<!-- code: answer_is_n -->

## The general form

*Sums of simple sequences: use the closed formula first.*

- 3658 GCD of Odd and Even Sums.
- 1979 Find Greatest Common Divisor of Array.

## Edge cases

- `n = 1`.

## Related problems

- 1979.
