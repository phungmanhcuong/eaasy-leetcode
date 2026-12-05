## The task

Same as [problem 3398](../3398-smallest-substring-with-identical-characters-i/README.md), with strings up to 10⁵ characters.

## Background

The solution of 3398 is already O(n log n), so it handles the bigger input unchanged. See 3398 for why `L = 1` needs its own check.

## Approaches

### 1. Binary search the longest allowed run L; for L = 1 the string must alternate (count flips against both patterns); for L >= 2 a run of length m needs m / (L + 1) flips

**Complexity.** O(n log n).

<!-- code: search_run_length -->

## The general form

*Binary search the answer, with an O(n) check.*

- 3399 Smallest Substring With Identical Characters II.
- 3398 Smallest Substring With Identical Characters I.

## Edge cases

- One long run.

## Related problems

- 3398.
