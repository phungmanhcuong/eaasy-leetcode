## The task

Boxes hold 0 or 1 ball. Moving a ball to a neighbouring box costs 1. For every box, return the total cost to
bring all balls into that box.

## Background

**Split it into balls from the left and balls from the right.** Sweep from left to right, keeping how many
balls are behind you and how many moves it would take to bring them here. Moving one box further adds one move
per ball behind you. Do the same from the right, and add the two sweeps.

O(n) instead of O(n²).

## Approaches

### 1. Sweep left to right keeping how many balls are behind and the moves they need, then sweep right to left the same way; add both

**Complexity.** O(n).

<!-- code: two_sweeps -->

## The general form

*Sum of distances to every position: one sweep from each side, with running counts.*

- 1769 Minimum Number of Operations to Move All Balls to Each Box.
- 1685 Sum of Absolute Differences in a Sorted Array.
- 238 Product of Array Except Self.

## Edge cases

- One box.
- No balls at all.

## Related problems

- 1685, 238.
