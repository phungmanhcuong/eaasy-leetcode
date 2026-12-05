## The task

A grid has `n + 2` horizontal and `m + 2` vertical bars. You may remove some of the bars listed in `hBars` and `vBars`. Return the
area of the largest square hole you can make.

## Background

**Gaps come from runs.** Removing `r` neighbouring bars (like bars 2, 3, 4) opens a gap of `r + 1` cells. So find the longest run
of consecutive bar numbers in each list.

**A square needs both directions.** Its side is the smaller of the two biggest gaps.

## Approaches

### 1. Removing r bars in a row makes a gap of r + 1; find the longest run of consecutive bar numbers in each direction; the square's side is the smaller gap

**Complexity.** O(h log h + v log v).

<!-- code: longest_runs -->

## The general form

*Longest run of consecutive numbers: sort and count (or use a set).*

- 2943 Maximize Area of Square Hole in Grid.
- 128 Longest Consecutive Sequence.

## Edge cases

- One removable bar each way (side 2).

## Related problems

- 128.
