## The task

While typing `name`, some keys may have been held too long, producing a character **one or more extra
times**. Decide whether `typed` could be the result.

## Background

**Run-length view.** A long press only lengthens a **run** of equal characters. So `typed` is valid exactly
when both strings have the same sequence of run letters and each run in `typed` is at least as long as the
corresponding run in `name`:

```text
name   s  a  ee  d          saeed
typed  ss aa e   dd         the run "e" is shorter than "ee" → false
```

**Two pointers without building the runs.** Walk through `typed`. Each character must be either

- the next unmatched character of `name` (advance in `name`), or
- a repeat of the previous typed character (a long press).

Otherwise fail. At the end all of `name` must have been consumed.

Preferring "match the name" over "treat as a long press" is safe: when both are possible the characters are
equal, and consuming `name` first never prevents later repeats from being absorbed.

**Pitfalls.**

- `typed` ends early (name not finished) → false.
- A trailing wrong letter after the name is complete (`alexxr`) → false: the else-branch still has to run when
  `i` is past the end.
- The very first typed character must match (`j == 0` has no previous character).

**Run-length comparison** is the common core of 809 (expressive words: stretched runs need length ≥ 3), 443
(compress), 38 (count and say), 1446.

## Approaches

### 1. Walk typed; each character either matches the next character of name or repeats the previous typed character

**Complexity.** O(n + m) time, O(1) space.

**Choose it when** asked this question.

<!-- code: two_pointers -->

### 2. Split both strings into runs: same letters in the same order, and every typed run at least as long

**Complexity.** O(n + m) time.

**Choose it when** the rule should be visible in the code.

<!-- code: compare_runs -->

## The general form

See [problem 809](../0809-expressive-words/README.md): comparing two strings run by run.

- 925 Long Pressed Name (typed run ≥ name run).
- 809 Expressive Words (stretched run must reach length 3).
- 443 String Compression, 38 Count and Say.
- 392 Is Subsequence (the two-pointer skeleton without the repeat rule).
- 844 Backspace String Compare.

## Edge cases

- `typed` shorter than `name`.
- Doubled letters in `name` (the typed run must be at least as long).
- Extra different letters at the end or in the middle.
- Identical strings.

## Related problems

- 809 Expressive Words, 392 Is Subsequence, 443 String Compression.
