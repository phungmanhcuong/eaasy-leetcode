## The task

Return the length of the longest **subsequence** of a string that is a palindrome (characters need not be
adjacent).

## Background

Compare with problem 5, the longest palindromic **substring**: there the palindrome is contiguous and expanding
around a centre works. For a subsequence, characters may be skipped anywhere, and the tool is **interval DP**.

**Think from the two ends.** Let `best(i, j)` be the answer for the substring `s[i … j]`.

- If `s[i] == s[j]`, both ends can be the outermost pair of the palindrome:
  `best(i, j) = best(i+1, j−1) + 2`. (Taking them is never worse: any palindrome inside can be wrapped by this
  pair.)
- Otherwise at least one of the two ends is not used: `best(i, j) = max(best(i+1, j), best(i, j−1))`.
- Base: `best(i, i) = 1`, and an empty interval gives 0.

O(n²) states, O(1) each. The table is filled with `i` going down and `j` going up, and since row `i` only needs
row `i + 1`, one array plus a variable for the diagonal value suffices.

**The same answer by a reduction.** A palindromic subsequence of `s` reads the same in `s` and in
`reverse(s)`, so it is a common subsequence of the two; and the **longest common subsequence** of `s` and its
reverse has exactly the length of the longest palindromic subsequence. Reducing to a known problem (1143) is
often the fastest route to a correct solution.

**A family of answers from one table.**

- 1312 Minimum Insertion Steps to Make a String Palindrome = `n − LPS`.
- 1216 Valid Palindrome III (delete at most k) ⟺ `n − LPS ≤ k`.
- 730 Count Different Palindromic Subsequences (count instead of maximise: a harder DP of the same shape).

## Approaches

### 1. Interval DP: match the two ends or drop one of them

**Complexity.** O(n²) time, O(n) space with the rolling row.

**Choose it when** asked this question.

<!-- code: interval_dp -->

### 2. Longest common subsequence of the string and its reverse

**Complexity.** O(n²) time, O(n) space.

**Choose it when** you have the LCS routine at hand; state why the reduction is valid.

<!-- code: lcs_with_reverse -->

## The general form

*Palindromes by interval DP, deciding at the two ends:*

| Problem | Recurrence at (i, j) |
|---|---|
| 516 Longest Palindromic Subsequence | ends equal: inner + 2; else the better of dropping one end |
| 1312 Minimum Insertion Steps | ends equal: inner; else 1 + the cheaper side |
| 647 Palindromic Substrings, 5 | ends equal **and** inner is a palindrome (substring: no dropping) |
| 132 Palindrome Partitioning II | cuts over a palindrome table |
| 1771 Maximize Palindrome Length From Subsequences | LPS of the concatenation with a constraint |

## Edge cases

- A single character.
- No repeated character (the answer is 1).
- The whole string a palindrome.
- Equal characters only at the two ends with different characters between.

## Related problems

- 5 Longest Palindromic Substring, 1143 Longest Common Subsequence, 1312, 647 Palindromic Substrings.
