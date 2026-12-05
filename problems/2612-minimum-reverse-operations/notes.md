## The task

An array of length `n` has a single 1 at position `p`. One operation reverses a subarray of length `k` that does not
contain a banned position. For each position, return the fewest operations to move the 1 there, or −1.

## Background

**Where can one reversal send the 1?** If the 1 is at `i` and the window starts at `L`, it lands at `2L + k − 1 − i`. The
window must contain `i` and fit in the array, so `L` runs over a range. The landing spots form a range of positions with
the **same parity**, in steps of 2.

**BFS, but ranges are big.** Checking every landing spot every time would be O(n · k). Instead, skip positions that were
already visited: keep a "next unvisited" pointer per parity, like union-find. Each position is visited once, so the BFS
is almost linear.

Banned positions are simply marked as visited from the start.

## Approaches

### 1. From position i, reversals reach a whole range of positions with the same parity (step 2); BFS from p, and jump over already visited positions with a 'next unvisited' pointer per parity, so each position is visited once

**Complexity.** O(n · α(n)).

<!-- code: bfs_skip_visited -->

## The general form

*BFS where each node reaches a whole range: skip visited nodes with "next unvisited" pointers (or a sorted set).*

- 2612 Minimum Reverse Operations.
- 1871 Jump Game VII.

## Edge cases

- `k = 1` (nothing moves).
- Every move blocked by banned positions.

## Related problems

- 1871.
