## The task

Each car covers the whole-number points from its start to its end. Count the points covered by at least one car.

## Background

**The line is short** (points 1 to 100). Mark every covered point and count the marks.

## Approaches

### 1. Points go only up to 100, so mark every point covered by some car and count the marks

**Complexity.** O(n · 100).

<!-- code: mark_points -->

## The general form

*Union of intervals on a short line: mark the points (on a long line: sort and merge).*

- 2848 Points That Intersect With Cars.
- 56 Merge Intervals.

## Edge cases

- Overlapping cars (count each point once).

## Related problems

- 56.
