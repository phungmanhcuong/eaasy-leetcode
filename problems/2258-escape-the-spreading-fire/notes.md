## The task

A grid has grass (0), fire (1) and walls (2). Each minute you move one cell, then the fire spreads to all neighbouring
grass. You start at the top-left and want to reach the safehouse at the bottom-right. Return the most minutes you can
wait at the start and still reach it safely; −1 if impossible, 10⁹ if you can wait forever. Reaching the safehouse at the
same minute as the fire still counts as safe.

## Background

**When does fire reach each cell?** One BFS from all fires at once gives that minute for every cell.

**Binary search the waiting time.** Waiting longer never helps, so find the largest wait that still works. To check a
wait `t`, run a BFS for the person starting at minute `t`. They may step into a cell only if they get there **before** the
fire. The safehouse is the exception: arriving at the same minute as the fire is fine.

**Waiting forever.** If the check works even for a huge wait, the fire never blocks the way: return 10⁹.

## Approaches

### 1. BFS from all fires gives when fire reaches each cell; binary search the waiting time t; check t with a BFS of the person who must reach each cell strictly before the fire (the safehouse may be reached at the same minute)

**Complexity.** O(m · n · log(m · n)).

<!-- code: fire_then_search -->

## The general form

*Escaping a spreading danger: BFS for when the danger arrives, then BFS for the person with "arrive before it" rules.*

- 2258 Escape the Spreading Fire.
- 1036 Escape a Large Maze.
- 994 Rotting Oranges.

## Edge cases

- Fire that can never reach the path (10⁹).
- No safe path even without waiting (−1).

## Related problems

- 994.
