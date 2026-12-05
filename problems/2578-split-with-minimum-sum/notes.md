## The task

Split the digits of `num` into two numbers (using every digit once, any order, leading zeros allowed). Return the smallest
possible sum.

## Background

**Smallest digits in the highest places.** Sort the digits and deal them out to the two numbers in turn. The two smallest
digits become the leading digits, the next two the second digits, and so on, which keeps both numbers as small and as
short as possible.

## Approaches

### 1. Sort the digits and deal them out to the two numbers in turn, smallest first; the smallest digits get the highest places

**Complexity.** O(d log d).

<!-- code: deal_digits -->

## The general form

See [problem 2160](../2160-minimum-sum-of-four-digit-number-after-splitting-digits/README.md): smallest sum from given
digits: deal sorted digits out in turn.

- 2578 Split With Minimum Sum.
- 2160 Minimum Sum of Four Digit Number After Splitting Digits.

## Edge cases

- Zeros (they lead, which is allowed).

## Related problems

- 2160.
