## The task

Fill a `2ⁿ × 2ⁿ` grid with the numbers `0 … 4ⁿ − 1` so that, in every square that splits into four quadrants, all numbers in the top-right
quadrant are smaller than those in the bottom-right, which are smaller than the bottom-left, which are smaller than the top-left. Each quadrant
follows the same rule inside.

## Background

**Recursion.** Split the grid into four quadrants. Give each quadrant a block of consecutive numbers in the order top-right, bottom-right,
bottom-left, top-left, and fill each quadrant the same way.

## Approaches

### 1. Fill the grid recursively: split it into four quadrants and give them the number ranges in the order top-right, bottom-right, bottom-left, top-left, each filled the same way

**Complexity.** O(4ⁿ).

<!-- code: fill_quadrants -->

## The general form

*Self-similar grids: recurse on quadrants with an offset.*

- 3537 Fill a Special Grid.
- 427 Construct Quad Tree.

## Edge cases

- `n = 0` (a single 0).

## Related problems

- 427.
