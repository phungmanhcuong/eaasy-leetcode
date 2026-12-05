## The task

From index `i` you may jump to `i − 1`, `i + 1`, or **any** index `j` with `arr[j] == arr[i]`. Return the
fewest jumps from the first index to the last.

## Background

**Shortest path with equal-cost moves: BFS.** The neighbours of `i` are its two sides and every index with
the same value.

**The trap: big groups of equal values.** If 50,000 indices share a value, each of them would scan all
50,000 others: billions of steps. The fix: the **first** time any member of a group is processed, all
members get queued. After that, scanning the group again can only find indices already seen. So **delete
the group's list after its first use**. Each list is scanned once in total: O(n).

**Related:** 1306 (jump game III), 45, 127 (word ladder: also uses "shared buckets" of neighbours).

## Approaches

### 1. BFS over indices; neighbours are i - 1, i + 1 and every index with the same value; empty a value's list after using it once

**Complexity.** O(n) time and space.

<!-- code: bfs_clear_groups -->

## The general form

*BFS where whole groups of nodes are connected: use each group once, then discard it.*

- 1345 Jump Game IV.
- 1306 Jump Game III.
- 815 Bus Routes (each route used once).

## Edge cases

- One element (0 jumps).
- The first and last values are equal (1 jump).
- No equal values (walk step by step).

## Related problems

- 1306, 815.
