## The task

Pick three points that form a triangle with at least one side parallel to the x-axis or the y-axis. Return twice the largest possible area, or −1
if no such triangle has a positive area.

## Background

**A flat side on line `y = c`.** The longest base on that line runs from its leftmost to its rightmost point. The best third corner is the point
farthest from the line, which is the lowest or the highest point overall. Twice the area is base × height.

**Sides parallel to the y-axis** are the same with x and y swapped.

## Approaches

### 1. For a side parallel to the x-axis on line y, use the leftmost and rightmost points on that line as the base and the point farthest from the line (the lowest or highest y overall) as the third corner; do the same for vertical sides; twice the area is base times height

**Complexity.** O(n).

<!-- code: base_and_height -->

## The general form

*Largest triangle with an axis-parallel side: per line, the widest span times the farthest point.*

- 3588 Find Maximum Area of a Triangle.
- 812 Largest Triangle Area.

## Edge cases

- All points on one line (−1).

## Related problems

- 812.
