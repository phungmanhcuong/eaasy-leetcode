## The task

Count the values that appear at least three times, with the same gap between every two neighbouring copies.

## Background

**List positions per value**, then check that there are at least three and that all gaps match.

## Approaches

### 1. List each value's positions; it is special when it has at least three and every gap between neighbouring positions is the same

**Complexity.** O(n).

<!-- code: equal_gaps -->

## The general form

*Rules on where a value appears: group positions by value.*

- 4049 Count Values with Equally Spaced Occurrences II.
- 4048 Count Values with Equally Spaced Occurrences I.

## Edge cases

- Exactly two copies (not special).

## Related problems

- 4048.
