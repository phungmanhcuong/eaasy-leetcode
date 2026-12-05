## The task

One operation swaps the values of two nodes on the same level. Return the fewest operations to make every level's values
increasing from left to right. All values are different.

## Background

**Each level on its own.** The fewest swaps to sort a list of different values: look at where each value has to go. That
forms cycles (value at place 0 belongs at place 3, the value at place 3 belongs at place 1, …, back to 0). A cycle of
length `c` needs exactly `c − 1` swaps.

## Approaches

### 1. Go level by level; to sort a level with swaps, follow where each value must go: every cycle of length c needs c - 1 swaps

**Complexity.** O(n log n).

<!-- code: cycles_per_level -->

## The general form

*Fewest swaps to sort distinct values: count the cycles of "where each value must go".*

- 2471 Minimum Number of Operations to Sort a Binary Tree by Level.
- 765 Couples Holding Hands.

## Edge cases

- Already sorted levels (0).

## Related problems

- 765.
