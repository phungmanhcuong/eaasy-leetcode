## The task

`l` and `r` are given as decimal strings (up to 100 digits). Count the numbers from `l` to `r` whose digits, written in base `b`, never go down
from left to right. Return the count modulo 10⁹ + 7.

## Background

**Change the base.** Turn each decimal string into base `b` by long division (repeatedly divide by `b` and collect the remainders).

**Digit DP.** Count numbers from 0 to `x` with non-decreasing digits. Leading zeros do not hurt: zeros at the front never break "non-decreasing".
Walk the digits of `x`, keeping:

- for numbers already below `x`, how many end with each last digit (the next digit can be anything at least that);
- whether we are still exactly on `x`'s digits, and its last digit.

**The range.** `count(r) − count(l)`, plus 1 if `l` itself counts.

## Approaches

### 1. Write r and l in base b (dividing the decimal string by b again and again); count numbers up to x whose digits never go down with a digit DP that tracks the last digit and whether we are still on x's digits; answer = count(r) - count(l) + (l itself)

**Complexity.** O(L · b), with `L` the number of base-`b` digits.

<!-- code: non_decreasing_digits -->

## The general form

*Count numbers in a huge range by a digit rule: digit DP on `count(r) − count(l − 1)`, after converting to the right base.*

- 3519 Count Numbers with Non-Decreasing Digits.
- 2376 Count Special Integers.

## Edge cases

- Base 2 (only numbers like 0…01…1).
- Huge ranges (the answer is taken modulo 10⁹ + 7).

## Related problems

- 3490, 2376.
