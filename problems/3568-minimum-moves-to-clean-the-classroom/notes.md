## The task

A student starts at `S` with `energy` units. Each move to a neighbouring cell costs 1 unit, and a move needs at least 1 unit. `X` is blocked, `R`
refills energy to the full amount, and `L` is litter to pick up. Return the fewest moves to pick up all litter (at most 10 pieces), or −1.

## Background

**State: where you are, what you have picked up, how much energy is left.** BFS over these states, one level per move, finds the fewest moves.

**Cut down the states.** Being at the same place with the same litter picked up but with more energy is never worse. So remember the most energy
seen for each (position, litter set), and only continue from a state that beats it.

## Approaches

### 1. BFS over (position, which litter is picked up, energy left), one move per level; a state is only worth visiting again with more energy than before, so keep the best energy for each (position, litter set)

**Complexity.** O(m · n · 2^L · E) in the worst case.

<!-- code: bfs_position_mask_energy -->

## The general form

*Shortest path with a resource and a set of goals: BFS over (position, goals done, resource), pruning states that are dominated.*

- 3568 Minimum Moves to Clean the Classroom.
- 864 Shortest Path to Get All Keys.

## Edge cases

- No litter (0).
- Litter that cannot be reached (−1).

## Related problems

- 864.
