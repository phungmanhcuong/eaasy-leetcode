## The task

Build a sequence of length `2n − 1` where `1` appears once, every number from 2 to `n` appears twice, and the
two copies of `v` are exactly `v` positions apart. Return the largest such sequence (in dictionary order).

## Background

**Fill from the left, largest number first.** The earliest positions matter most, so at each empty position
try the biggest unused number that fits (both of its places free). If the rest cannot be completed, undo and
try a smaller one: *backtracking*.

**The first complete sequence is the answer**, because we always tried bigger numbers earlier at every
position. In practice the search hardly ever has to undo, so it is fast for `n ≤ 20`.

## Approaches

### 1. Fill the positions from left to right, always trying the largest unused number first; the first complete sequence found is the answer

**Complexity.** Exponential in the worst case; very fast in practice.

<!-- code: fill_largest_first -->

## The general form

*The largest (or smallest) valid arrangement: backtrack, trying the best choice first; the first solution
wins.*

- 1718 Construct the Lexicographically Largest Valid Sequence.
- 1415 The k-th Lexicographical String of All Happy Strings of Length n.

## Edge cases

- `n = 1` (`[1]`).
- `n = 2` (`[2, 1, 2]`).

## Related problems

- 1415.
