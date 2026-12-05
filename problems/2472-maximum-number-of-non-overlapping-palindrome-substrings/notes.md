## The task

Choose as many non-overlapping substrings as possible, each a palindrome of length at least `k`. Return how many.

## Background

**Only lengths `k` and `k + 1` matter.** Cut the two ends off a long palindrome and it stays a palindrome. So every
palindrome of length at least `k` contains, in its middle, a palindrome of length `k` or `k + 1`, which is shorter and
fits wherever the long one fits.

**Greedy from the left.** Like scheduling intervals, take the palindrome that ends first. Scan positions; at each start,
take a palindrome of length `k` if there is one, else one of length `k + 1`; otherwise move on by one.

## Approaches

### 1. Any palindrome of length at least k contains, in its middle, one of length k or k + 1; so only those lengths matter: scan from the left and take a palindrome of length k (or k + 1) as soon as one starts here, which also ends earliest

**Complexity.** O(n · k).

<!-- code: short_palindromes -->

## The general form

*Most non-overlapping pieces: take the one that ends earliest, again and again.*

- 2472 Maximum Number of Non-overlapping Palindrome Substrings.
- 435 Non-overlapping Intervals.

## Edge cases

- `k = 1` (every letter counts).
- No palindrome long enough (0).

## Related problems

- 435.
