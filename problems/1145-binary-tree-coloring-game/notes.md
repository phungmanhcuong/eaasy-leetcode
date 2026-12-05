## The task

On a binary tree with `n` nodes (`n` odd, values 1..n), the first player colours node `x` red, the second
player then colours another node `y` blue. They alternately colour an uncoloured **neighbour** (parent or
child) of a node of their own colour; a player who cannot move passes. The player with more nodes wins. Can
the second player choose `y` to guarantee a win?

## Background

**Removing `x` splits the tree into at most three regions:**

```text
the left subtree of x        the right subtree of x        everything else (through x's parent)
```

**The best move is to stand next to `x`.** If the second player chooses `y` adjacent to `x`, inside one of
the regions, red can never enter that region (its only entrance is through `y`), and blue eventually
colours **all of it**. Red, in turn, ends up with everything else. Choosing `y` deeper inside a region only
gives up the nodes between `y` and `x`.

So blue's best outcome is the size of the **largest region**, and blue wins iff that is a strict majority:

```text
max(size(left subtree), size(right subtree), n − left − right − 1)  >  n / 2
```

**Computation.** Find `x`, count the nodes of its two subtrees; the third region is the remainder.

**Why the game reduces to counting.** After the two opening moves, the regions are separated by coloured
nodes; each player simply fills what it can reach. There is no further interaction.

**Technique: "what does deleting one node do to a tree?"** It leaves the child subtrees plus the part
above; the sizes follow from one subtree-size computation. The same decomposition gives centroids (a node
whose removal leaves no part larger than `n / 2`): here blue wins exactly when `x` is **not** a centroid.
Related: 834 (sum of distances), 310 (minimum height trees), 2049 (count nodes with the highest score: the
product of the three region sizes).

## Approaches

### 1. The first player's node splits the tree into three regions (left subtree, right subtree, the rest); the second player wins iff one of them holds more than half of the nodes

**Complexity.** O(n) time, O(h) space.

<!-- code: regions_around_x -->

## The general form

*Sizes of the parts of a tree after removing a node: subtree sizes and the complement.*

- 1145 Binary Tree Coloring Game.
- 2049 Count Nodes With the Highest Score (product of the part sizes).
- 310 Minimum Height Trees, centroid computations.
- 834 Sum of Distances in Tree.
- 222 Count Complete Tree Nodes.

## Edge cases

- `x` is the root (no region above).
- `x` is a leaf (the rest of the tree is one region: blue wins when `n > 1`).
- A perfectly balanced split (no region exceeds half).
- A single node (blue has no move).

## Related problems

- 2049, 310 Minimum Height Trees, 834.
