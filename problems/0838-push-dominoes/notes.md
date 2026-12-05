## The task

A row of dominoes is given: `L` (pushed left), `R` (pushed right) or `.` (standing). All pushes happen at the
same time; each second a falling domino pushes its neighbour in the same direction, and a standing domino hit
from both sides at once stays upright. Return the final state.

## Background

Simulating second by second works (a BFS over time) but the outcome can be read off directly.

**View 1: only the nearest pushed dominoes matter.** A standing domino is influenced by the closest `R` on its
left (if no `L` lies between) and the closest `L` on its right (if no `R` lies between). So consider each
maximal stretch of dots **between two consecutive pushed dominoes** `x … y`:

| Left end, right end | Result for the dots between |
|---|---|
| `L … L` | all `L` |
| `R … R` | all `R` |
| `L … R` | unchanged (the neighbours fall away from the stretch) |
| `R … L` | fill inward from both ends; with an odd number of dots the middle one stays `.` |

**Sentinels remove the edge cases.** Dots before the first pushed domino only fall if it is an `L`; dots after
the last only if it is an `R`. Imagining an `L` before the string and an `R` after it makes those ends
instances of the table (`L…L`, `L…R`, `R…R`, `L…R`).

**View 2: forces that decay with distance.** Sweep left to right: an `R` emits a force `n` that decreases by 1
per step and is reset to 0 by an `L`. Sweep right to left symmetrically for `L` with a negative sign. The sign
of the **net force** at each position decides: positive → `R`, negative → `L`, zero → `.`. The closer push is
the stronger one, and equal distances cancel: the same decision as view 1 in two uniform passes.

This "nearest marker on each side" computation is the pattern of 821 (distance to a character), 135 (candy)
and 42 (trapping rain water).

## Approaches

### 1. Look at each stretch of standing dominoes between two pushed ones; its outcome depends only on the two ends

**Complexity.** O(n) time, O(n) space for the output.

**Choose it when** asked this question.

<!-- code: segments_between_pushes -->

### 2. A force that decays with distance from the nearest R on the left and the nearest L on the right

**Complexity.** O(n) time, O(n) space.

**Choose it when** the two-pass formulation is more natural to you.

<!-- code: net_force_two_passes -->

## The general form

*Each position is decided by its nearest marker on the left and on the right:*

- 838 Push Dominoes.
- 821 Shortest Distance to a Character, 849 Maximize Distance to Closest Person.
- 135 Candy, 42 Trapping Rain Water (left pass, right pass, combine).
- 2211 Count Collisions on a Road (the same L / R / stationary reasoning).
- 735 Asteroid Collision (opposite movers that annihilate: a stack).

## Edge cases

- `R.L` (balanced middle), `R..L` (even gap), `R...L` (odd gap).
- Dots at either end (they fall only towards the outside push direction).
- `L…R` (nothing between them moves).
- No pushed domino at all.

## Related problems

- 821 Shortest Distance to a Character, 2211 Count Collisions on a Road, 135 Candy.
