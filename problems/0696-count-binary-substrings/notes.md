## The task

Count the non-empty substrings of a binary string that have the same number of 0s and 1s, with **all the 0s
grouped together and all the 1s grouped together** (such as `0011` or `10`). Occurrences at different positions
count separately.

## Background

**What a valid substring looks like.** It is a block of one character followed by an equally long block of the
other: `0ᵏ1ᵏ` or `1ᵏ0ᵏ`. Such a substring lies **across the boundary between two neighbouring runs** of the
string, taking the last `k` characters of the left run and the first `k` of the right run.

**Count per boundary.** If the two runs have lengths `a` and `b`, then `k` can be `1, 2, …, min(a, b)`:

```text
0 0 0 1 1        runs 3 and 2  →  "01", "0011"            min(3, 2) = 2 substrings
```

So the answer is the sum of `min(a, b)` over all pairs of **adjacent** runs. The run lengths never need to be
stored: the previous run's length and the current one suffice.

**The expansion view** arrives at the same count from the other side: every position where the character
changes is a centre; expand outwards while the left part stays uniform and the right part stays uniform. Each
successful step is one substring. The total work is bounded by the sum of `min(a, b)` + number of boundaries:
linear.

**Run-length thinking.** Whenever a condition is about blocks of equal characters, compress the string into
run lengths first (443, 38, 1446, 1759, 2110): the problem usually becomes arithmetic on a short list.

## Approaches

### 1. For each pair of neighbouring runs add the length of the shorter one

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: adjacent_runs -->

### 2. At every position where the character changes, expand outwards while both sides stay uniform

**Complexity.** O(n) time, O(1) space.

**Choose it when** you think of it as "expand around a centre" (as for palindromes, problem 647).

<!-- code: expand_at_boundaries -->

## The general form

*Count substrings determined by the run structure of the string:*

- 696 Count Binary Substrings (Σ min of adjacent runs).
- 1759 Count Number of Homogenous Substrings (Σ L(L + 1)/2 per run).
- 1513 Number of Substrings With Only 1s.
- 647 Palindromic Substrings (expansion around centres).
- 525 Contiguous Array (equal 0s and 1s **without** the grouping condition: prefix balance + hash map).

## Edge cases

- A single run (0).
- Runs of very different lengths (limited by the shorter).
- Alternating characters (every boundary gives exactly 1).

## Related problems

- 525 Contiguous Array, 647 Palindromic Substrings, 1759, 443 String Compression.
