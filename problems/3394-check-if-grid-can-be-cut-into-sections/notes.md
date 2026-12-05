## The task

Rectangles lie in an `n × n` grid without overlapping. Can you make two horizontal cuts, or two vertical cuts, so that each of the three parts
holds at least one rectangle and no rectangle is cut?

## Background

**One axis at a time.** For vertical cuts, only the `x` range of each rectangle matters. A cut at `x = c` is allowed if no rectangle crosses it.

**Merge intervals.** Sort the ranges by start and merge the ones that overlap. A cut fits between two merged groups. Two cuts with every part
non-empty need at least 3 groups.

Touching rectangles (one ends where the next starts) do not overlap, so a cut fits there.

## Approaches

### 1. Look at one axis at a time: project every rectangle onto it as an interval and merge overlapping ones; a cut is allowed exactly between two merged groups, so two cuts work when there are at least 3 groups

**Complexity.** O(r log r).

<!-- code: count_groups -->

## The general form

*Where can a straight cut go without hitting anything? Merge the projections onto that axis.*

- 3394 Check if Grid can be Cut into Sections.
- 56 Merge Intervals.

## Edge cases

- The answer only works on one of the two axes.

## Related problems

- 56.
