## The task

A tree is rooted at node 0, and each edge has a length. A *special path* goes downward (from a node to one of its descendants) and never visits
two nodes with the same value. Return the length of the longest special path, and the fewest nodes among the longest ones.

## Background

**A sliding window on the root path.** During a DFS, the nodes from the root to the current node form a path. The longest special path ending at
the current node is a window at the end of that path: it starts just after the last earlier position of any repeated value. Keep, for each value,
its last position on the path. The window start only moves forward as we go deeper.

**Lengths.** With the distance from the root to each depth, a window's length is one subtraction.

**Fewest nodes.** Edges can have length 0. Then a shorter window (starting lower) can have the same length. Distances never go down along the
path, so a binary search finds the last depth with the same distance as the window start; starting there gives the fewest nodes.

**Going back up.** When the DFS leaves a node, restore the old position of its value.

**Deep trees.** The tree can be a long chain, so the DFS uses its own stack instead of recursion.

## Approaches

### 1. Walk the tree with DFS, keeping the path from the root; for each node, the special path ending there starts just after the last earlier position of a repeated value (a sliding window on the path); distances from the root give each path's length

**Complexity.** O(n).

<!-- code: window_on_path -->

## The general form

*"Longest downward path with distinct values": a sliding window over the root-to-node path during DFS, undone on the way back.*

- 3425 Longest Special Path.
- 3 Longest Substring Without Repeating Characters.

## Edge cases

- Two nodes with the same value (the answer is a single node: length 0).

## Related problems

- 3.
