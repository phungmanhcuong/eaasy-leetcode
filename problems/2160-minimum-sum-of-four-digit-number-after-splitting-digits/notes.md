## The task

Split the four digits of `num` into two new numbers (using every digit once, leading zeros allowed). Return the smallest
possible sum.

## Background

**Tens places count ten times more.** So put the two smallest digits in the tens places and the two largest in the ones
places: `(10a + c) + (10b + d)` with `a ≤ b ≤ c ≤ d`. (Two 2-digit numbers always beat a 3-digit and a 1-digit one.)

## Approaches

### 1. Sort the four digits a <= b <= c <= d; the two smallest go in the tens places: (10a + c) + (10b + d)

**Complexity.** O(1).

<!-- code: sort_digits -->

## The general form

*Smallest sum of numbers built from digits: smallest digits in the highest places, spread over the numbers.*

- 2160 Minimum Sum of Four Digit Number After Splitting Digits.
- 2578 Split With Minimum Sum.

## Edge cases

- Zeros (leading zeros are allowed).

## Related problems

- 2578.
