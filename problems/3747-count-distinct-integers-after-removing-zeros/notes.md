## The task

For every whole number from 1 to `n`, remove its 0 digits. Count how many different numbers you get.

## Background

**The results are exactly the zero-free numbers up to `n`.** Removing zeros from `x` gives a number with no zeros that is at most `x`. And a zero-free
number up to `n` gives itself. So count the numbers from 1 to `n` with no 0 digit.

**Counting them.** Every shorter length gives `9^len` numbers. For `n`'s own length, go digit by digit: a smaller non-zero digit at a spot lets every
later digit be anything from 1 to 9. Stop when `n` itself has a 0.

## Approaches

### 1. Removing zeros from x gives a zero-free number no bigger than x, and every zero-free number up to n is its own result; so count the zero-free numbers from 1 to n: all shorter lengths (9^len each), then n's own length digit by digit

**Complexity.** O(digits).

<!-- code: zero_free_up_to_n -->

## The general form

*Count numbers up to n with allowed digits: shorter lengths in full, then digit by digit along n.*

- 3747 Count Distinct Integers After Removing Zeros.
- 1012 Numbers With Repeated Digits.

## Edge cases

- `n` with a 0 digit.

## Related problems

- 3726.
