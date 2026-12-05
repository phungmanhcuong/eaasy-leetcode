## The task

Count the positive integers from 1 to `n` whose digits are all different.

## Background

**Shorter numbers are easy.** A number with `L` digits: the first digit has 9 choices (1–9), the next 9 (any unused,
including 0), then 8, and so on.

**Same length as `n`: go digit by digit.** At position `i`, if we put a digit **smaller** than `n`'s digit (and not used
yet), the rest can be anything unused: count those with the same product formula. Then fix `n`'s own digit and move on.
If `n`'s own prefix already repeats a digit, stop. If we get through all digits, `n` itself counts.

This is the "count numbers below `n`" pattern from [problem 357](../0357-count-numbers-with-unique-digits/README.md),
with a limit.

## Approaches

### 1. Count the numbers with fewer digits than n directly (9 * 9 * 8 * ...); then go through n's digits: at each place, count the smaller unused digits that could go there, times the ways to fill the rest; stop if a digit repeats

**Complexity.** O(d²) for `d` digits.

<!-- code: count_by_length_and_prefix -->

## The general form

*Count numbers up to n with a digit rule: shorter lengths by formula, then walk n's digits counting smaller choices.*

- 2376 Count Special Integers.
- 357 Count Numbers with Unique Digits.
- 1012 Numbers With Repeated Digits.

## Edge cases

- `n` itself has a repeated digit.
- One-digit `n`.

## Related problems

- 357, 1012.
