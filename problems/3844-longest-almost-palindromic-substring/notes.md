## The task

A substring is *almost-palindromic* if deleting exactly one of its characters leaves a palindrome. Return the length of the longest one.

## Background

**A palindrome with one extra letter.** An almost-palindrome is a palindrome with one letter inserted somewhere. (A palindrome of length 2 or more also
counts: deleting a middle letter keeps it a palindrome.)

**Expand around each center, skipping once.** Grow a palindrome from a center until the ends differ (or run out). The extra letter must be at that
point: if the inserted letter matched its partner, it sits next to an equal letter, and deleting that neighbour instead gives the same string, so
the skip can always be moved out to the first mismatch. So try skipping the left letter or the right letter there, and keep growing.

## Approaches

### 1. From every center, grow a palindrome; where it first stops, skip one character on the left or on the right and keep growing; the longest result over all centers is the answer

**Complexity.** O(n²).

<!-- code: expand_with_one_skip -->

## The general form

*Palindromes with one allowed fault: expand around centers and spend the fault at the first mismatch.*

- 3844 Longest Almost-Palindromic Substring.
- 680 Valid Palindrome II.

## Edge cases

- Two different letters (length 2).
- The whole string is a palindrome.

## Related problems

- 5, 680.
