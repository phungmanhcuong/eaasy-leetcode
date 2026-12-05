## The task

Farmland (1) forms rectangles that never touch each other. Return each rectangle as
`[top, left, bottom, right]` (any order).

## Background

**Find each rectangle's top-left corner.** It is a farmland cell with no farmland directly above it or directly to
its left. From there, walk down and walk right to find the bottom-right corner.

## Approaches

### 1. Farmland blocks are rectangles that never touch; a cell starts a block when there is no farmland above or to its left; walk right and down to find the opposite corner

**Complexity.** O(m · n).

<!-- code: corners -->

## The general form

*Rectangles in a grid: spot each one's top-left corner.*

- 1992 Find All Groups of Farmland.
- 200 Number of Islands.

## Edge cases

- No farmland.

## Related problems

- 200.
