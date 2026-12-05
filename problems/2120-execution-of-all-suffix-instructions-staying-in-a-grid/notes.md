## The task

A robot on an `n × n` grid follows the instructions `L`, `R`, `U`, `D`, starting from instruction `i` and from the same
start cell each time. It stops when the next move would leave the grid (or the instructions run out). For every `i`,
return how many moves it makes.

## Background

**At most 500 instructions,** so simulating each start separately (about 125,000 steps) is fine.

## Approaches

### 1. For each starting instruction, walk from the start cell until a move would leave the grid; count the moves made

**Complexity.** O(m²).

<!-- code: simulate_suffixes -->

## The general form

*Small inputs: simulate each starting point directly.*

- 2120 Execution of All Suffix Instructions Staying in a Grid.
- 657 Robot Return to Origin.

## Edge cases

- A 1 × 1 grid (no moves possible).

## Related problems

- 657.
