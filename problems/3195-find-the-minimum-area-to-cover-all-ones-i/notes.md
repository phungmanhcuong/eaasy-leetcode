## The task

Return the area of the smallest rectangle (with sides along the grid) that covers every 1.

## Background

**The bounding box.** The rectangle must reach the highest and lowest row with a 1, and the leftmost and rightmost column with a 1.

## Approaches

### 1. Find the lowest and highest row and column that contain a 1; the rectangle they span is the smallest one that covers all 1s

**Complexity.** O(m · n).

<!-- code: bounding_box -->

## The general form

*Smallest covering rectangle: min and max of the rows and columns.*

- 3195 Find the Minimum Area to Cover All Ones I.
- 3197 Find the Minimum Area to Cover All Ones II.

## Edge cases

- A single 1 (area 1).

## Related problems

- 3197.
