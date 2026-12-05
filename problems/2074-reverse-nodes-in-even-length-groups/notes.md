## The task

Split a linked list into groups of sizes 1, 2, 3, 4, … in order; the last group gets whatever is left and may be
shorter. Reverse every group whose **actual** length is even.

## Background

**Walk group by group.** Keep the node just before the current group. Count how many nodes the group really has
(stop early at the end of the list).

**Reverse an even group in place,** as in [problem 25](../0025-reverse-nodes-in-k-group/README.md): turn its links
around, then connect the node before it to its old last node. Its old first node is now its last, and becomes the
"node before" the next group.

**The trap:** the last group's size is its real length, not its planned size. A planned group of 5 with only 4 nodes
left must be reversed.

## Approaches

### 1. Cut the list into groups of sizes 1, 2, 3, ... (the last one may be shorter); count each group's real length and reverse the links of groups with an even length

**Complexity.** O(n) time, O(1) space.

<!-- code: reverse_even_groups -->

## The general form

See [problem 25](../0025-reverse-nodes-in-k-group/README.md): reverse a stretch of a list between a "before" node and
an "after" node.

- 2074 Reverse Nodes in Even Length Groups.
- 25 Reverse Nodes in k-Group.
- 92 Reverse Linked List II.

## Edge cases

- A short last group with an even length.
- One node.

## Related problems

- 25, 92.
