## The task

An *uncommon subsequence* of two strings is a string that is a subsequence of **exactly one** of them. Return the
length of the longest uncommon subsequence of `a` and `b`, or −1 if there is none.

## Background

The statement suggests a subsequence DP in the style of the longest common subsequence. No search is needed:
**try the largest candidate first**.

**The longest subsequence of a string is the string itself.** Ask whether a whole string can serve:

- `a ≠ b` with **different lengths:** the longer string cannot be a subsequence of the shorter one, so it is
  uncommon. Nothing longer exists.
- `a ≠ b` with **equal length:** a string is a subsequence of another string of the same length only if they are
  equal, so `a` is not a subsequence of `b`: `a` is uncommon, with length `len(a) = len(b)`.
- `a = b`: every subsequence of one is a subsequence of the other: no uncommon subsequence, −1.

So the answer is `max(len(a), len(b))` unless the strings are equal.

**The lesson.** Before reaching for a general technique, test the **extreme candidates** (the whole input, the
empty set, the largest or smallest element). An optimisation question often collapses once you ask whether the
obvious best candidate is feasible. Problem 522 extends this to many strings: the candidates are again whole
strings, each checked against the others with the subsequence test of problem 392.

## Approaches

### 1. If the strings differ, the longer one itself is the answer

**Complexity.** O(n) for the comparison.

<!-- code: compare_whole_strings -->

## The general form

*Puzzles settled by examining the extreme candidate:*

- 521 Longest Uncommon Subsequence I (the whole string).
- 522 Longest Uncommon Subsequence II (whole strings, checked pairwise).
- 292 Nim Game, 1025 Divisor Game, 877 Stone Game (a short argument replaces the search).
- 1332 Remove Palindromic Subsequences (the answer is always 0, 1 or 2).
- 2038-style counting games (count the available moves instead of simulating).

## Edge cases

- Equal strings (−1).
- One string a subsequence (or prefix) of the other (the longer one still wins).
- Equal lengths with a single differing letter.

## Related problems

- 522 Longest Uncommon Subsequence II, 392 Is Subsequence, 1143 Longest Common Subsequence, 1332.
