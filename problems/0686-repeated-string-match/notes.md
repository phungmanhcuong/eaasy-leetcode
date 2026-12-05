## The task

Return the minimum number of times string `a` must be repeated so that `b` is a substring of the result, or −1
if no number of repetitions works.

## Background

**How many copies can possibly be needed?** If `b` occurs in `a a a …`, an occurrence starts **inside the first
copy** (the text is periodic with period `|a|`, so any occurrence can be shifted left by whole periods). An
occurrence that starts at offset `s < |a|` ends at `s + |b|`, so it fits into

```text
q = ⌈|b| / |a|⌉ copies      or      q + 1 copies
```

`q` copies are the minimum for the length alone; one extra copy covers a late start. If `b` is not found in
`q + 1` copies it never will be. So **at most two searches** are needed, and the answer is `q`, `q + 1` or −1.

**The cost of the search.** `indexOf` / `in` are simple to use; their worst case in Java is O(n·m) (naive
matching), though typical inputs are fast. A guaranteed linear bound comes from KMP (problem 28).

**KMP without building the repeated string.** Run the KMP matcher over the *virtual* text whose `i`-th
character is `a[i mod |a|]`, for `i < |a| + |b|` (enough for any start inside the first copy). When the pattern
completes at text position `i`, the occurrence ends inside copy number `⌊i / |a|⌋ + 1`, which is the answer:
the first occurrence found is the leftmost, so it needs the fewest copies. O(|a| + |b|) time, O(|b|) memory.

**A quick rejection:** if `b` contains a letter that `a` lacks, the answer is −1 at once.

## Approaches

### 1. Repeat a until it is at least as long as b; test that and one more copy

**Complexity.** Two substring searches over a text of length O(|a| + |b|).

**Choose it when** asked this question.

<!-- code: repeat_and_search -->

### 2. KMP over the virtual text a a a ..., indexing a modulo its length

**Complexity.** O(|a| + |b|) time, O(|b|) space.

**Choose it when** a worst-case linear bound is required.

<!-- code: kmp_cyclic -->

## The general form

*Questions about a string repeated or rotated: reason about one period, search in two copies.*

- 686 Repeated String Match (⌈|b|/|a|⌉ or one more copy).
- 796 Rotate String (`goal` is a rotation of `s` iff it occurs in `s + s`).
- 459 Repeated Substring Pattern (`s` occurs inside `(s + s)` with both ends trimmed).
- 28 Find the Index of the First Occurrence (KMP).
- 466 Count The Repetitions (cycle detection over repetitions).

## Edge cases

- `b` already inside one copy of `a`.
- `b` starts near the end of a copy (the extra copy).
- `b` shorter than `a`.
- Impossible: missing letters, or the right letters in the wrong order.

## Related problems

- 28 Find the Index of the First Occurrence in a String, 459 Repeated Substring Pattern, 796 Rotate String.
