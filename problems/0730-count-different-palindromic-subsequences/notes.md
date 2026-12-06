## The task

Count the **distinct** non-empty palindromic subsequences of a string over the letters `a`-`d` (length up to
1000), modulo 10⁹ + 7. Two subsequences are the same if they are equal as strings, wherever they come from.

## Background

Counting *distinct* objects is the difficulty: the same palindrome can be extracted in many ways and must be
counted once. Two formulations manage this.

**A. Classify palindromes by their outer letter (the clean idea).** Every palindrome is `c`, `cc`, or `c X c`
with `X` a non-empty palindrome. For an interval `s[i … j]` and a letter `c`, let `lo` and `hi` be the
**first and last** occurrence of `c` inside it. Any palindrome `c X c` that can be found in the interval can
also be found using this **outermost pair** (it leaves the largest possible inside), so

```text
count(i, j) = Σ over letters c that occur in s[i … j]:
                  1                                   the palindrome "c"
                + (1 + count(lo + 1, hi − 1))         if lo < hi:  "cc" and "c X c"
```

Each distinct palindrome is produced exactly once: its outer letter fixes `c`, and the rest is determined
recursively. O(|alphabet| · n²) states and transitions, with precomputed "next occurrence at or after i" and
"previous occurrence at or before j" tables.

**B. The interval DP on the two ends.** `dp[i][j]` for `s[i … j]`:

- **ends differ**: palindromes cannot use both ends: `dp[i+1][j] + dp[i][j−1] − dp[i+1][j−1]`
  (inclusion-exclusion);
- **ends equal (letter c)**: every palindrome `X` of the inside appears as itself and as `c X c`: `2 · inner`.
  Then correct for the copies of `c` inside (`lo` = first, `hi` = last inner occurrence):

| Inner copies of c | Value | Why |
|---|---|---|
| none | `2·inner + 2` | `c` and `cc` are new |
| one | `2·inner + 1` | `c` was already counted inside; `cc` is new |
| two or more | `2·inner − dp[lo+1][hi−1]` | `c`, `cc` already counted; `c X c` for `X` between `lo` and `hi` was counted inside as well as now |

Formulation B is O(n²) with no alphabet factor and works for any alphabet.

**Modulo with subtraction.** Differences can go negative after reduction: add the modulus back in Java (`%` in
Python is already non-negative).

**Contrast.** 647 counts palindromic *substrings* (positions matter, no deduplication); 516 finds the longest
palindromic subsequence; 940 counts distinct subsequences of any kind with a "last occurrence" correction that
is the one-dimensional relative of the table above.

## Approaches

### 1. Interval DP: inclusion-exclusion when the ends differ; when they are equal, double the inside and correct for inner copies of the letter

**Complexity.** O(n²) time and space.

**Choose it when** asked this question.

<!-- code: interval_dp_equal_ends -->

### 2. For each letter take its outermost occurrences in the interval as the outer pair and recurse inside

**Complexity.** O(4·n²) time, O(n²) space plus the occurrence tables; the recursion is slow in Python at the
largest size.

**Choose it when** you want the version whose correctness is easiest to argue.

**On LeetCode.** Accepted in both languages: 22 ms in Java, 530 ms in Python.

<!-- code: per_letter_outermost_pair -->

## The general form

*Count distinct subsequences by fixing a canonical way to produce each one:*

- 730 Count Different Palindromic Subsequences (outermost pair of the outer letter).
- 940 Distinct Subsequences II (subtract what the previous occurrence of the same letter already produced).
- 1930 Unique Length-3 Palindromic Subsequences (first and last occurrence of each letter, distinct middles).
- 115 Distinct Subsequences (count *occurrences* of a fixed target: no deduplication).
- 516, 647 (other palindrome DPs).

## Edge cases

- All letters equal (`aⁿ` has n distinct palindromes).
- All letters different (n).
- One or two inner copies of the outer letter (the three sub-cases).
- Long inputs (modulus; negative intermediate values).

## Related problems

- 940 Distinct Subsequences II, 1930 Unique Length-3 Palindromic Subsequences, 516, 647.
