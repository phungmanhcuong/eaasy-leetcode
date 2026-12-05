## The task

The numbers are all different. A *bowl* is a subarray of length at least 3 whose two ends are both bigger than every number between them. Count the
bowls.

## Background

**Pairs that "see" each other.** A bowl is a pair `(i, j)` with something between them, where every number between is smaller than both ends.

**Decreasing stack.** Walk left to right. When number `j` arrives, it pops every smaller number `i` on the stack: everything between `i` and `j` is
smaller than `nums[i]` (otherwise `i` would have been popped earlier), so `(i, j)` is a valid pair. After popping, the number left on top is bigger
than `nums[j]` and everything between them is smaller than `nums[j]`, so that pair is valid too. Count the pairs with a gap of at least 2.

## Approaches

### 1. A bowl is a pair of ends with everything between them smaller than both; walking left to right with a decreasing stack, each number forms such a pair with every number it pops and with the number left on top; count the pairs that have something between them

**Complexity.** O(n).

<!-- code: visible_pairs -->

## The general form

*Pairs where everything between is smaller than both ends: a monotonic stack (each push and pop is one pair).*

- 3676 Count Bowl Subarrays.
- 1944 Number of Visible People in a Queue.

## Edge cases

- A strictly decreasing array (no bowls).

## Related problems

- 1944.
