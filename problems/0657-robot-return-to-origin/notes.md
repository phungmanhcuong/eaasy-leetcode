## The task

A robot starts at the origin and makes a sequence of unit moves `U`, `D`, `L`, `R`. Decide whether it ends at
the origin.

## Background

**Only the net displacement matters.** The final position is the sum of the move vectors, and addition does not
depend on order. So the robot is back at the origin exactly when the vertical moves cancel (`#U = #D`) and the
horizontal moves cancel (`#L = #R`).

Two equivalent implementations: follow the moves with a pair of coordinates, or count the four letters. The
second makes the order-independence explicit.

**A direction table** (`letter → (dx, dy)`) keeps simulations free of `if` chains and extends to more
directions; it is the same device as the `dirs` array of grid searches.

**When order does matter.** If the question asks about the path instead of the end point (does it cross itself:
335, 1496; does it stay in a bounded region when the instructions repeat forever: 1041), counting is no longer
enough and the simulation must record visited positions or the final heading.

## Approaches

### 1. Follow the moves, tracking x and y

**Complexity.** O(n) time, O(1) space.

<!-- code: track_position -->

### 2. Count the letters: as many U as D and as many L as R

**Complexity.** O(n) time, O(1) space.

<!-- code: count_moves -->

## The general form

*Walk simulations on a grid:*

- 657 Robot Return to Origin (end point only: counts).
- 1041 Robot Bounded In Circle (end point and heading after one cycle).
- 1496 Path Crossing (set of visited points).
- 874 Walking Robot Simulation (obstacles in a hash set).
- 2120, 2069 (bounded grids).

## Edge cases

- A single move.
- Balanced in one axis only.
- Balanced moves in any order.

## Related problems

- 1041 Robot Bounded In Circle, 1496 Path Crossing, 874 Walking Robot Simulation.
