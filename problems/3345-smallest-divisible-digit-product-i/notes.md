## The task

Return the smallest number at least `n` whose digit product is divisible by `t`.

## Background

**Just count up.** Within every 10 numbers there is one ending in 0, and its digit product is 0, which is divisible by anything. So only a few
numbers are checked.

## Approaches

### 1. Count up from n; the first number whose digit product is divisible by t is the answer (a number with a 0 digit always works, so this stops quickly)

**Complexity.** O(10 · d).

<!-- code: count_up -->

## The general form

*"Smallest at least n with a property": count up when the property comes soon.*

- 3345 Smallest Divisible Digit Product I.
- 3348 Smallest Divisible Digit Product II.

## Edge cases

- `n` itself works.

## Related problems

- 3348.
