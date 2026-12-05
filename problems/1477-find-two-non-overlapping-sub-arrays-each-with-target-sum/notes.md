## The task

Find two subarrays that do not overlap, each with sum exactly `target`, such that their total length is as
small as possible. Return that total, or −1. (All numbers are positive.)

## Background

**Step 1: find every subarray with sum `target`.** All numbers are positive, so a sliding window works: grow
it on the right, and shrink it from the left while the sum is too big.

**Step 2: pair them without overlap.** Keep `bestUpTo[i]` = the length of the shortest good subarray that
ends at index `i` or earlier. When the window finds a good subarray from `left` to `right`, the best partner
that does not overlap is `bestUpTo[left − 1]`. Take the smallest total over all such pairs.

**Why not just take the two shortest?** They may overlap (see the "overlapping best ones" test). The
"best before this point" table handles that.

**Related "best on each side" problems:** 1031 (two non-overlapping subarrays), 689, 123.

## Approaches

### 1. Slide a window to find every subarray with sum target; remember the shortest one ending at or before each index; pair each new one with the best one that ends before it starts

**Complexity.** O(n) time and space.

<!-- code: best_before_and_window -->

## The general form

*Two non-overlapping pieces: for each piece, combine it with the best piece that ends before it.*

- 1477 Find Two Non-overlapping Sub-arrays Each With Target Sum.
- 1031 Maximum Sum of Two Non-Overlapping Subarrays.
- 689 Maximum Sum of 3 Non-Overlapping Subarrays.

## Edge cases

- Only one good subarray (−1).
- The two shortest good subarrays overlap.

## Related problems

- 1031, 689.
