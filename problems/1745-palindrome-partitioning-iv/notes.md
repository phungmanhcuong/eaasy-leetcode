## The task

Can the string be cut into exactly three non-empty palindromes?

## Background

**First, a palindrome table.** `pal[i][j]` says whether `s[i..j]` reads the same both ways. It fills in O(n²):
a piece is a palindrome when its two end letters match and the inside is a palindrome.

**Then try every pair of cuts.** With the table, each check is O(1). With up to 2,000 letters, that is about
2 million pairs of cuts.

**Related:** 131, 132 (palindrome partitioning), 5.

## Approaches

### 1. Build a table saying which substrings are palindromes; then try every pair of cut points and check the three pieces

**Complexity.** O(n²) time and space.

<!-- code: table_and_cuts -->

## The general form

*Many "is this piece a palindrome?" questions: precompute the palindrome table.*

- 1745 Palindrome Partitioning IV.
- 132 Palindrome Partitioning II.
- 5 Longest Palindromic Substring.

## Edge cases

- Three letters (each letter alone works).
- No way to cut.

## Related problems

- 132, 5.
