## The task

An ant starts at 0 and moves by each number in turn (left if negative). Count how often it ends a move exactly at 0.

## Background

**The position is a running sum.** Count how often it is 0.

## Approaches

### 1. Keep the ant's position as a running sum and count how often it is exactly 0

**Complexity.** O(n).

<!-- code: count_zero_sums -->

## The general form

*Positions after moves: running sums.*

- 3028 Ant on the Boundary.
- 1480 Running Sum of 1d Array.

## Edge cases

- Never back at 0 (0).

## Related problems

- 1480.
