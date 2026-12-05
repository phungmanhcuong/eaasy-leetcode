## The task

Robots on a line move one unit per second, left or right. When two meet, they both turn around. Return the sum of the
distances between all pairs of robots after `d` seconds, modulo 10⁹ + 7.

## Background

**Bouncing looks the same as passing through.** Robots are identical, so two robots turning around gives the same set of
positions as two robots walking through each other. So just move every robot `d` steps its own way and ignore collisions.

**Sum of all pairwise distances.** Sort the positions. The robot at sorted place `i` is to the right of `i` robots; its
distances to them add up to `i · pos − (sum of their positions)`. A running sum gives that.

## Approaches

### 1. When two robots bounce off each other it looks the same as passing through, so just move every robot d steps in its direction; sort the final positions and add up all pairwise distances with a running sum

**Complexity.** O(n log n).

<!-- code: ghost_robots -->

## The general form

*Identical bouncing objects: treat them as passing through each other.*

- 2731 Movement of Robots.
- 1503 Last Moment Before All Ants Fall Out of a Plank.

## Edge cases

- Huge `d` (positions above 32 bits).

## Related problems

- 1503.
