## The task

Robots and walls stand on a line. Each robot fires one bullet, left or right, which travels up to `distance[i]` and stops when it reaches another
robot. Every wall a bullet passes (including one at the robot's own position) is destroyed. Return the most walls destroyed.

## Background

**Each robot has two ranges.** Sorted by position, a robot's left shot covers from `max(p − d, previous robot + 1)` to `p`; its right shot covers from
`p` to `min(p + d, next robot − 1)`. Walls in a range are counted with binary search on the sorted walls.

**Only neighbours can overlap.** A right shot from one robot and a left shot from the next robot can cover the same walls between them. So a DP over
the robots in order, remembering the last robot's direction, is enough: when "right then left" happens, subtract the walls in the overlap once.

## Approaches

### 1. Sort the robots; each shoots left or right, and its bullet stops before the next robot; DP over the robots with the direction of the last one, counting walls in each range with binary search and subtracting walls counted twice when a right shot and the next left shot overlap

**Complexity.** O((n + w) log w).

<!-- code: left_or_right_dp -->

## The general form

*A left/right choice per item where only neighbours interact: DP with the last choice as the state.*

- 3661 Maximum Walls Destroyed by Robots.
- 2209 Minimum White Tiles After Covering With Carpets.

## Edge cases

- A wall at a robot's own position.
- Overlapping shots between two robots.

## Related problems

- 2209.
