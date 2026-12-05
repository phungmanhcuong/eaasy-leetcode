## The task

You start at the top-left at time 0 and must move every second (up, down, left or right). You may enter cell `(r, c)`
only at a time of at least `grid[r][c]`. Return the earliest time to reach the bottom-right, or −1.

## Background

**Waiting by bouncing.** You cannot stand still, but stepping to a neighbour and back takes 2 seconds. So if you arrive
too early, you can wait in steps of 2. The entry time becomes the first time at least `grid[r][c]` with the same parity as
your natural arrival time.

**The only dead end is the very start.** If both neighbours of `(0, 0)` need more than time 1, you can never move. Anywhere
else you can bounce with the cell you came from.

**Dijkstra** on arrival times, with that rule for each step.

## Approaches

### 1. Dijkstra on arrival times; you may never stand still but can step back and forth (2 seconds), so entering a cell happens at the first time >= its value with the right parity; only impossible if both first moves are blocked

**Complexity.** O(m · n · log(m · n)).

<!-- code: dijkstra_parity -->

## The general form

*Shortest paths where waiting has a cost pattern: Dijkstra with an arrival-time rule per edge.*

- 2577 Minimum Time to Visit a Cell In a Grid.
- 778 Swim in Rising Water.

## Edge cases

- Blocked at the start (−1).
- A gap with odd length (one extra second).

## Related problems

- 778.
