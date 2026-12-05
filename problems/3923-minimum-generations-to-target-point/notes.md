## The task

Each generation adds the rounded-down midpoints of every pair of different points made so far. Return the first generation in which `target` exists
(0 if it is there from the start), or −1 if it never appears.

## Background

**A tiny space.** Every coordinate is between 0 and 6, and midpoints stay in that range. So there are at most 7³ = 343 points in total.

**Just simulate.** Build each generation from all pairs of points made so far. Stop when the target shows up, or when a generation adds nothing new
(then nothing new will ever appear). Each generation adds at least one point, so there are at most 343 of them.

## Approaches

### 1. Every coordinate stays between 0 and 6, so at most 343 points ever exist; build each generation from all pairs of different points made so far, and stop when the target appears or nothing new is made

**Complexity.** O(343³) at worst; in practice far less.

<!-- code: grow_point_set -->

## The general form

*A process on a small finite space: simulate until the goal appears or nothing changes.*

- 3923 Minimum Generations to Target Point.
- 1306 Jump Game III.

## Edge cases

- One starting point (no pairs, so −1 unless it is the target).

## Related problems

- 1306.
