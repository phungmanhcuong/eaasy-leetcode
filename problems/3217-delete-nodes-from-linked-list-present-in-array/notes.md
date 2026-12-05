## The task

Remove every node whose value appears in `nums` from the linked list.

## Background

**A set and a dummy node.** The set makes "should this go?" fast. A dummy node in front of the head means the head can be removed the same
way as any other node.

## Approaches

### 1. Put the values to delete in a set; walk the list from a dummy node and unlink every node whose value is in the set

**Complexity.** O(n + m).

<!-- code: skip_listed -->

## The general form

*Delete nodes from a linked list: a dummy node in front, then unlink.*

- 3217 Delete Nodes From Linked List Present in Array.
- 203 Remove Linked List Elements.

## Edge cases

- The head is removed.

## Related problems

- 203.
