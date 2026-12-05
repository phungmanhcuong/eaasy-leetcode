## The task

You may flip up to `numOps` characters of a binary string. Make the longest run of equal characters as short as possible and return its length.

## Background

**Binary search the run length `L`.** If runs of at most `L` are reachable, so are runs of at most `L + 1`.

**Flips for a given `L`.**

- `L ≥ 2`: inside a run of length `m`, flip every `(L + 1)`-th character. That needs `m / (L + 1)` flips, and the flipped character never
  merges with a neighbouring run (it sits strictly inside, or `L ≥ 2` leaves room).
- `L = 1`: the string must alternate. Count the mismatches against `0101…`; the other pattern needs `n` minus that.

`L = 1` is special because a flip at a run's end can join the next run, which the formula above does not see.

## Approaches

### 1. Binary search the longest allowed run L; for L = 1 the string must alternate (count flips against both patterns); for L >= 2 a run of length m needs m / (L + 1) flips

**Complexity.** O(n log n).

<!-- code: search_run_length -->

## The general form

*"Make the longest block as short as possible with k changes": binary search the block length, then count changes per block.*

- 3398 Smallest Substring With Identical Characters I.
- 3399 Smallest Substring With Identical Characters II.

## Edge cases

- `numOps = 0`.
- The answer 1 (fully alternating).

## Related problems

- 3399.
