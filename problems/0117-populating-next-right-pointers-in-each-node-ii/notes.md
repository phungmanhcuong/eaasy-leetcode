## The task

As in problem 116, set each node's `next` pointer to the node on its right on the same level (null for the last
one), but the tree is now **any** binary tree. The follow-up again asks for constant extra memory.

## Background

[Problem 116](../0116-populating-next-right-pointers-in-each-node/README.md) relied on the tree being perfect:
`node.left.next = node.right` and `node.right.next = node.next.left`. In a general tree children may be missing
and the next node on a level may hang under a parent that is several steps away:

```text
        1
      /   \
     2  →  3
    /        \
   4    →     5        4's next is the child of a different, non-adjacent parent side
```

The idea survives, with a cleaner formulation: **a linked level is a list; walk it, and build the next level as
a list too.**

**Build the next level with a dummy head.** While walking level `d` through its `next` pointers, append every
existing child, in order, to a growing list: `tail.next = child; tail = child`. The children are appended in
left-to-right order, so their `next` pointers are exactly what is asked. A **dummy node** in front of that list
removes the question "which child is the first one of the next level?": after the walk, `dummy.next` is the next
level's first node, wherever in the tree it is (possibly under the last parent).

This is the "append to a tail behind a dummy head" pattern of problems 2, 21 and 86, used once per level. One
dummy can be reused for all levels (reset `dummy.next = null`) to keep the extra memory strictly constant.

**The recursive trap.** A recursive solution modelled on problem 116 must find "the next existing child along
the parent's `next` chain", and must process the **right subtree before the left**, because linking a left
subtree's level needs the links of the levels to its right to be complete already. Getting that order wrong
passes simple tests and fails on wide, sparse trees (the last case in `cases.json`). The level-by-level loop has
no such ordering issue.

## Approaches

### 1. Walk each linked level, building the next level's list behind a dummy head

**Complexity.** Each node is visited once as a parent and appended once as a child: O(n) time, O(1) extra space.

**Choose it when** asked this question; it also solves problem 116 unchanged.

<!-- code: dummy_head_per_level -->

### 2. Level order with a queue

**Complexity.** O(n) time, O(w) space.

**Choose it when** constant memory is not required.

<!-- code: bfs_queue -->

## The general form

*Process a tree level by level without a queue: the links made on one level are the iterator for the next.* The
dummy-head-per-level loop is a queue-free breadth-first search for any tree that has (or can be given) sibling
links; with it, level-based problems (102, 103, 199, 637) run in O(1) extra memory on such trees.

## Edge cases

- Empty tree; chains (every level has one node).
- A node with no children between two nodes that have some.
- The first node of the next level lies under a parent that is not the first of its level.
- Wide levels whose links must be complete before the level below is linked.

## Related problems

- 116 Populating Next Right Pointers in Each Node, 102 Binary Tree Level Order Traversal, 199 Binary Tree Right
  Side View, 86 Partition List.
