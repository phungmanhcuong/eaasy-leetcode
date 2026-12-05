## The task

You may replace every copy of one value `x` with another value `y` (at most once). Return the most neighbouring pairs that can be equal afterwards.

## Background

**What the replacement does.** Pairs that were already equal stay equal (two `x`s both become `y`). Every neighbouring pair made of `x` and `y` becomes
equal. Nothing else changes.

**So pick the best pair of values.** Count, for each pair of different values, how many neighbouring pairs use exactly those two. The answer is the
current equal pairs plus the largest such count.

## Approaches

### 1. Replacing x with y makes every neighbouring (x, y) or (y, x) pair equal and breaks nothing; so add the current equal pairs to the largest count of neighbours with one particular pair of different values

**Complexity.** O(n).

<!-- code: best_value_pair -->

## The general form

*One global replacement: count, for every pair of values, how much it would gain.*

- 4066 Maximum Equal Adjacent Pairs After at Most One Replacement.
- 1218 Longest Arithmetic Subsequence of Given Difference.

## Edge cases

- All values equal (no replacement needed).

## Related problems

- 2559.
