## The task

Each square is given by its bottom-left corner and side length. Find the lowest horizontal line where the total square area above it equals the
area below it. Overlapping parts count once per square.

## Background

**The area below only grows.** Raising the line never removes area from below. So binary search the height until the area below is half the
total. 100 halvings are far more precise than the 10⁻⁵ needed.

**Area of one square below `h`.** The part of its height under the line is `min(max(h − y, 0), side)`; times the side gives its area.

## Approaches

### 1. The area below a line y = h only grows as h rises; binary search h until the area below is half of the total area

**Complexity.** O(n · 100).

<!-- code: search_the_line -->

## The general form

*Find where a growing function reaches a value: binary search on real numbers.*

- 3453 Separate Squares I.
- 3454 Separate Squares II.

## Edge cases

- A gap between squares (the lowest line is at the bottom of the gap).

## Related problems

- 3454.
