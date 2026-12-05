## The task

For each number, return the fewest `+1` or `−1` steps to turn it into a number whose binary form reads the same both ways.

## Background

**Find the nearest binary palindrome.** List all binary palindromes (numbers are at most 5000, so going up to twice the largest is plenty). For each
number, the nearest palindrome is the first one at or above it, or the one just below; binary search finds them.

## Approaches

### 1. List every number whose binary form is a palindrome (up to a bit beyond the largest input); for each number, the closest one in that sorted list (found by binary search) gives the fewest +1 / -1 steps

**Complexity.** O(P + n log P).

<!-- code: nearest_binary_palindrome -->

## The general form

*"Distance to the nearest special number": list the special numbers once, then binary search.*

- 3766 Minimum Operations to Make Binary Palindrome.
- 564 Find the Closest Palindrome.

## Edge cases

- The number is already a binary palindrome (0).

## Related problems

- 3677.
