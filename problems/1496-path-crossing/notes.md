## The task

Starting at (0, 0), follow the moves N, S, E, W one unit at a time. Does the path ever visit the same point
twice?

## Background

**Remember every point you have been to.** Store them in a set; before adding a new point, check whether it
is already there.

In Java, a point can be stored as one `long` (`x · 100000 + y`) to avoid building objects.

## Approaches

### 1. Walk step by step, storing every visited point in a set; a point seen twice means the path crosses itself

**Complexity.** O(n) time and space.

<!-- code: visited_set -->

## The general form

*"Have I been here before?": a set of visited states.*

- 1496 Path Crossing.
- 874 Walking Robot Simulation.
- 202 Happy Number.

## Edge cases

- Going back to the start.
- A straight line (never crosses).

## Related problems

- 874, 202.
