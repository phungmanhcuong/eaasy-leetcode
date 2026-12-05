## The task

One operation swaps `nums1[i]` and `nums2[i]` (same index). Make the last number of each array the largest in its array. Return the
fewest swaps, or −1.

## Background

**First decide the last pair.** Either it stays, or it is swapped (one operation). That fixes the two maximums the arrays must end
with.

**Then each earlier pair is on its own.** A pair is fine if both numbers are at most their array's last value. If not, maybe it is
fine after a swap (one operation). If neither works, this choice is impossible.

Try both choices for the last pair and keep the cheaper one.

## Approaches

### 1. Decide whether to swap the last pair; then each earlier pair is fine as it is, fine after a swap (count 1), or impossible; try both choices for the last pair and keep the smaller count

**Complexity.** O(n).

<!-- code: two_cases -->

## The general form

*Swaps at the same index with a goal set by one position: fix that position both ways, then check the rest one by one.*

- 2934 Minimum Operations to Maximize Last Elements in Arrays.
- 801 Minimum Swaps To Make Sequences Increasing.

## Edge cases

- Impossible both ways (−1).

## Related problems

- 801.
