## The task

Blocks are white (`W`) or black (`B`). One operation paints a white block black. Return the fewest operations to get `k`
black blocks in a row.

## Background

**Try every window of `k` blocks.** The cost of a window is its number of white blocks. A sliding window updates the
count in O(1) per step.

## Approaches

### 1. Slide a window of k blocks and count the white ones inside; the fewest whites is the number of recolors

**Complexity.** O(n).

<!-- code: count_whites -->

## The general form

*Best fixed-length window: slide it and keep a running count.*

- 2379 Minimum Recolors to Get K Consecutive Black Blocks.
- 1456 Maximum Number of Vowels in a Substring of Given Length.

## Edge cases

- Already `k` blacks in a row (0).

## Related problems

- 1456.
