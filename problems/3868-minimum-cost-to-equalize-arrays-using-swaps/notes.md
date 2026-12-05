## The task

Swapping inside one array is free. Swapping `nums1[i]` with `nums2[i]` costs 1. Return the least cost to make the two arrays equal (as arrays), or −1.

## Background

**Only counts matter.** Free swaps inside an array can put its numbers in any order. So the arrays can be made equal exactly when they hold the same
numbers with the same counts.

**Each value splits in half.** A value appearing `c` times in total needs `c/2` in each array, so `c` must be even. If `nums1` has `a` copies, it has
`a − c/2` too many (if positive).

**One paid swap fixes two surpluses.** Line up a surplus number of `nums1` with a surplus number of `nums2` (free swaps), then swap them across. The
two surplus totals are equal, so the answer is `nums1`'s total surplus.

## Approaches

### 1. Free swaps inside an array mean only the counts matter; each value's total count must be even, and each array needs half of it; one paid swap moves one surplus value from nums1 and one from nums2 at once, so the answer is nums1's total surplus

**Complexity.** O(n).

<!-- code: count_surplus -->

## The general form

*Balancing two multisets with exchanges: count each side's surplus; one exchange fixes one on each side.*

- 3868 Minimum Cost to Equalize Arrays Using Swaps.
- 2499 Minimum Total Cost to Make Arrays Unequal.

## Edge cases

- A value with an odd total count (−1).

## Related problems

- 2561.
