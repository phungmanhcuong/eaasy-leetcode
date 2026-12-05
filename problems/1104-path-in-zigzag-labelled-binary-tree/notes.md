## The task

An infinite complete binary tree is labelled row by row: odd rows left to right, even rows **right to
left**. Return the labels on the path from the root to the node with the given label.

## Background

**The plain tree first.** With every row labelled left to right, the parent of `x` is `x / 2`, and row `r`
holds the labels `2^(r−1) … 2^r − 1`.

**A zigzag row is the mirror image of a plain row.** Within a level with first label `s` and last label
`e`, the node that carries label `x` in the zigzag tree sits where the plain tree has

```text
mirror(x) = s + e − x
```

**Parent of `x` in the zigzag tree.** Consecutive levels run in opposite directions, so exactly one of the
two (child level, parent level) is reversed relative to the plain tree. Either way the rule comes out the
same:

```text
parent(x) = mirror(x) / 2        (mirror taken in x's own level)
```

Check: if `x`'s level is reversed, `mirror(x)` is its plain label, whose plain parent is in a non-reversed
level: the true label. If `x`'s level is not reversed, the parent level is; the plain parent is `x / 2` and
its mirror in the parent level equals `mirror(x) / 2` (mirroring commutes with halving because each parent
covers two adjacent children).

Walk up to the root, collecting labels, and reverse.

**Bit view.** The level of `x` is its bit length; `mirror(x)` flips all bits below the leading one. The
path is found in O(log label) without building any tree.

## Approaches

### 1. Walk up from the label: the parent in a zigzag tree is the mirror image, within its level, of label / 2

**Complexity.** O(log label) time and output size.

<!-- code: mirror_and_halve -->

## The general form

*Index arithmetic on complete binary trees (heap numbering):*

- 1104 Path In Zigzag Labelled Binary Tree.
- 662 Maximum Width of Binary Tree, 919 Complete Binary Tree Inserter.
- 103 Binary Tree Zigzag Level Order Traversal (the traversal that produces such labels).
- 2509 Cycle Length Queries in a Tree (walk two labels up to their common ancestor).
- 1261 Find Elements in a Contaminated Binary Tree.

## Edge cases

- The root.
- Labels at either end of a level.
- Labels in reversed and in non-reversed levels.

## Related problems

- 103, 2509, 662.
