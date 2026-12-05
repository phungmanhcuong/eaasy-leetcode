## The task

Find the shortest contiguous subarray such that sorting **only that subarray** makes the whole array sorted in
non-decreasing order. Return its length (0 if the array is already sorted). The follow-up asks for O(n).

## Background

**Compare with the sorted array.** Sort a copy. Positions where the original and the copy agree at the front
and at the back are already in their final place; the subarray runs from the **first** position that differs
to the **last**. O(n log n), and it serves as a definition of the answer.

**The O(n) characterisation.** An element is in its final place exactly when everything before it is ≤ it and
everything after it is ≥ it. So:

- the subarray's **right end** is the **last** index `i` with `nums[i] < max(nums[0 … i−1])` (some larger value
  stands to its left, so it must move left);
- the subarray's **left end** is the **first** index `i` with `nums[i] > min(nums[i+1 … n−1])` (some smaller
  value stands to its right).

A left-to-right pass with a running maximum finds the right end; a right-to-left pass with a running minimum
finds the left end. Two passes, O(1) memory.

**The tempting wrong solution** finds the first descent from the left and the first descent from the right and
returns what lies between. That is only the *core* of the disorder: the subarray must be **widened** to include
every element outside it that is larger than the core's minimum (on the left) or smaller than its maximum (on
the right). In `[1, 2, 4, 5, 3]` the only descent is at the end, yet 4 and 5 must be included. The running
max/min formulation performs this widening automatically.

**Equal values.** An element equal to its neighbour is not out of place by itself; what counts is whether a
strictly larger value stands before it (or a strictly smaller one after it). In `[1, 3, 2, 2, 2]` all three 2s
have the 3 in front of them and belong to the subarray; in `[1, 2, 3, 3, 3]` nothing does. The strict
comparisons (`<`, `>`) in the two passes express exactly this.

## Approaches

### 1. Rightmost element smaller than the maximum before it; leftmost element larger than the minimum after it

**Complexity.** O(n) time, O(1) space.

**Choose it when** the follow-up is asked.

<!-- code: running_max_and_min -->

### 2. Compare with the sorted array: first and last position that differ

**Complexity.** O(n log n) time, O(n) space.

**Choose it when** a short, clearly correct solution is enough.

<!-- code: sort_and_compare -->

## The general form

*Which elements are already in their final sorted position? Those that are ≥ everything before and ≤ everything
after:* prefix maxima and suffix minima.

- 581 Shortest Unsorted Continuous Subarray (the span of the misplaced elements).
- 769 / 768 Max Chunks To Make Sorted (cut wherever prefix max ≤ suffix min).
- 2012 Sum of Beauty in the Array, 1574 Shortest Subarray to be Removed to Make Array Sorted.
- 334 Increasing Triplet Subsequence, 456 132 Pattern (prefix minima with a later test).
- 42 Trapping Rain Water (prefix max and suffix max).

## Edge cases

- Already sorted; a single element (0).
- Fully reversed (the whole array).
- A small value near the end that belongs near the front (the left end moves far left).
- Duplicates at the edges of the unsorted part.

## Related problems

- 769 Max Chunks To Make Sorted, 1574 Shortest Subarray to be Removed to Make Array Sorted, 2012, 75 Sort Colors.
