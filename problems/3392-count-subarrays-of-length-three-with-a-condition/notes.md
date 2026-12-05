## The task

Count the subarrays of length 3 where the first number plus the third equals exactly half of the middle one.

## Background

**Avoid fractions.** "a + c = b / 2" is the same as "2 · (a + c) = b". With whole numbers this check is exact; dividing `b` by 2 would round odd
numbers.

## Approaches

### 1. Check every window of 3: the condition 'first + third = middle / 2' is the same as 2 * (first + third) = middle, which avoids fractions

**Complexity.** O(n).

<!-- code: check_each_triple -->

## The general form

*Fixed-size windows: check each one.*

- 3392 Count Subarrays of Length Three With a Condition.
- 1876 Substrings of Size Three with Distinct Characters.

## Edge cases

- Negative numbers.
- An odd middle number (never matches).

## Related problems

- 1876.
