## The task

Choose two subsequences that use different positions and are both palindromes. Maximise the product of their
lengths (the string has at most 12 letters).

## Background

**Only 2¹² = 4,096 subsets of positions.** Mark which ones read as palindromes.

**Pairs that do not overlap.** For each palindromic subset `a`, the second subset must come from the positions
`a` does not use. Going through all subsets of that complement with `b = (b − 1) & rest` visits each one once.
Over all `a` that is at most 3¹² ≈ 531,000 steps.

## Approaches

### 1. Check every subset of positions (at most 2^12) for being a palindrome; then for each palindromic mask, try every palindromic mask inside its complement and keep the best product of sizes

**Complexity.** O(3ⁿ) time, O(2ⁿ) space.

<!-- code: palindrome_masks -->

## The general form

*Two disjoint choices from a tiny set: bitmasks, with submask enumeration of the complement.*

- 2002 Maximum Product of the Length of Two Palindromic Subsequences.
- 1960 Maximum Product of the Length of Two Palindromic Substrings.

## Edge cases

- Two letters (1 · 1).

## Related problems

- 1960.
