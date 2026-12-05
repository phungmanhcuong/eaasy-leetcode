## The task

Pick a non-empty subsequence from `word1` and a non-empty subsequence from `word2`, join them, and make the
result a palindrome. Return the longest possible length, or 0.

## Background

**Work on the joined string `word1 + word2`.** The longest palindromic subsequence (LPS) table `lps[i][j]` comes
from [problem 516](../0516-longest-palindromic-subsequence/README.md): if the end letters match, add 2 to the
inside; otherwise drop one end.

**Both words must be used.** A palindrome that uses both words has an **outermost pair** with one letter in
`word1` and the other in `word2` (the outermost letters are the first and last chosen, which come from
different words). So only count `lps[i][j]` when `s[i] == s[j]`, `i` is in `word1` and `j` is in `word2`.
Everything inside can come from anywhere.

## Approaches

### 1. Compute the longest palindromic subsequence table on word1 + word2; only count palindromes whose outermost pair has one letter in word1 and the other in word2

**Complexity.** O((m + n)²) time and space.

<!-- code: lps_across_join -->

## The general form

*A palindrome that must use two parts: the LPS table, counting only outer pairs that cross the join.*

- 1771 Maximize Palindrome Length From Subsequences.
- 516 Longest Palindromic Subsequence.

## Edge cases

- No shared letter between the words (0).

## Related problems

- 516.
