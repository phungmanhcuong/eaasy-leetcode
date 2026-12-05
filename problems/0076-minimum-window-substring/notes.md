## The task

Return the shortest contiguous part of `s` that contains every character of `t`, counting repeats (if `t` has two
`a`s the window needs two). Return the empty string when no such part exists.

## Background

**The "shortest window" form of the sliding window.** Problem 3 looked for the *longest valid* window: grow the
right end, shrink the left end while the window is *invalid*. Here the roles flip:

```text
for right in range(n):
    add s[right]
    while the window is valid:          # covers t
        record it                       # it is the shortest valid one ending at `right` so far
        remove s[left]; left += 1
```

The property "covers `t`" is monotone the other way: making a window larger never breaks it. So for each right
end, shrink from the left as far as validity allows; the last valid window before it breaks is the best for that
right end. Both pointers only move forward: O(m) window moves.

**Testing validity in O(1).** Comparing two count tables at every step would cost O(alphabet) each time. Keep
one number instead:

- `need[c]`: how many more copies of `c` the window lacks. It may go **negative**: a surplus.
- `missing`: the total number of letters still lacking.

A letter entering the window reduces `missing` only if `need[c] > 0` (it was really needed). A letter leaving
increases `missing` only if `need[c]` becomes positive (it was not surplus). The window is valid exactly when
`missing == 0`. Letting the counters go negative for letters that are not in `t` at all removes any "is this
letter relevant?" test.

## Approaches

### 1. Sliding window with a count of letters still missing

**Complexity.** Time O(m + n) for `|s| = m`, `|t| = n`; space O(alphabet).

**Choose it when** asked this question.

> [!NOTE]
> The Java version compresses the bookkeeping into post- and pre-decrements: `need[c]-- > 0` tests before
> decrementing, `++need[c] > 0` tests after incrementing. Spelled out, it is the Python version.

<!-- code: window_counts -->

### 2. The same window over the relevant positions only

A best window starts and ends on a letter of `t` (otherwise it could be shortened). First collect the positions
of such letters, then slide over that list. Validity is tracked as "number of distinct letters whose required
count is reached".

**Complexity.** Still O(m + n) overall, but the window loop runs over the filtered list only.

**Choose it when** `s` is very long and letters of `t` are rare in it; also a second way to track validity
(per-letter satisfaction) that is needed when counts must match exactly (438, 567).

<!-- code: filtered_window -->

## The general form

*Shortest window that satisfies a "has enough of everything" condition:*

| Problem | Valid when |
|---|---|
| 76 Minimum Window Substring | the window covers the multiset `t` |
| 209 Minimum Size Subarray Sum | sum ≥ target (positive numbers) |
| 632 Smallest Range Covering Elements from K Lists | every list is represented |
| 1234 Replace the Substring for Balanced String | the letters **outside** the window are within quota |
| 727 Minimum Window Subsequence | `t` appears as a subsequence: needs DP or a two-direction scan, not counts |

Fixed-size relatives (438, 567, 30) compare exact counts instead of "at least".

## Edge cases

- `t` longer than `s`; a letter of `t` absent from `s`.
- `t` with repeated letters.
- Upper and lower case are different letters.
- Surplus copies inside the best window (`bba` / `ab`).

## Related problems

- 3 Longest Substring Without Repeating Characters, 209 Minimum Size Subarray Sum, 438 Find All Anagrams,
  567 Permutation in String, 30 Substring with Concatenation of All Words.
