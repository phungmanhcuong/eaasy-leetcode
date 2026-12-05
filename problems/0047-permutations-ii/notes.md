## The task

Return every **distinct** ordering of a list of integers that may contain equal values.

## Background

With repeated values, the plain permutation search (46) produces each result several times: `[1a, 1b, 2]` and
`[1b, 1a, 2]` look the same. The number of distinct arrangements of a multiset is

```text
n! / (c1! · c2! · …)        where ci is the number of copies of the i-th distinct value
```

(`[1, 1, 2]`: 3! / 2! = 3.) The division by `ci!` says exactly what must be removed: the orderings of equal
copies among themselves.

**Fix the order of equal copies.** If copies of the same value may only be used **in their left-to-right order**,
each distinct arrangement is produced by exactly one path. In code, after sorting:

```text
skip index i  if  nums[i] == nums[i-1]  and  copy i-1 is not in the current arrangement
```

"Copy `i−1` not used" means it is still available at this level, so choosing copy `i` now would be the same move
as choosing copy `i−1`: skip it.

**Or remove the copies from the picture.** Keep a count per distinct value and loop over the distinct values. Two
equal copies are then never two different choices, and no rule is needed.

## Approaches

### 1. Sort, backtrack, skip a duplicate whose twin is unused

**Complexity.** One path per distinct arrangement; with all values distinct that is O(n · n!). Extra space O(n).

**Choose it when** asked this question right after 46: one added line.

> [!NOTE]
> Writing the condition as `used[i - 1]` instead of `!used[i - 1]` also gives correct output, by forcing the
> copies into right-to-left order, but it prunes later and visits many more dead paths. `!used[i - 1]` is the
> efficient form.

<!-- code: backtracking_skip -->

### 2. Backtrack over distinct values with remaining counts

**Complexity.** Proportional to the number of distinct arrangements times `n`; the loop runs over distinct values
only.

**Choose it when** you want the version that cannot go wrong by a negation, or the input comes as counts
(arrangements of letters of a word, 1079 Letter Tile Possibilities).

<!-- code: backtracking_counts -->

## The general form

See the table in [problem 40](../0040-combination-sum-ii/README.md): *enumerate arrangements or selections of a
multiset, each once*, either by "sort and skip equal neighbours at the same level" or by counting distinct
values. The next-permutation stepper (approach 3 of problem 46) is a third way: it never produces a duplicate.

## Edge cases

- All values equal: one result.
- No duplicates: it must behave like problem 46.
- Duplicates that are not neighbours in the input (the reason for sorting).

## Related problems

- 46 Permutations, 31 Next Permutation, 40 Combination Sum II, 90 Subsets II, 1079 Letter Tile Possibilities.
