## The task

Three numbers are side lengths. Return `"equilateral"`, `"isosceles"`, `"scalene"`, or `"none"` if they cannot form a triangle.

## Background

**Triangle check:** after sorting, the two short sides must be longer together than the long side. Then count how many different
lengths there are.

## Approaches

### 1. Sort the sides; if the two short sides together are not longer than the long one, it is no triangle; otherwise count how many sides are equal

**Complexity.** O(1).

<!-- code: sort_and_check -->

## The general form

*Triangle questions: sort the sides, check `a + b > c`.*

- 3024 Type of Triangle.
- 976 Largest Perimeter Triangle.

## Edge cases

- `a + b = c` (flat: not a triangle).

## Related problems

- 976.
