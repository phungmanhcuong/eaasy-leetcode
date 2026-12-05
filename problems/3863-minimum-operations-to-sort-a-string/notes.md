## The task

One operation sorts any substring except the whole string. Return the fewest operations that sort the string, or −1.

## Background

**The last operation leaves one end alone.** So before it, either the first letter is already a smallest letter, or the last letter is a largest one.

- **0:** already sorted.
- **−1:** length 2 and not sorted (only single letters can be sorted).
- **1:** the first letter is a smallest letter (sort the rest), or the last letter is a largest one.
- **2:** a smallest letter appears somewhere before the last position (sorting `s[0 .. n−2]` brings it to the front), or a largest letter appears after
  the first position.
- **3:** otherwise the only smallest letter is last and the only largest is first. One operation cannot fix either end, but three always work: sort
  all but the last, then all but the first (the largest letter reaches the back), then all but the last.

## Approaches

### 1. Sorted: 0. Length 2: impossible. If the first letter is already a smallest letter, or the last letter is a largest letter, one sort of the rest is enough. If a smallest letter can be brought to the front, or a largest to the back, with one sort that leaves the other end alone: 2. Otherwise 3

**Complexity.** O(n).

<!-- code: count_by_ends -->

## The general form

*Operations that can never touch the whole string: reason about what the ends need before the last step.*

- 3863 Minimum Operations to Sort a String.
- 2459 Sort Array by Moving Items to Empty Space.

## Edge cases

- Length 1 (already sorted).
- Length 2, unsorted (−1).

## Related problems

- 2459.
