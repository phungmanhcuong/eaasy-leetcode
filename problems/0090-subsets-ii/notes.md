## The task

Return every distinct subset of a list of integers that may contain equal values. `[1, 2]` chosen with the first
2 and with the second 2 is the same subset and appears once.

## Background

Problem 78 with duplicates in the input. A multiset with value counts `c₁, c₂, …` has
`(c₁ + 1)(c₂ + 1)…` distinct sub-multisets (choose 0 … cᵢ copies of each value), not 2ⁿ: for `[1, 2, 2]` that is
2 · 3 = 6.

Both ways of generating subsets from problem 78 need one rule added, and it is the same idea each time:
**a later copy of a value may only be used on top of the previous copy.**

- **Backtracking.** After sorting, at one level of the recursion try each distinct value once:
  `if i > start and nums[i] == nums[i-1]: skip` (the rule of 3Sum and problem 40). The first copy at a level is
  allowed; deeper levels add further copies.
- **Cascading.** In problem 78 each new element doubled the whole list. A *repeated* element must extend only the
  subsets that were **created in the previous step** (those already contain the previous copy). Extending the
  older subsets as well would rebuild what the previous copy already built.

## Approaches

### 1. Sort, backtrack, skip equal values at the same level

**Complexity.** One node per distinct subset, each copied in O(n): O(n · 2ⁿ) in the worst case (no duplicates).

**Choose it when** asked this question after 78: one added line.

<!-- code: backtracking_skip -->

### 2. Extend only the newest subsets for a repeated value

**Complexity.** The same; no recursion. Extra space O(n), for the sort.

**Choose it when** you want the iterative version; the `new_start` index is the entire difference from problem
78's cascading solution.

<!-- code: cascading -->

## The general form

See the table in [problem 40](../0040-combination-sum-ii/README.md): *enumerate selections or arrangements of a
multiset, each once.* A third formulation that always works: count the copies of each distinct value and choose
how many to take (0 … count).

## Edge cases

- All values equal: `n + 1` subsets.
- No duplicates: it must match problem 78 (2ⁿ subsets).
- Duplicates that are not adjacent in the input (hence the sort).

## Related problems

- 78 Subsets, 40 Combination Sum II, 47 Permutations II, 491 Non-decreasing Subsequences.
