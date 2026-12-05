## The task

Can the array be split into groups of exactly `k` **consecutive** numbers (like 3, 4, 5)? Each number is
used once.

## Background

**The smallest number has no choice.** It cannot be in the middle or at the end of a group (nothing smaller
is left to come before it). So it must **start** a group `x, x + 1, …, x + k − 1`.

**Greedy from the smallest value.** Count every value. Go through the values in increasing order. If value
`x` still has `c` copies, all `c` copies start groups, so each of `x … x + k − 1` must still have at least
`c` copies; subtract `c` from each. If one of them is short, the answer is no.

**Quick check first.** If `n` is not a multiple of `k`, it is impossible.

**This is the same problem as 846 (hand of straights).** Related: 659 (split into consecutive runs of length
at least 3), 954 (array of doubled pairs: the smallest value is forced too).

## Approaches

### 1. Sort the distinct values; the smallest remaining value must start a run of k consecutive values

**Complexity.** O(n log n) time (sorting), plus O(n · k) for the subtractions in the worst case.

<!-- code: start_from_smallest -->

## The general form

See [problem 846](../0846-hand-of-straights/README.md): the smallest item has only one possible role.

- 1296 Divide Array in Sets of K Consecutive Numbers.
- 846 Hand of Straights.
- 659 Split Array into Consecutive Subsequences.
- 954 Array of Doubled Pairs.

## Edge cases

- `n` not a multiple of `k`.
- `k = 1` (always possible).
- Duplicates that must go into different groups.
- A missing value inside a group.

## Related problems

- 846, 659, 954.
