## The task

Return the smallest index `i` where the character equals its mirror `s[n − 1 − i]`, or −1.

## Background

**Check mirrors from the left.** The first match is the answer. In a string of odd length, the middle character matches itself.

## Approaches

### 1. Compare s[i] with its mirror s[n - 1 - i] for i from 0 and return the first match (the middle of an odd string always matches itself)

**Complexity.** O(n).

<!-- code: compare_mirrors -->

## The general form

*Mirror comparisons: two pointers from both ends.*

- 3884 First Matching Character From Both Ends.
- 125 Valid Palindrome.

## Edge cases

- Even length with no match (−1).

## Related problems

- 125.
