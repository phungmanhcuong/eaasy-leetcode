## The task

Two strings `a` and `b` have the same length. Cut both at the same position. Can `a`'s first part plus `b`'s
second part, or `b`'s first part plus `a`'s second part, be a palindrome?

## Background

**Match from the outside in.** For `a`-prefix + `b`-suffix: the start of `a` must mirror the end of `b`. Walk
inward from both ends while they match.

**Then the middle must be a palindrome by itself.** Where the matching stops, the cut can be placed so that
the whole remaining middle comes from `a` alone or from `b` alone. So check whether that middle part is a
palindrome in `a` or in `b`.

**Try both orders**, (`a`, `b`) and (`b`, `a`).

**Why match as far as possible?** Matching further only makes the middle shorter, and a shorter middle is
easier to make a palindrome.

## Approaches

### 1. Match a's start with b's end from the outside in as far as possible; the middle part must then be a palindrome in a or in b; try both (a, b) and (b, a)

**Complexity.** O(n) time, O(1) space.

<!-- code: outside_in -->

## The general form

*Palindromes built from two strings: two pointers from the outside in, then check what is left.*

- 1616 Split Two Strings to Make Palindrome.
- 680 Valid Palindrome II.

## Edge cases

- One-letter strings (always true).
- The middle coming from `b` instead of `a`.

## Related problems

- 680.
