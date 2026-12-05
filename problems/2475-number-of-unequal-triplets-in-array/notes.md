## The task

Count the triplets `i < j < k` whose three values are all different.

## Background

**The positions do not matter, only the values.** Any choice of three numbers with different values can be listed in
index order in exactly one way. So count choices of three numbers from three different value groups.

**Count each triple once.** Put the groups in any order and treat each group as the "middle" one: it combines with any
number from an earlier group and any number from a later group: `before · c · after`.

## Approaches

### 1. Group equal values; walk the groups keeping how many numbers came before; a group of size c as the middle value pairs with every earlier and every later number: before * c * after

**Complexity.** O(n).

<!-- code: groups_left_middle_right -->

## The general form

*Count combinations from different groups: fix the middle group, multiply what is before and after.*

- 2475 Number of Unequal Triplets in Array.
- 2222 Number of Ways to Select Buildings.

## Edge cases

- All values equal (0).

## Related problems

- 2222.
