## The task

A number is *beautiful* if the product of its digits is divisible by the sum of its digits. Count the beautiful numbers from `l` to `r`
(`r < 10⁹`).

## Background

**Digit DP.** Count beautiful numbers up to `x`, then subtract: `count(r) − count(l − 1)`. Build the number digit by digit, remembering the digit
sum, the digit product, whether we are still at the limit of `x` ("tight"), and whether the number has started (leading zeros do not count).

**Why it is fast enough.** The sum is at most 81. Products of digits only use the primes 2, 3, 5 and 7, so there are only a few thousand
different products. A product of 0 (some digit is 0) is divisible by any sum.

## Approaches

### 1. Count beautiful numbers up to x with a digit DP whose state is (position, digit sum, digit product, started); there are few different products, so memoising works; the answer is count(r) - count(l - 1)

**Complexity.** O(digits · sums · products · 10).

<!-- code: digit_dp -->

## The general form

*Count numbers in a range by a digit property: digit DP up to `x`, then subtract.*

- 3490 Count Beautiful Numbers.
- 2719 Count of Integers.

## Edge cases

- Numbers with a 0 digit (always beautiful).

## Related problems

- 2719.
