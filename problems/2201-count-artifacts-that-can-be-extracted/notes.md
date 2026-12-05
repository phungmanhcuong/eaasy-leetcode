## The task

Artifacts are buried in an `n × n` grid; each covers a small rectangle (at most 4 cells), and they do not overlap. Some
cells get dug. Count the artifacts whose cells were all dug.

## Background

**Mark the dug cells, then check each artifact's cells.** Each artifact has at most 4 cells, so this is fast.

## Approaches

### 1. Put the dug cells in a set; an artifact can be taken out if every cell it covers is in the set

**Complexity.** O(dig + total artifact cells).

<!-- code: dug_set -->

## The general form

*"Is everything covered?": mark what is done, then check each item's parts.*

- 2201 Count Artifacts That Can Be Extracted.
- 1288 Remove Covered Intervals.

## Edge cases

- Nothing dug (0).

## Related problems

- 1288.
