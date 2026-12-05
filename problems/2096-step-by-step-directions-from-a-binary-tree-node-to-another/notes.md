## The task

In a binary tree with distinct values, give the shortest directions from the node `startValue` to the node
`destValue`: `L` (go to the left child), `R` (right child) and `U` (go to the parent).

## Background

**Both paths start at the root.** Write the path from the root to each node as a string of `L` and `R`. The part they
share leads to their lowest common ancestor; drop it.

**Then:** from the start node, go up once for each remaining letter of its path (`U` each), and follow the remaining
letters of the destination's path down.

**Deep trees.** A tree can be a chain of 10⁵ nodes, so the search uses a stack instead of recursion. (The Python
version builds path strings while walking, which is fine for typical trees; the Java version uses parent links to
keep memory small.)

## Approaches

### 1. Write the path from the root to each of the two nodes as L/R letters; drop the part they share; climb up ('U') for every remaining letter of the start path, then follow the rest of the destination path

**Complexity.** O(n).

<!-- code: root_paths -->

## The general form

*Paths between two tree nodes: root paths, drop the common prefix (that is the lowest common ancestor).*

- 2096 Step-By-Step Directions From a Binary Tree Node to Another.
- 236 Lowest Common Ancestor of a Binary Tree.

## Edge cases

- The start is an ancestor of the destination (no `U`).
- The destination is an ancestor of the start (only `U`).

## Related problems

- 236.
