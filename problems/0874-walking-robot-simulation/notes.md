## The task

A robot starts at the origin facing north and executes commands: `−2` turn left, `−1` turn right, `1 … 9` move
forward that many units. If a move would enter an obstacle cell, the robot stays where it is and goes on with
the next command. Return the **largest squared distance from the origin** reached at any time.

## Background

**A direct simulation; three ingredients make it clean.**

**1. Directions as an array, turns as index arithmetic.** List the unit vectors clockwise:

```text
0 north (0, 1)   1 east (1, 0)   2 south (0, −1)   3 west (−1, 0)
turn right:  dir = (dir + 1) mod 4          turn left:  dir = (dir + 3) mod 4
```

No `if` chain per direction. (Adding 3 instead of subtracting 1 keeps the remainder non-negative in every
language.)

**2. Obstacles in a hash set.** Each unit step asks "is the next cell blocked?": O(1) with a set of
coordinates. In Python a set of tuples; in Java encode a pair as one number (shift the coordinates to be
non-negative and combine: `(x + 30000) · 60001 + (y + 30000)`), or use a string key at some cost.

**3. Move one unit at a time.** Each move command is at most 9 units, so stepping costs at most 9 checks; an
obstacle stops the current command only.

**What is asked.** The maximum over **all visited positions**, not the final position: update after every
move. The value is the squared Euclidean distance `x² + y²`.

**Subtlety: an obstacle at the origin.** The robot starts on it and can leave; it merely cannot re-enter. The
simulation needs no special case, because only the *next* cell is ever tested.

**When steps are huge** (distances up to 10⁹), unit stepping is too slow: keep, per row and per column, a
sorted list of obstacle coordinates and binary-search the first obstacle ahead.

## Approaches

### 1. Keep position and heading; advance one unit at a time, stopping at obstacles stored in a hash set

**Complexity.** O(commands · 9 + obstacles) time, O(obstacles) space.

<!-- code: simulate_step_by_step -->

## The general form

See [problem 657](../0657-robot-return-to-origin/README.md): walk simulations on a grid.

- 874 Walking Robot Simulation (obstacles, maximum distance).
- 1041 Robot Bounded In Circle (heading after one cycle).
- 54 / 59 / 885 Spiral Matrix I-III (turn on a rule).
- 2069 Walking Robot Simulation II (a perimeter walk with modulo).
- 489 Robot Room Cleaner (unknown grid, backtracking).

## Edge cases

- An obstacle directly in front at the start.
- An obstacle on the origin.
- The farthest point reached in the middle of the route.
- Negative coordinates (hash keys must stay unique).

## Related problems

- 1041 Robot Bounded In Circle, 885 Spiral Matrix III, 657 Robot Return to Origin.
