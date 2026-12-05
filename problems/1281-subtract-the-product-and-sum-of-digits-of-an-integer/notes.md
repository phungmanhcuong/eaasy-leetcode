## The task

Return (product of the digits of `n`) − (sum of the digits of `n`).

## Background

**Reading digits one by one.** `n % 10` is the last digit; `n / 10` (integer division) removes it. Repeat
until `n` is 0. Multiply the digits into a product and add them into a sum along the way.

**Start values.** The product starts at 1, the sum at 0 (the "do nothing" values for × and +).

**Converting to a string** (`str(n)`) and reading characters also works; the division loop avoids the
conversion and is the standard tool for digit problems: 258 (add digits), 202 (happy number), 1295 (even
number of digits), 2520.

## Approaches

### 1. Take digits with n % 10 and n / 10, multiplying and adding as you go

**Complexity.** O(number of digits).

<!-- code: digits_by_division -->

## The general form

*Process the digits of an integer: `% 10` and `/ 10` in a loop.*

- 1281 Subtract the Product and Sum of Digits of an Integer.
- 258 Add Digits, 202 Happy Number.
- 1295 Find Numbers with Even Number of Digits.

## Edge cases

- A single digit (product − sum = 0).
- A zero digit (the product is 0).

## Related problems

- 258, 202, 1295.
