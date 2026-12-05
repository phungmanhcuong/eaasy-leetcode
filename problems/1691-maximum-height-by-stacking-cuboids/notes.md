## The task

Stack some of the cuboids (boxes). You may rotate each one. A box can go on top of another only if each of its
three sides is no bigger than the matching side of the box below. Return the tallest possible stack.

## Background

**Turn every box so its largest side points up.** If box `A` fits on box `B` in some rotation, it also fits
when both are sorted (smallest side, middle side, largest side), and putting the largest side up gives the
most height. So sort each box's sides.

**Then it is a longest-increasing-subsequence problem.** Sort the boxes by their sorted sides. A stack is a
chain in which every side is non-decreasing from top to bottom. `best[i]` = the tallest stack whose lowest box
is box `i`: its height plus the best stack that fits on top of it.

**Related:** 354 (Russian doll envelopes), 1626, 368 (largest divisible subset).

## Approaches

### 1. Turn each cuboid so its largest side is the height (sort its sides), then sort the cuboids; a stack is a chain where every side fits, found with a longest-increasing-subsequence DP on heights

**Complexity.** O(n²) time, O(n) space.

<!-- code: sorted_lis -->

## The general form

*Nesting / stacking with several dimensions: normalise each item, sort, then an LIS-style DP.*

- 1691 Maximum Height by Stacking Cuboids.
- 354 Russian Doll Envelopes.
- 1626 Best Team With No Conflicts.

## Edge cases

- One box.
- Several copies of the same box in different rotations.

## Related problems

- 354, 1626.
