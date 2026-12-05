## The task

Put `n` unit boxes in the corner of a room. A box can sit on another box only if all four sides of the box
below are touching a wall or another box. Return the fewest boxes that touch the floor.

## Background

**The best shape is a "corner pyramid".** A complete pyramid of height `h` has a floor that is a triangle of
`h(h + 1)/2` boxes, the next layer up a triangle one smaller, and so on. Its total is
`1 + 3 + 6 + … + h(h+1)/2`.

**Step 1:** build the tallest complete pyramid that uses at most `n` boxes.

**Step 2: add the rest.** Add new floor boxes along the edge of the triangle, one at a time. The first new floor
box allows 1 more box in total (itself); the second allows 2 more (itself and one on top); the `j`-th allows `j`
more. Add floor boxes until the remaining boxes fit.

**Size.** The pyramid height grows like the cube root of `n`, so this is very fast even for `n = 10⁹`.

## Approaches

### 1. Build the biggest complete corner pyramid that fits; then add floor boxes one at a time, where the j-th new floor box makes room for j more boxes

**Complexity.** O(n^(1/3)) time, O(1) space.

<!-- code: pyramid_then_extra -->

## The general form

*Packing problems with a "best shape": build the largest complete shape, then extend it step by step.*

- 1739 Building Boxes.
- 441 Arranging Coins.

## Edge cases

- Exactly a complete pyramid.
- One box.

## Related problems

- 441.
