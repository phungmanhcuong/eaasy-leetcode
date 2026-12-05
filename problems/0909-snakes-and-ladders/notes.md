## The task

An `n × n` board is numbered from 1 in the bottom-left corner, row by row, **alternating direction**
(boustrophedon). A move rolls a die (1-6) from square `s` to a square in `s + 1 … s + 6`; if that square
carries a snake or ladder (`board` value ≠ −1), the player is moved to its destination, **once** (a
destination's own snake or ladder is not followed). Return the fewest moves to reach square `n²`, or −1.

## Background

**Fewest moves on a graph with unit costs: BFS.** Squares are nodes; from each square there are up to six
edges, one per die value, each leading to the landing square or to the end of its snake / ladder.

**Step 1: flatten the board.** The 2-D zig-zag numbering is the only fiddly part. Convert it **once** into a
1-D array `jump[1 … n²]`:

- rows are read from the **bottom** up;
- the first (bottom) row runs left to right, the next right to left, and so on.

Afterwards the board's geometry is never needed again. (Alternatively compute `(row, column)` from a square
number on demand: `r = (s − 1) / n` from the bottom, `c = (s − 1) % n`, mirrored on odd rows.)

**Step 2: BFS from square 1.**

```text
for next in cur + 1 … min(cur + 6, n²):
    dest = jump[next] if it exists, else next          exactly one jump per move
    if dest is unvisited: dist[dest] = dist[cur] + 1; enqueue
```

**Details that matter.**

- **Only one snake or ladder per move**: if the destination has another one, it is ignored this time
  (example 4).
- **Mark the destination, not the landing square.** A square with a ladder is never "occupied"; what is
  visited is where the player ends up. (The landing square may still be reachable as a *destination* of
  another jump.)
- Snakes can lead backwards; the visited array prevents cycles; the end may be unreachable (−1).

## Approaches

### 1. BFS over the squares 1..n^2; a die roll leads to the square or, if it holds one, to the end of its snake or ladder

**Complexity.** O(n²) squares × 6 moves.

<!-- code: bfs_over_squares -->

## The general form

See the table in [problem 752](../0752-open-the-lock/README.md): BFS over positions with bounded moves.

- 909 Snakes and Ladders (die rolls with forced jumps).
- 1345 Jump Game IV, 45 Jump Game II (jumps in an array).
- 752 Open the Lock, 127 Word Ladder.
- 1654 Minimum Jumps to Reach Home (state includes the last move).
- 2059 Minimum Operations to Convert Number.

## Edge cases

- A ladder whose destination holds another ladder or snake (not followed).
- Snakes that send every route back (−1).
- A ladder directly to the last square.
- The row direction for odd and even `n` (the top row may run either way).

## Related problems

- 1345 Jump Game IV, 752 Open the Lock, 45 Jump Game II.
