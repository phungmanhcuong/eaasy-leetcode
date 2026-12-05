## The task

Count the substrings of a digit string whose value is divisible by their last digit. A last digit of 0 never counts.

## Background

**Remainders are enough.** For each possible divisor `d` (1 to 9), keep how many substrings ending at the current position have each remainder
mod `d`. Adding a digit `c` to the end changes remainder `r` into `(10r + c) mod d`. The new digit alone is one more substring.

When the current digit is `c`, the substrings ending here that count are the ones with remainder 0 mod `c`.

## Approaches

### 1. For each divisor d from 1 to 9, keep how many substrings ending at the current position have each remainder mod d; adding a digit maps remainder r to (10r + digit) mod d; when the new digit is c, add the count of remainder 0 mod c

**Complexity.** O(n · 45).

<!-- code: remainders_per_divisor -->

## The general form

*Count substrings divisible by something: keep counts of remainders of the substrings that end here.*

- 3448 Count Substrings Divisible By Last Digit.
- 2575 Find the Divisibility Array of a String.

## Edge cases

- Zeros (never a valid last digit, but fine inside).

## Related problems

- 2575.
