## The task

Count the palindromic substrings of a string. Substrings at different positions count separately, even if they
are equal as strings.

## Background

The counting version of problem 5 (longest palindromic substring); the same two techniques apply.

**Expand around centres.** Every palindrome has a centre: a single character (odd length) or the gap between
two characters (even length). There are `2n − 1` centres. From a centre, widen while the two ends are equal;
**each successful step is one more palindrome**, because palindromes with a common centre are nested: if
`s[lo … hi]` is a palindrome, so is everything between. The moment the ends differ, no larger palindrome with
that centre exists.

O(n²) in the worst case (a string of equal letters has about n²/2 palindromes: no algorithm that counts them
one by one can do better), O(1) memory.

**DP on intervals.** `pal[i][j]` is true when `s[i] == s[j]` and the inside `s[i+1 … j−1]` is a palindrome
(or has length < 2). Fill with `i` decreasing so that the inner interval is ready. The table costs O(n²)
memory, and it is the form to use when other queries need "is `s[i … j]` a palindrome?" in O(1): palindrome
partitioning (131, 132), 1745, 1278.

**Manacher's algorithm** computes the largest palindrome radius at every centre in O(n) by reusing the mirror
image of radii inside the currently known rightmost palindrome; the count is then the sum of the radii. It is
the answer to "can this be linear?", rarely required to be written.

## Approaches

### 1. Expand around each of the 2n - 1 centres, counting every palindrome found

**Complexity.** O(n²) time, O(1) space.

**Choose it when** asked this question.

<!-- code: expand_around_centres -->

### 2. DP table: s[i..j] is a palindrome when the ends match and the inside is one

**Complexity.** O(n²) time and space.

**Choose it when** the palindrome table is needed afterwards.

<!-- code: dp_table -->

## The general form

See the palindrome table in [problem 516](../0516-longest-palindromic-subsequence/README.md).

- 647 Palindromic Substrings (count).
- 5 Longest Palindromic Substring (longest).
- 131 / 132 Palindrome Partitioning (table + backtracking / cut DP).
- 1745 Palindrome Partitioning IV, 2472 (table + selection).
- 516 (subsequences instead of substrings: a different recurrence).

## Edge cases

- A single character.
- All characters equal (n(n + 1)/2 palindromes).
- No two equal neighbours (only the single letters, plus odd palindromes like `aba`).
- Even-length palindromes (the centre between two letters).

## Related problems

- 5 Longest Palindromic Substring, 131 Palindrome Partitioning, 516, 1745.
