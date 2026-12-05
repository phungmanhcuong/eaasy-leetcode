## The task

Represent an `n × n` grid of 0s and 1s (n a power of two) as a **quad tree**: a node is a **leaf** if its whole
square has one value (it stores that value); otherwise it has four children for the top-left, top-right,
bottom-left and bottom-right quadrants.

## Background

**A quad tree is divide and conquer made into a data structure.** Each node stands for a square; an inner node
splits its square into four half-size squares. Large uniform areas collapse into single leaves, which is why
quad trees are used for image compression, spatial indexing and collision detection.

**Two ways to build it.**

**Top-down: check, then split.** For a square, test whether all cells are equal; if so return a leaf, otherwise
recurse into the four quadrants. Simple, but a cell is re-examined at every level of the recursion that
contains it: O(n² log n).

**Bottom-up: build, then merge.** Recurse into the four quadrants first (down to single cells, which are always
leaves). On the way back, **if all four children are leaves with the same value, replace them by one leaf**;
otherwise create an inner node. Each node does O(1) work beyond its recursive calls: O(n²) in total, which is
optimal since every cell must be read.

The second version is the postorder pattern again: children's results are combined at the parent, and "uniform
or not" travels upwards as the `isLeaf` flag of the returned node.

**A constant-time uniformity test** is also possible with a 2-D prefix sum (problem 304): the square is uniform
when its sum is 0 or `size²`. That makes the top-down version O(n²) as well.

**Details.** The value stored in an inner node is irrelevant (any boolean is accepted). The side is always a
power of two, so halving never leaves a remainder.

## Approaches

### 1. Build the four quadrants recursively; merge them when all four are equal leaves

**Complexity.** O(n²) time; the recursion depth is log n.

**Choose it when** asked this question.

<!-- code: build_and_merge -->

### 2. If the square is uniform make a leaf, otherwise split it in four

**Complexity.** O(n² log n) time.

**Choose it when** stating the definition directly; mention the prefix-sum speed-up.

<!-- code: check_then_split -->

## The general form

*Recursive decomposition of a square or a range into equal parts:*

- 427 Construct Quad Tree, 558 Logical OR of Two Binary Grids Represented as Quad-Trees.
- 108 / 109 Convert Sorted Array / List to BST (halves).
- 148 Sort List, 23 Merge k Sorted Lists (merge sort: split, solve, merge).
- 307 / 308 segment trees (the 1-D and 2-D cousins of the quad tree for range queries).
- 240 Search a 2D Matrix II (discard quadrants).

## Edge cases

- A 1 × 1 grid.
- A uniform grid (a single leaf).
- A checkerboard (no merging anywhere).
- One odd cell in a corner (a chain of inner nodes down to it).

## Related problems

- 558 Logical OR of Two Binary Grids Represented as Quad-Trees, 304 Range Sum Query 2D - Immutable, 108, 307.
