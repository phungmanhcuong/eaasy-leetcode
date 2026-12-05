## The task

Stock prices are given as `[day, price]` points. Drawing the chart connects them in day order. Return the fewest straight
line segments needed.

## Background

**Count slope changes.** Sort by day. A new line starts at every point where the slope changes.

**Do not divide.** Slopes like 499999999 / 499999999 and 499999999 / 500000000 are almost equal, and floating-point
division can make them look the same. Compare `dy1 / dx1` with `dy2 / dx2` as `dy1 · dx2` vs `dy2 · dx1` using 64-bit
numbers instead.

## Approaches

### 1. Sort the points by day; a new line starts whenever the slope changes; compare slopes by cross-multiplying (no division, so no rounding errors)

**Complexity.** O(n log n).

<!-- code: count_slope_changes -->

## The general form

*Compare fractions exactly: cross-multiply.*

- 2280 Minimum Lines to Represent a Line Chart.
- 149 Max Points on a Line.

## Edge cases

- One point (0 lines).
- Slopes that differ only far after the decimal point.

## Related problems

- 149.
