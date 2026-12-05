## The task

Return the largest sum of a subarray that reads the same forwards and backwards.

## Background

**Longest is best.** All numbers are positive, so around a fixed center a longer palindrome always has a bigger sum. We only need the longest
palindrome around every center.

**Manacher's algorithm.** Put a separator between (and around) the numbers, so even and odd palindromes both have a single center. Then grow each
center's palindrome, starting from what its mirror image inside the current rightmost palindrome already guarantees. In total this takes O(n).
A palindrome of radius `r` around position `i` in the padded list is the subarray of length `r` starting at `(i − r) / 2`; prefix sums give its total.

## Approaches

### 1. All numbers are positive, so around each center the longest palindrome also has the largest sum; Manacher's algorithm finds the longest palindrome around every center in O(n), and prefix sums give each one's total

**Complexity.** O(n).

<!-- code: manacher_sums -->

## The general form

*Best palindrome by a score that grows with length: the longest palindrome at every center (Manacher).*

- 3985 Palindromic Subarray Sum.
- 5 Longest Palindromic Substring.

## Edge cases

- One number.
- No palindrome longer than one (the largest number).

## Related problems

- 5, 647.
