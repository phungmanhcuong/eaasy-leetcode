## The task

Decide whether, for **every** integer from 1 to `n`, its binary representation is a substring of the binary
string `s` (`|s| ≤ 1000`, `n ≤ 10⁹`).

## Background

**Do not iterate over `1 … n`**: `n` can be 10⁹. Turn the question around: **which numbers does `s`
contain?**

**Enumerate substrings as numbers.** A binary representation has no leading zero, so only substrings
starting with `1` count. From each such start, extend to the right while the value stays `≤ n`; since the
value at least doubles... grows with every added character, at most `log₂ n + 1 ≈ 30` extensions are made per
start. Collect the values in a set: at most `30 · |s|` of them.

**Counting finishes the job.** All collected values lie in `[1, n]`. They cover the whole range iff there
are exactly `n` distinct ones.

**An immediate consequence.** `s` contains at most `30 · |s| = 30,000` different values, so for larger `n`
the answer is false without further work; the same code returns it naturally.

**Why checking only the upper half would also work.** If `x` is a substring, so is `⌊x / 2⌋` (drop the last
bit): it suffices that all numbers in `(n/2, n]` appear. A classic shortcut, but it still needs a bound on
`n` to be fast.

**Pattern.** *When the query range is huge but the object is small, enumerate what the object can produce
and compare counts*: 1461 (does a string contain all binary codes of size k: a set of substrings and a
count), 187 (repeated DNA sequences), 2261.

## Approaches

### 1. Collect the values of all substrings that start with 1 and do not exceed n; all of 1..n are present iff exactly n values were found

**Complexity.** O(|s| · log n) time and space.

<!-- code: collect_values -->

## The general form

*Does a string contain all members of a family of codes: collect its substrings' codes and count.*

- 1016 Binary String With Substrings Representing 1 To N.
- 1461 Check If a String Contains All Binary Codes of Size K.
- 187 Repeated DNA Sequences (rolling code of fixed length).
- 1239-style set constructions; 753 Cracking the Safe (build the shortest such string: de Bruijn).

## Edge cases

- `n` far larger than the string can cover (false).
- A string without any `1`.
- `n = 1`.
- Values present only with leading zeros before them (the zeros are skipped as starts).

## Related problems

- 1461, 187 Repeated DNA Sequences, 753 Cracking the Safe.
