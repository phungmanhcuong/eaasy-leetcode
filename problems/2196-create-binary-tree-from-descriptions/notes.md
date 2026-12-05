## The task

Each description `[parent, child, isLeft]` says that `child` is the left (`1`) or right (`0`) child of `parent`. Values
are unique. Build the tree and return its root.

## Background

**One node per value.** Keep a map from value to node so the same value always gets the same node, whichever
description mentions it first.

**The root** is the only value that never appears as a child.

## Approaches

### 1. Create each value's node once in a map; link children as described; the root is the only value that is never a child

**Complexity.** O(n).

<!-- code: map_of_nodes -->

## The general form

*Build a tree from parent–child pairs: a value-to-node map; the root is the one with no parent.*

- 2196 Create Binary Tree From Descriptions.
- 1361 Validate Binary Tree Nodes.

## Edge cases

- Descriptions in any order (a child listed before its parent).

## Related problems

- 1361.
