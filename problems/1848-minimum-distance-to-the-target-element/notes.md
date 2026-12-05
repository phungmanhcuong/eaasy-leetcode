## The task

Return the smallest `|i − start|` over the indexes `i` where `nums[i] == target` (the target is always present).

## Background

**Check every match.** (Walking outward from `start` in both directions also works and can stop early.)

## Approaches

### 1. Check every index holding the target and keep the smallest distance to start

**Complexity.** O(n).

<!-- code: nearest_target -->

## The general form

*Nearest matching position: scan, or walk outward from the start.*

- 1848 Minimum Distance to the Target Element.
- 1779 Find Nearest Point That Has the Same X or Y Coordinate.

## Edge cases

- The target at `start` (0).

## Related problems

- 1779.
