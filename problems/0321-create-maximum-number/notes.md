## The task

Two arrays of digits represent two numbers. Build the **largest possible number of exactly `k` digits** by
taking digits from both arrays, keeping the relative order of the digits taken from the same array. Return it as
an array of digits.

## Background

A hard problem that falls apart into three known pieces once the right question is asked: **how many digits come
from each array?** If `i` digits come from the first array, `k − i` come from the second. Try every `i` (at most
`k + 1` values). For a fixed split:

**Piece 1: the largest subsequence of a given length from one array.** This is problem 402 / 1673 turned to
"largest": a **monotonic stack** with a removal budget. Scan the digits; while the top of the stack is smaller
than the new digit and digits may still be dropped (`drop = length of array − wanted length`), pop. A larger
digit earlier always wins, as in problem 316.

**Piece 2: the largest merge of two sequences** (problem 1754). Take the next digit from whichever sequence has
the larger head. The subtle case is **equal heads**: the choice matters because of what comes *after* them.
The rule is to compare the **whole remaining suffixes** in dictionary order and take from the larger one:

```text
a = 6 7      b = 6 0 4        heads equal; suffix [6,7] > [6,0,4]  → take from a: the 7 becomes reachable first
```

Taking from the larger suffix exposes its better continuation sooner; if one suffix is a prefix of the other,
the longer one counts as larger.

**Piece 3: keep the best candidate** over all splits, again by dictionary comparison (all candidates have
length `k`).

**Bounds of the split.** `i` cannot exceed `m` or `k`, and `k − i` cannot exceed `n`: `max(0, k − n) ≤ i ≤
min(k, m)`.

**Why not one greedy over both arrays at once?** Choosing "the largest digit available in either array" needs to
know how many digits must still be left on each side, and a tie between arrays cannot be resolved locally.
Fixing the split first removes that coupling: each array is then handled on its own, and the interaction is
confined to the merge.

## Approaches

### 1. For every split of k: best subsequence of each array (monotonic stack), then the largest merge

**Complexity.** For each of up to `k + 1` splits: O(m + n) for the two subsequences and O(k²) in the worst case
for the merge with suffix comparisons. Total O(k·(m + n + k²)) in the worst case; with m, n ≤ 500 this is far
below the bound in practice because suffix comparisons usually stop after a few digits.

<!-- code: split_pick_merge -->

## The general form

See the "monotonic stack with a removal budget" table in
[problem 316](../0316-remove-duplicate-letters/README.md). The composition used here, *enumerate how a budget is
divided between two independent parts, solve each part, combine*, appears in:

- 321 Create Maximum Number (split of k between two arrays).
- 1754 Largest Merge Of Two Strings (the merge alone).
- 4 Median of Two Sorted Arrays (how many of the lower half come from each array: binary search on the split).
- 123 Best Time to Buy and Sell Stock III (a split day between two trades).

## Edge cases

- `k = m + n`: nothing is dropped, only the merge matters.
- Everything taken from one array.
- Equal heads during the merge (compare the rest, not just the next digit).
- Zeros (leading zeros are allowed: the result is an array of digits).

## Related problems

- 402 Remove K Digits, 1673 Find the Most Competitive Subsequence, 1754 Largest Merge Of Two Strings, 316 Remove
  Duplicate Letters.
