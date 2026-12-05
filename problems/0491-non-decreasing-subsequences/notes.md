## The task

Return all **different** non-decreasing subsequences of an array that have at least two elements (n ≤ 15).

## Background

**Enumeration by backtracking.** Build a subsequence left to right: at each step choose the next element among
the remaining positions, provided it is not smaller than the last one chosen. Every partial result with at
least two elements is an answer (not only the leaves of the search).

**The real problem: duplicates.** Equal values at different indices generate the same subsequence several
times: in `[4, 6, 7, 7]`, `[4, 7]` arises from either 7.

**Why the usual trick does not work here.** Problems 40 and 90 remove duplicates by **sorting** and skipping
`nums[i] == nums[i − 1]` within one level. Here the array **cannot be sorted** (subsequences must respect the
original order), so equal values are not adjacent and that test misses them (`[4, 3, 4]`).

**The fix: a set per recursion level.** Within one call (one "slot" of the subsequence being filled), remember
which **values** have already been tried as the next element; skip any value seen before. Two branches that
start the slot with the same value would explore the same continuations, and the one with the earlier index
explores a superset of them. So skipping the later one loses nothing.

```text
extend(start):
    used = {}                               ← fresh for this depth
    for i in start … n−1:
        skip if nums[i] < last chosen
        skip if nums[i] in used;   add nums[i] to used
        choose nums[i]; extend(i + 1); un-choose
```

The set belongs to the **level**, not to the whole path: the same value may be used again at a deeper level
(`[7, 7]` is valid).

**The blunt alternative.** Enumerate all 2ⁿ index subsets (n ≤ 15: 32 768), keep those that are non-decreasing,
and deduplicate with a global set of tuples. Simple, and fine at this size; the level-set version avoids
generating duplicates in the first place.

## Approaches

### 1. Backtracking; at each depth, do not start two branches with the same value

**Complexity.** At most 2ⁿ subsequences, each copied in O(n).

**Choose it when** asked this question.

<!-- code: backtracking_level_set -->

### 2. Enumerate all index subsets and collect the valid subsequences in a set

**Complexity.** O(2ⁿ · n) time and memory.

**Choose it when** n is small and a quick, obviously correct version is enough.

<!-- code: bitmask_set -->

## The general form

*Enumerate distinct combinations when the input has duplicates:*

| Problem | Input can be sorted? | How duplicates are avoided |
|---|---|---|
| 90 Subsets II, 40 Combination Sum II | yes | sort; skip equal neighbours within a level |
| 47 Permutations II | yes | sort; use a copy only after the previous equal copy |
| 491 Non-decreasing Subsequences | **no** | a set of values per recursion level |
| 1079 Letter Tile Possibilities | yes (counts) | iterate over distinct letters with counts |

## Edge cases

- Fewer than two elements (nothing).
- All elements equal (one subsequence per length from 2 to n).
- Equal values separated by smaller ones.
- A strictly decreasing array (nothing).

## Related problems

- 90 Subsets II, 40 Combination Sum II, 47 Permutations II, 300 Longest Increasing Subsequence.
