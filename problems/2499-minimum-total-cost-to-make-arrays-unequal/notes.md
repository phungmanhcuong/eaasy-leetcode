## The task

You may swap any two values inside `nums1`; swapping positions `i` and `j` costs `i + j`. Make `nums1[i] ≠ nums2[i]` at every
position. Return the least total cost, or −1.

## Background

**Bad positions must move.** At every position where the two arrays match, `nums1`'s value has to be swapped away, so each
such position costs at least its own index once.

**Usually they can just swap among themselves.** Swap bad positions with each other, in a rotation, for exactly the sum of
their indexes (position 0 also helps, since it costs nothing). This works as long as no single value fills more than half
of the bad positions, because then every value can land on a bad position holding a different value.

**When one value dominates.** If value `v` takes `c` of the `m` bad positions with `2c > m`, there is no room to spread the
`v`s out. Each extra helper must be a good position whose own values are both different from `v` (so it can take a `v`
without causing a new match). Add the cheapest such positions until `2c ≤ m`. If there are not enough, return −1.

## Approaches

### 1. Positions where nums1 equals nums2 must be swapped, and they can be swapped among themselves for the sum of their indexes, unless one value fills more than half of them; then add the cheapest other positions that hold neither value of that kind, or return -1

**Complexity.** O(n).

<!-- code: bad_positions_and_helpers -->

## The general form

*Rearranging with a "no value in a bad spot" rule: possible unless one value takes more than half; then recruit helpers.*

- 2499 Minimum Total Cost to Make Arrays Unequal.
- 767 Reorganize String.

## Edge cases

- No bad positions (0).
- One value fills almost everything (−1).

## Related problems

- 767.
