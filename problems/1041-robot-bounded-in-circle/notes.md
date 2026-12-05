## The task

A robot starts at the origin facing north and repeats a string of instructions forever: `G` (one step
forward), `L` / `R` (turn 90°). Decide whether it stays within some circle.

## Background

**One cycle is a rigid motion.** After executing the instructions once, the robot has a displacement
`(x, y)` and a heading. Repeating the instructions applies the *same* motion again, rotated by the heading
it now has. Three cases:

| Heading after one cycle | Effect of repeating |
|---|---|
| north, displacement (0, 0) | stays in place: bounded |
| north, displacement ≠ 0 | adds the same vector every cycle: **unbounded** |
| south (180°) | the second cycle undoes the first: back at the origin after 2 cycles |
| east or west (±90°) | the four displacements form a closed square: back after 4 cycles |

So:

```text
bounded  ⇔  (x, y) == (0, 0)  or  heading ≠ north
```

**Why the rotated displacements cancel.** With a 90° turn per cycle the successive displacement vectors are
`v, Rv, R²v, R³v` with `R` a quarter turn, and `v + Rv + R²v + R³v = 0`; with a half turn, `v + (−v) = 0`.

**Equivalent test.** Simulate four cycles and check for a return to the origin: after four cycles the
heading is always north again, so the position is the only question.

**Rotation by 90° in code.** Clockwise: `(dx, dy) → (dy, −dx)`; counter-clockwise: `(dx, dy) → (−dy, dx)`;
or index a table of four directions and add ±1 modulo 4.

**The principle** *"a periodic process is understood from one period: net effect + whether it compounds"*
also governs 957 (state cycles), 2120, 874 (robot simulation with obstacles), 657.

## Approaches

### 1. Run the instructions once: the path is bounded iff the robot is back at the origin or no longer faces north

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: one_cycle -->

### 2. Run the instructions four times and test whether the robot is back at the origin

**Complexity.** O(n) time, O(1) space.

**Choose it when** the argument about headings should be avoided.

<!-- code: four_cycles -->

## The general form

*Simulate a robot with headings on a grid:*

- 1041 Robot Bounded In Circle.
- 657 Robot Return to Origin, 874 Walking Robot Simulation.
- 2069 Walking Robot Simulation II (period = perimeter).
- 54 Spiral Matrix (turn when blocked).

## Edge cases

- Only turns (never moves: bounded).
- A net displacement while facing north (unbounded).
- A full 360° turn inside one cycle (counts as facing north).
- A return to the origin only after two or four cycles.

## Related problems

- 657 Robot Return to Origin, 874 Walking Robot Simulation, 54.
