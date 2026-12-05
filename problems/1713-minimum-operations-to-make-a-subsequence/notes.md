## The task

`target` has all-different numbers. One operation inserts any number anywhere in `arr`. Return the fewest
insertions so that `target` becomes a subsequence of `arr`.

## Background

**Keep as much of `target` as `arr` already has, in order.** That is the longest common subsequence (LCS) of
the two arrays; everything else in `target` must be inserted. The answer is `len(target) − LCS`.

**LCS is too slow here** (10⁵ × 10⁵). But `target` has **distinct** values, which allows a trick: replace each
number in `arr` by its **position** in `target` (and drop numbers not in `target`). A common subsequence is
now just a list of positions that **increase**. So LCS = the longest strictly increasing subsequence, which
takes O(n log n) (see [problem 300](../0300-longest-increasing-subsequence/README.md)).

## Approaches

### 1. Replace each number of arr by its position in target (skip numbers not in target); the longest common subsequence is now the longest strictly increasing subsequence, found in O(n log n)

**Complexity.** O(n log n) time, O(n) space.

<!-- code: positions_then_lis -->

## The general form

*LCS where one sequence has distinct values: map to positions, then find the LIS.*

- 1713 Minimum Operations to Make a Subsequence.
- 300 Longest Increasing Subsequence.
- 1143 Longest Common Subsequence.

## Edge cases

- `arr` already contains `target` in order (0).
- No shared numbers (insert everything).

## Related problems

- 300, 1143.
