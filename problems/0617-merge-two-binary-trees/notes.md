## The task

Merge two binary trees by overlaying them: where both trees have a node, the merged node holds the **sum** of
the two values; where only one has a node, that node is used.

## Background

**Recursion on two trees at the same time.** The function receives the two nodes at the same position:

```text
one of them is missing  →  the merged subtree is simply the other one (whole subtree, no further work)
both exist              →  a node with the sum; merge the left children, merge the right children
```

The first rule is what makes the solution short *and* efficient: as soon as one side runs out, the recursion
stops and the remaining subtree is taken over wholesale. The work is proportional to the **overlap** of the two
trees, O(min(m, n)).

**New nodes or in place?** Creating a new node where both exist leaves the inputs' values untouched, but the
result still **shares** the adopted subtrees with the inputs. Modifying the first tree in place saves the
allocations. Which is acceptable depends on whether the caller still needs the original trees: say which one
you chose. A fully independent result needs a deep copy of the adopted subtrees.

**Iteratively,** keep a stack (or queue) of **pairs** of nodes that both exist; for each pair add the values
and handle each child position: adopt, push the pair, or leave.

Simultaneous traversal of two trees is the pattern of problems 100 (same tree), 101 (symmetric), 572 (subtree)
and 558 (OR of quad trees).

## Approaches

### 1. Recurse on both trees together: add where both exist, take the other where one is missing

**Complexity.** O(min(m, n)) time, O(height) recursion.

**Choose it when** asked this question.

<!-- code: recursive_merge -->

### 2. Stack of node pairs, merging into the first tree

**Complexity.** O(min(m, n)) time, O(height) stack; modifies the first tree.

**Choose it when** recursion is to be avoided.

<!-- code: iterative_pairs -->

## The general form

See the "combine two trees" list in
[problem 558](../0558-logical-or-of-two-binary-grids-represented-as-quad-trees/README.md).

## Edge cases

- One or both trees empty.
- Children on different sides (nothing overlaps below the root).
- Trees of different depths.

## Related problems

- 100 Same Tree, 558, 572 Subtree of Another Tree, 226 Invert Binary Tree.
