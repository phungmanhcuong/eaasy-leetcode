## The task

Given a list of strings, an *uncommon subsequence* is a string that is a subsequence of **exactly one** of them.
Return the length of the longest uncommon subsequence, or −1.

## Background

[Problem 521](../0521-longest-uncommon-subsequence-i/README.md) for many strings. The same extremal reasoning
removes all the apparent difficulty.

**Only whole strings need to be considered.** Suppose some subsequence `t` of `strs[i]` is uncommon, that is,
not a subsequence of any other string. Then `strs[i]` itself is not a subsequence of any other string either
(if `strs[i]` were inside `strs[j]`, so would `t` be). And `strs[i]` is at least as long as `t`. Therefore the
longest uncommon subsequence, if one exists, **is one of the given strings**.

**The test for a candidate.** `strs[i]` qualifies when it is **not a subsequence of any other string in the
list**. This covers duplicates automatically: a string is a subsequence of an equal string, so two identical
strings disqualify each other.

**The subsequence test** is the greedy two-pointer scan of problem 392: O(L) per pair.

Total: n² pairs × L = 50 · 50 · 10, trivial. Sorting by length in descending order and returning at the first
qualifying string is a small refinement.

**Why not hash all subsequences?** A string of length 10 has up to 1024 subsequences; counting them all in a map
works at these sizes and is unnecessary once the candidate set has been reduced to the strings themselves.

## Approaches

### 1. A string is the answer if it is not a subsequence of any other string; take the longest such

**Complexity.** O(n² · L) time, O(1) extra space.

<!-- code: whole_strings -->

## The general form

See [problem 521](../0521-longest-uncommon-subsequence-i/README.md): *shrink the candidate set by an extremal
argument, then verify each candidate directly.*

- 522 Longest Uncommon Subsequence II (candidates = the input strings).
- 524 Longest Word in Dictionary through Deleting (candidates = dictionary words, tested with 392).
- 792 Number of Matching Subsequences (many candidates against one text: index the text).
- 1898 Maximum Number of Removable Characters (binary search + the subsequence test).

## Edge cases

- All strings equal (−1).
- The longest string duplicated while a shorter one is unique and not contained in any other.
- A short string that is a subsequence of a longer one.
- A single string (it is its own uncommon subsequence).

## Related problems

- 521 Longest Uncommon Subsequence I, 392 Is Subsequence, 524, 792 Number of Matching Subsequences.
