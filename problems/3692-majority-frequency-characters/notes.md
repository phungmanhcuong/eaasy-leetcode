## The task

Group the letters of `s` by how often they appear. Return the letters of the group with the most letters (on a tie, the group with the higher count),
in any order.

## Background

**Count, group, compare.** Count each letter, put letters with the same count together, and pick by (group size, count).

## Approaches

### 1. Count each letter, group the letters by their count, and return the largest group (the one with the higher count on a tie)

**Complexity.** O(n).

<!-- code: biggest_group -->

## The general form

*Group items by their count, then compare groups.*

- 3692 Majority Frequency Characters.
- 451 Sort Characters By Frequency.

## Edge cases

- Every letter appears once (all letters).

## Related problems

- 451.
