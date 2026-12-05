## The task

A grid contains walls `#`, empty cells `.`, a start `@`, up to six keys `a`-`f` and their locks `A`-`F`. A
lock can be passed only with its key. Return the fewest moves needed to collect **all keys**, or −1.

## Background

**A cell alone is not a state.** Whether a lock may be passed depends on the keys collected, and the best
route may cross the same cell several times with different key sets (fetch a key, walk back, pass the lock).
The state of the search must include the inventory:

```text
state = (row, column, set of keys held)
```

With at most 6 keys the set is a **bitmask** of 6 bits: at most `30 · 30 · 64 = 57 600` states. Every move
costs 1, so **BFS** over this state graph gives the shortest route; the search ends the first time a state
with all keys is dequeued.

**Transitions.** From `(r, c, keys)` try the four neighbours:

- wall → not allowed;
- lock `X` → allowed only if bit `x` is set in `keys`;
- key `x` → allowed, and the new key set is `keys | bit x`;
- otherwise → allowed with the same keys.

**Visited is per state.** `seen[r][c][keys]`: revisiting a cell is fine, revisiting it **with the same keys**
is pointless.

**Not all locks need opening.** The goal is the keys; a lock that guards nothing useful is simply never
entered (example 2).

**The technique: add what the walker carries to the state.** The same construction handles a budget of walls
to break (1293), nodes already visited (847), stops used (787), fuel, time parity (1129), etc. The cost is a
multiplication of the state space by the number of inventories, so it only works when that number is small.

**Alternative.** Compute the shortest distances between the points of interest (start, keys) for each key
set, then run Dijkstra over (key position, key set); useful when the grid is large and the keys few.

## Approaches

### 1. Breadth-first search over (row, column, set of keys held)

**Complexity.** O(m·n·2ᵏ) time and space for `k` keys.

<!-- code: bfs_position_and_keys -->

## The general form

See the table in [problem 787](../0787-cheapest-flights-within-k-stops/README.md).

- 864 Shortest Path to Get All Keys (keys held).
- 847 Shortest Path Visiting All Nodes (nodes visited).
- 1293 Shortest Path in a Grid with Obstacles Elimination (eliminations left).
- 1263 Minimum Moves to Move a Box to Their Target Location (box and player).
- 773 Sliding Puzzle, 752 Open the Lock (the whole configuration is the state).

## Edge cases

- A key enclosed by walls or behind its own lock (−1).
- Locks that need not be opened.
- Routes that pass the start or other cells several times.
- A key that can only be reached after another key.

## Related problems

- 847 Shortest Path Visiting All Nodes, 1293, 787, 1091 Shortest Path in Binary Matrix.
