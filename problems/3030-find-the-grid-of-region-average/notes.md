## The task

A *region* is a 3 × 3 square in which every two side-by-side cells differ by at most `threshold`. Its value is the average of its 9
cells, rounded down. Each cell's result is the average (rounded down) of the values of all regions it belongs to, or its own value if it
belongs to none.

## Background

**Just follow the rules.** Check every 3 × 3 square. For each region, add its value to all 9 of its cells and count it. At the end, each
cell divides its total by its count.

## Approaches

### 1. Check every 3x3 square: if all side-by-side neighbours inside differ by at most threshold, it is a region and its value is its rounded-down average; each cell then takes the rounded-down average of the region values it belongs to, or keeps its own value

**Complexity.** O(m · n) (each square has a fixed size).

<!-- code: regions_then_average -->

## The general form

*Grid rules on fixed-size windows: check each window, collect totals and counts per cell.*

- 3030 Find the Grid of Region Average.
- 661 Image Smoother.

## Edge cases

- No region at all (the grid stays the same).

## Related problems

- 661.
