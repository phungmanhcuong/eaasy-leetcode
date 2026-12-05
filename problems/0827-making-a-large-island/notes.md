## The task

In an `n × n` grid of 0s and 1s you may change **at most one** 0 into a 1. Return the size of the largest
island (4-directionally connected group of 1s) obtainable.

## Background

**Brute force and its waste.** Flipping each water cell and re-measuring costs a flood fill per cell: O(n⁴)
for n = 500. The islands themselves never change between attempts: only the *combination* around the flipped
cell does. So **precompute the islands once, then combine**.

**Step 1: label the components.** Flood-fill every island, writing an **id** into each of its cells and
recording `size[id]` (problem 695 with labels).

**Step 2: evaluate each water cell in O(1).** Flipping a 0 joins the islands that touch it:

```text
new size = 1 + Σ size[id]   over the DISTINCT ids among its (up to four) neighbours
```

**Distinct** is the crux: the same island may touch the cell from two or three sides (a ring around a hole)
and must be counted once: collect the neighbouring ids in a small set.

**Step 3: no water at all.** If the grid has no 0, nothing is flipped and the answer is the largest island
(the whole grid). Initialising the best with the largest existing island covers this.

**Total cost.** Two passes over the grid: O(n²).

**The pattern: precompute per-component data, then answer local "what if" questions by combining
neighbours.** Variants: union-find with sizes instead of flood-fill ids (handles repeated additions:
305), 1568 (minimum days to disconnect), 2556, and on arrays "merge two runs by changing one element"
(487 max consecutive ones II, 1004, 1493).

## Approaches

### 1. Label every island with an id and its size; for each water cell add the sizes of the distinct neighbouring islands

**Complexity.** O(n²) time and space.

**Choose it when** asked this question.

<!-- code: component_ids_and_sizes -->

### 2. Flip every water cell in turn and measure the island it creates

**Complexity.** O(n⁴) time (marked slow); the reference.

<!-- code: flip_each_zero -->

## The general form

See the component table in [problem 695](../0695-max-area-of-island/README.md).

*One change that merges existing groups: sizes of the distinct neighbouring groups + 1.*

- 827 Making A Large Island (grid components).
- 487 / 1004 Max Consecutive Ones II / III, 1493 Longest Subarray of 1's After Deleting One Element (runs on a
  line).
- 305 Number of Islands II (repeated additions: union-find).
- 695 Max Area of Island (no change allowed).
- 2658 Maximum Number of Fish in a Grid.

## Edge cases

- No water (the whole grid), no land (1).
- A water cell surrounded by one island on several sides (count it once).
- A water cell touching no land (1).
- Several islands meeting at one cell.

## Related problems

- 695 Max Area of Island, 200 Number of Islands, 1493, 305 Number of Islands II.
