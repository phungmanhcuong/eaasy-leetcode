## The task

Start at the top-left cell (paying its entrance cost 1) and reach the bottom-right cell. Each action is a move to a neighbour or a wait. Odd-numbered
actions should go right or down, even-numbered ones left or up; breaking that rule adds the current cell's penalty. Waiting costs the penalty. Moving
also pays the new cell's entrance cost `(i + 1)(j + 1)`. Return the least total cost.

## Background

**The state needs the parity.** The cost of an action depends on the cell and on whether the next action number is odd or even. So use states
(cell, parity): twice the number of cells. Every action flips the parity.

**Dijkstra.** All costs are zero or more, so Dijkstra from (start, odd) finds the cheapest way to reach the bottom-right cell with either parity.

## Approaches

### 1. The cost of an action depends on the cell and on whether the next action number is odd or even; run Dijkstra on states (cell, parity) with five actions each: four moves (entrance cost, plus the cell's penalty when the direction breaks the rule) and waiting (the penalty)

**Complexity.** O(m · n · log(m · n)).

<!-- code: dijkstra_with_parity -->

## The general form

*Grid paths whose rules depend on the step number: add the step parity to the state, then Dijkstra.*

- 4003 Minimum Cost Path with Alternating Directions III.
- 3603 Minimum Cost Path with Alternating Directions II.

## Edge cases

- One row (the path must sometimes wait or break the rule).

## Related problems

- 3603.
