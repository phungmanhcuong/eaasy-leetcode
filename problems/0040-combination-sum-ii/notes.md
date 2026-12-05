## The task

From a list of positive integers that **may contain equal values**, return every distinct combination that adds
up to a target. Each list element may be used at most once.

## Background

Problem 39 with two changes: an element is used once (`i + 1` in the recursive call), and the input has
duplicates. The second change is the real one: `[1, 1, 6]` must appear once although there are two ways to pick
"a 1 and the 6".

**Removing duplicates by construction.** Do not collect results in a set; make the search unable to produce a
duplicate. After sorting, equal values are neighbours, and the rule is the one from 3Sum (15):

> At one level of the recursion (one position of the combination), try each distinct **value** only once.

In code: `if i > start and nums[i] == nums[i-1]: continue`. The condition `i > start` (not `i > 0`) is the heart
of it: the *first* copy at a level is allowed, and deeper levels may take further copies, so `[1, 1, 6]` is still
built, but only along one path.

**The same thing said with counts.** A multiset is "distinct values with multiplicities". Deciding *how many
copies* of each distinct value to take (0 … count) lists every sub-multiset exactly once, with no skip rule to
remember. Both views describe the same search tree.

## Approaches

### 1. Sort, backtrack, skip equal values at the same level

**Complexity.** Worst case O(2ⁿ) subsets; the pruning `nums[i] > remaining → stop` and the skip rule keep it far
below that on the test data (n ≤ 100, target ≤ 30). Without the skip rule an input of thirty 1s would visit 2³⁰
paths; with it, 30.

**Choose it when** asked this question: one extra line on top of problem 39.

<!-- code: backtracking_skip -->

### 2. Backtrack over distinct values with their counts

Count the values, then for each distinct value choose a number of copies.

**Complexity.** The same search tree, organised by value.

**Choose it when** the input is naturally a multiset (counts given), or you prefer a rule that cannot be applied
at the wrong level.

<!-- code: backtracking_counts -->

## The general form

*Enumerate sub-multisets or arrangements of a list with repeated values, each once:* sort, and skip a value equal
to its left neighbour **at the same level**.

| Problem | Recursive call | Skip rule |
|---|---|---|
| 40 Combination Sum II | `i + 1` | `i > start and a[i] == a[i-1]` |
| 90 Subsets II | `i + 1` | the same |
| 47 Permutations II | all unused | `a[i] == a[i-1] and not used[i-1]` |
| 15 3Sum, 18 4Sum | loops instead of recursion | the same idea per loop |

## Edge cases

- Equal values that are both needed (`[1, 1, 6]`) versus equal values that would repeat a result.
- A single candidate that would have to be reused (not allowed).
- Many equal small values: the skip rule is what keeps the search from exploding.

## Related problems

- 39 Combination Sum, 90 Subsets II, 47 Permutations II, 216 Combination Sum III.
