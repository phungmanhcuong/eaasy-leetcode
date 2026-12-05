## The task

A robot starts at the bottom-left corner `(0, 0)` of a `width × height` grid, facing east. To take a step it moves
forward; if that would leave the grid, it turns 90° to the left first and tries again. Support `step(num)`, `getPos()`
and `getDir()`. `num` can be up to 10⁵ and there are many calls.

## Background

**The robot never leaves the edge of the grid.** It starts on the edge, and turning left at each wall keeps it walking
around the border, counter-clockwise. So its path is a loop of `2·(width + height) − 4` cells.

**Write the loop down once.** List the edge cells in walking order, each with the direction the robot faces when it
arrives there. Then `step(num)` is just moving `num` places along the list, modulo its length.

**The one trap: `(0, 0)`.** At the very start the robot faces east. But whenever it *arrives* at `(0, 0)` after
moving, it came down the left side, so it faces south.

## Approaches

### 1. The robot only ever walks around the edge of the grid; list the edge cells in walking order with the direction used to arrive there; a step of num just moves num places around that loop (mod its length)

**Complexity.** O(width + height) to build, O(1) per call.

<!-- code: perimeter_loop -->

## The general form

*Movement that repeats in a loop: list the loop once, then jump with modulo.*

- 2069 Walking Robot Simulation II.
- 874 Walking Robot Simulation.

## Edge cases

- A whole number of loops (back at `(0, 0)`, facing south).
- No moves yet (facing east).

## Related problems

- 874.
