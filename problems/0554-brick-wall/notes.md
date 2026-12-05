## The task

A wall is built from rows of bricks; all rows have the same total width. Draw a vertical line from top to
bottom, not along the wall's left or right border, that **crosses the fewest bricks**. A line passing exactly
between two bricks does not cross them. Return the number of crossed bricks.

## Background

**Count the opposite.** A line at horizontal position `x` crosses a row unless that row has a **brick edge at
`x`**. So

```text
bricks crossed at x  =  (number of rows) − (number of rows with an edge at x)
```

and minimising the crossings means **maximising the number of aligned edges**. Counting what is easy (edges)
instead of what is asked (crossings) is the key step.

**Edge positions are prefix sums.** In each row, the right edge of the i-th brick is at the sum of the first
`i` widths. A hash map from position to count collects them over all rows; the best line is at the most frequent
position.

**The border is excluded.** Every row ends at the full width, which would be an "edge" shared by all rows and
is not an allowed line: stop before the last brick of each row. If no inner edge exists at all (every row is a
single brick), the map is empty and every line crosses every row.

**Why a map and not an array.** Positions go up to 2³¹ − 1, while the number of bricks is at most 2·10⁴: the
candidate positions are sparse. Only positions that are an edge of some row need be considered (a line anywhere
else crosses every row).

## Approaches

### 1. Count, for every inner position, how many rows have a brick edge there

**Complexity.** O(total number of bricks) time; the map holds at most that many positions.

<!-- code: count_edges -->

## The general form

*Find the position shared by most intervals' endpoints, by counting prefix sums:*

- 554 Brick Wall (edges = prefix sums of each row).
- 2001 Number of Pairs of Interchangeable Rectangles, 1512 (count equal keys).
- 1094 Car Pooling, 253 Meeting Rooms II (how many intervals **cover** a point: difference array / sweep).
- 149 Max Points on a Line (the most frequent slope through a point).
- 525, 560 (prefix values in a hash map for subarray conditions).

## Edge cases

- Every row is one brick (all rows are crossed).
- All rows identical (some line crosses nothing, if a row has more than one brick).
- Very wide bricks (positions near 2³¹).
- The wall's own right border (never a valid line).

## Related problems

- 560 Subarray Sum Equals K, 1094 Car Pooling, 253 Meeting Rooms II, 149 Max Points on a Line.
