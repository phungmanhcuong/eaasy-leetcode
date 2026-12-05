## The task

Buildings are rectangles standing on the ground, given as `[left, right, height]` and sorted by `left`. Return
the outline they form together, as the list of points `[x, height]` where the height of the outline changes,
from left to right. The last point has height 0, and no two consecutive points have the same height.

## Background

**The outline is a function of x: the height of the tallest building covering x.** It is piecewise constant and
can only change at a building's left or right edge. So only those x positions need to be examined: the idea of a
**line sweep**. A vertical line moves from left to right and stops at every *event* (an edge); between events
nothing changes.

**What the sweep must know at each stop:** the set of buildings the line currently crosses (the *live*
buildings), and among them the tallest. Buildings enter the set at their left edge and leave at their right
edge. The operations are "insert", "delete" and "maximum": a job for a **max-heap**.

**Lazy deletion.** A binary heap cannot remove an arbitrary element cheaply. It does not have to: a building
that has ended only matters when it reaches the **top** of the heap. So leave ended buildings in the heap and,
before reading the maximum, pop the top while its right edge is at or before the current x. Each building is
pushed once and popped once: O(n log n) in total. Storing the right edge with the height is what makes the test
possible. Lazy deletion is a general technique for heaps (sliding-window maximum with a heap, Dijkstra with
stale entries, 480 Sliding Window Median).

**Order of work at one x.** Add every building that starts at or before x, *then* remove every ended one, then
read the height. A building occupies `[left, right)`: at `x = right` it no longer counts, so the removal test is
`right <= x`. Handling each distinct x once and comparing the new height with the previous one produces exactly
one point per change, which settles all the tie cases (equal left edges, equal right edges, one building ending
where another of the same height starts) without special code.

**Divide and conquer.** The skyline of a set of buildings is the "pointwise maximum" of the skylines of two
halves. Two skylines are merged like two sorted lists (problem 21): walk both by x, keep the current height of
each, and output `max(ha, hb)` whenever it changes. This is merge sort with a different merge step.

## Approaches

### 1. Sweep over building edges with a max-heap of live buildings

**Complexity.** Sorting 2n edges and n heap pushes and pops: O(n log n) time, O(n) space.

**Choose it when** asked this question; the sweep-plus-heap pattern is the reusable part.

<!-- code: sweep_heap -->

### 2. Divide and conquer: merge two skylines like sorted lists

**Complexity.** T(n) = 2T(n/2) + O(n) = O(n log n) time, O(n) space.

**Choose it when** you prefer a recursive formulation with no heap; the merge is also the answer to "combine two
existing skylines".

<!-- code: divide_conquer -->

## The general form

*Sweep a line over events and maintain a summary of the active objects:*

| Problem | Events | Summary |
|---|---|---|
| 218 The Skyline Problem | building edges | the maximum height (heap) |
| 253 Meeting Rooms II | starts and ends | the number active (counter) |
| 56 Merge Intervals | starts in sorted order | the furthest end |
| 1851 Minimum Interval to Include Each Query | queries and interval starts | the smallest live interval (heap, lazy) |
| 850 Rectangle Area II | vertical edges | covered length (segment tree or re-merge) |
| 699 Falling Squares, 732 My Calendar III | intervals over time | range maximum / range add |

## Edge cases

- Buildings that touch (`right` of one equals `left` of the next), with equal and with different heights.
- Several buildings starting or ending at the same x.
- A building completely hidden by a taller one.
- Identical buildings.
- Gaps (the outline drops to 0 and rises again).

## Related problems

- 253 Meeting Rooms II, 56 Merge Intervals, 850 Rectangle Area II, 699 Falling Squares, 239 Sliding Window
  Maximum.
