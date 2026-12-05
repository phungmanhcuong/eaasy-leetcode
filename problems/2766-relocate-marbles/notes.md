## The task

Marbles sit at positions. Each step moves **all** marbles from one position to another. Return the occupied positions at
the end, sorted.

## Background

**Only "occupied or not" matters**, because all marbles at a position move together. Keep a set: remove the old position,
add the new one. Removing first makes a move to the same place work.

## Approaches

### 1. Keep the set of occupied positions; each move removes the old position and adds the new one; return the set sorted

**Complexity.** O(n log n).

<!-- code: position_set -->

## The general form

*Group moves: track which places are occupied, not each item.*

- 2766 Relocate Marbles.
- 1700 Number of Students Unable to Eat Lunch.

## Edge cases

- Moving a position onto itself.

## Related problems

- 1700.
