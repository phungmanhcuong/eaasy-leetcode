## The task

The array is a circle of 0s and 1s. One swap exchanges any two numbers. Return the fewest swaps to put all the 1s next
to each other.

## Background

**Pick where the block of 1s will be.** The block's length equals the number of 1s. Each 0 inside the chosen block
must swap with a 1 outside it, so the cost is the number of 0s in the block.

**Try every block position** with a sliding window that wraps around the end of the array (using `% n`).

## Approaches

### 1. All 1s will end up in one block whose length is the number of 1s; slide a window of that length around the circle and count the 0s inside; each 0 needs one swap

**Complexity.** O(n).

<!-- code: circular_window -->

## The general form

*Group items into one block: fix the block's length, slide it, count what does not belong.*

- 2134 Minimum Swaps to Group All 1's Together II.
- 1151 Minimum Swaps to Group All 1's Together.

## Edge cases

- No 1s, or only 1s (0).

## Related problems

- 1151.
