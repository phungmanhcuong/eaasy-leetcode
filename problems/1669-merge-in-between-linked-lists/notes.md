## The task

Remove the nodes at positions `a` to `b` (counting from 0) from `list1` and put all of `list2` in their place.

## Background

**Find two nodes in `list1`:** the one just **before** position `a`, and the one just **after** position `b`.
Then point the first one to the start of `list2`, and the last node of `list2` to the second one. (`a ≥ 1`,
so the node before `a` always exists.)

## Approaches

### 1. Find the node before position a and the node after position b in list1, then link list2 in between

**Complexity.** O(n + m) time, O(1) space.

<!-- code: find_and_splice -->

## The general form

*Splice linked lists: find the nodes at the edges of the cut, then relink.*

- 1669 Merge In Between Linked Lists.
- 92 Reverse Linked List II.
- 21 Merge Two Sorted Lists.

## Edge cases

- Replacing a single node (`a = b`).
- `b` being the second-to-last node.

## Related problems

- 92, 21.
