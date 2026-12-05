## The task

A number is *good* if its digits strictly increase or strictly decrease (single digits are good). It is *fancy* if it is good or its digit sum is
good. Count the fancy numbers from `l` to `r` (up to 10¹⁵).

## Background

**Split the count.** fancy = (digit sum is good) + (the number is good but its digit sum is not). The two parts never overlap.

**Part 1: digit DP.** Digit sums are at most 9 · 16 = 144. Count the numbers up to `n` for every digit sum with a DP over the digits, then add the
counts for the good sums.

**Part 2: list them.** A good number is just a set of digits written in increasing or decreasing order, so there are only about 1,500. List them all
and check each one.

As usual, the answer for `[l, r]` is `count(r) − count(l − 1)`.

## Approaches

### 1. Count the numbers whose digit sum is good with a digit DP over the sum (sums are at most 144); then add the good numbers themselves (only about 1,500 exist, listed from digit subsets) whose digit sum is not good

**Complexity.** O(16 · 145 · 10 + 1500).

<!-- code: sum_dp_plus_list -->

## The general form

*"A or B" counts: count A with a DP, then add the few items in B but not A.*

- 3869 Count Fancy Numbers in a Range.
- 2719 Count of Integers.

## Edge cases

- Ranges with only one-digit numbers.

## Related problems

- 2719, 3791.
