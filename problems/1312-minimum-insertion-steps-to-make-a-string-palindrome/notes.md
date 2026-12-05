## The task

Insert as few characters as possible (anywhere) to turn the string into a palindrome. Return that number.

## Background

**Look at the two ends.** For the piece `s[i..j]`:

- if the first and last letters are **equal**, they already match: solve the inside `s[i+1..j−1]`;
- if not, one of them needs a partner inserted on the other side: pay 1 and solve the piece without that
  letter.

```text
need[i][j] = need[i+1][j−1]                          if s[i] = s[j]
need[i][j] = 1 + min(need[i+1][j], need[i][j−1])     otherwise
```

**A shortcut through a famous problem.** The letters you keep without adding partners form a palindrome
inside the string (a *palindromic subsequence*). Keep the longest one; every other letter needs exactly one
inserted partner:

```text
insertions = n − (longest palindromic subsequence)
```

and the longest palindromic subsequence equals the **LCS of the string and its reverse** (516, 1143).

**Related:** 516 (longest palindromic subsequence), 1143 (LCS), 583 (deletions to make two strings equal),
1216 (valid palindrome with k removals).

## Approaches

### 1. Insertions needed = length - longest palindromic subsequence, which is the LCS of the string and its reverse

**Complexity.** O(n²) time, O(n) space.

**Choose it when** asked this question.

<!-- code: lps_via_lcs -->

### 2. Interval DP: equal ends cost nothing, otherwise insert a copy of one end

**Complexity.** O(n²) time and space.

<!-- code: interval_dp -->

## The general form

*Make a string a palindrome cheaply: compare the two ends, or use the longest palindromic subsequence.*

- 1312 Minimum Insertion Steps to Make a String Palindrome.
- 516 Longest Palindromic Subsequence.
- 1143 Longest Common Subsequence.
- 1216 Valid Palindrome III.

## Edge cases

- Already a palindrome (0).
- All letters different (`n − 1`).
- One letter.

## Related problems

- 516, 1143, 1216.
