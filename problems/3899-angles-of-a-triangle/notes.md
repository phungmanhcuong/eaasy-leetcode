## The task

Given three side lengths, return the triangle's three angles in degrees, sorted, or an empty list if no triangle with positive area exists.

## Background

**Is it a triangle?** Each side must be strictly shorter than the other two together; equality gives a flat line.

**Angles.** The law of cosines gives the angle opposite side `c`: `cos C = (a² + b² − c²) / (2ab)`. Do the same for each side, convert to degrees, and
sort.

## Approaches

### 1. The sides form a triangle when each is shorter than the other two together; then each angle comes from the law of cosines, converted to degrees and sorted

**Complexity.** O(1).

<!-- code: law_of_cosines -->

## The general form

*Triangle from sides: the triangle inequality, then the law of cosines.*

- 3899 Angles of a Triangle.
- 976 Largest Perimeter Triangle.

## Edge cases

- A flat triangle like 2, 4, 2 (empty list).

## Related problems

- 976.
