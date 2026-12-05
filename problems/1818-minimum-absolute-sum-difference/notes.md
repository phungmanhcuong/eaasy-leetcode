## The task

The *absolute sum difference* is the sum of `|nums1[i] − nums2[i]|`. You may replace **one** number of `nums1` by
any other number from `nums1`. Return the smallest possible sum, modulo 10⁹ + 7.

## Background

**Only one position changes**, so find the replacement that saves the most.

**For position `i`, the best replacement is the value of `nums1` closest to `nums2[i]`.** Keep a sorted copy of
`nums1` and binary search for `nums2[i]`; check the neighbours on both sides. The saving is the old difference
minus the new one.

Take the total minus the biggest saving. Compare real totals (64 bits) and take the modulus only at the end.

## Approaches

### 1. Compute the total; for each position, binary search a sorted copy of nums1 for the value closest to nums2[i]; take the biggest saving

**Complexity.** O(n log n).

<!-- code: best_single_swap -->

## The general form

*"Closest available value": a sorted copy plus binary search.*

- 1818 Minimum Absolute Sum Difference.
- 1385 Find the Distance Value Between Two Arrays.

## Edge cases

- Already equal arrays (0).

## Related problems

- 1385.
