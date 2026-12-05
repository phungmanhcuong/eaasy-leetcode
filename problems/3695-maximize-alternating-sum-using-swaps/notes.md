## The task

The alternating sum is `nums[0] − nums[1] + nums[2] − …`. You may swap the pairs of positions listed in `swaps`, any number of times. Return the
largest alternating sum.

## Background

**Each connected group can be rearranged freely.** Union-find joins positions linked by swaps; within a group, any order is reachable.

**Inside a group.** Its even positions are added and its odd positions subtracted. So put the group's largest values on its even positions.

## Approaches

### 1. Swaps let you rearrange each connected group of positions freely; in each group, put the largest values on the even positions (added) and the rest on the odd positions (subtracted)

**Complexity.** O(n log n).

<!-- code: sort_within_groups -->

## The general form

*Free swaps within groups: union-find, then sort each group into the best order.*

- 3695 Maximize Alternating Sum Using Swaps.
- 1202 Smallest String With Swaps.

## Edge cases

- No swaps (the plain alternating sum).

## Related problems

- 1202.
