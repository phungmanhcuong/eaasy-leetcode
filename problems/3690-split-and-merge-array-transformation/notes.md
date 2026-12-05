## The task

One operation cuts out a subarray and pastes it back anywhere. Return the fewest operations to turn `nums1` into `nums2` (they hold the same numbers).

## Background

**Tiny arrays.** At most 6 numbers means at most 720 arrangements. BFS over arrangements: from each one, try every cut and every paste position. The
first time `nums2` comes out of the queue is the answer.

## Approaches

### 1. Arrays have at most 6 numbers, so BFS over arrangements: from each one, cut out every subarray and paste it at every position; the first time nums2 appears gives the answer

**Complexity.** O(n! · n³).

<!-- code: bfs_cut_and_paste -->

## The general form

*Fewest moves between arrangements of a tiny array: BFS over the arrangements.*

- 3690 Split and Merge Array Transformation.
- 773 Sliding Puzzle.

## Edge cases

- Already equal (0).
- Repeated numbers.

## Related problems

- 773.
