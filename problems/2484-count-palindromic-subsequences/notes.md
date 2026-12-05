## The task

Count the subsequences of length 5 of a digit string that are palindromes (positions differ, so equal-looking ones can
count more than once). Return the count modulo 10⁹ + 7.

## Background

**A length-5 palindrome is `a b x b a`.** The middle digit `x` can be anything. So for each middle position, count the
pairs "`a` then `b`" to its left and the pairs "`b` then `a`" to its right, and multiply, for all 100 choices of `(a, b)`.

**Keeping pair counts as the middle moves.** Left side: when a digit `d` passes the middle, every earlier digit `a` forms a
new pair `(a, d)`. Right side: build the full table first, then remove a digit's pairs when it stops being on the right.
Each move costs about 10–100 steps.

## Approaches

### 1. A palindrome of length 5 is ab?ba; for each middle position, multiply how many 'ab' subsequences are on its left by how many 'ba' are on its right, for all 100 digit pairs; keep those pair counts with running tables

**Complexity.** O(100 · n).

<!-- code: pairs_left_and_right -->

## The general form

*Count fixed-length palindromic subsequences: fix the middle, count matching patterns on each side.*

- 2484 Count Palindromic Subsequences.
- 1930 Unique Length-3 Palindromic Subsequences.

## Edge cases

- Fewer than 5 digits (0).
- All digits the same.

## Related problems

- 1930.
