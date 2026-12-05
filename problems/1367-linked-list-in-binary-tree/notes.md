## The task

Does the binary tree contain a **downward path** (from a node to one of its children, then a grandchild, …)
whose values are exactly the values of the linked list, in order?

## Background

**Two questions, nested.**

1. **Where could the path start?** At any node of the tree.
2. **From a fixed start, does the list fit?** Compare values; on a match, the next list value must match the
   left child or the right child.

So: for every tree node, run the "does it fit from here" check. If any start works, the answer is yes.

**A common mistake.** Mixing the two questions in one function, so that after a partial match fails the
search "restarts" in the middle of the list. Keep the start search and the matching separate (example 6).

**Cost.** O(n · m) in the worst case for `n` tree nodes and a list of length `m` (m ≤ 100). A KMP-style
version can do it in O(n + m), but it is rarely needed.

**Related:** 572 (subtree of another tree: the same "try every start" structure), 1019, 28.

## Approaches

### 1. From each tree node, try to follow the list downward; if any start matches the whole list, answer yes

**Complexity.** O(n · m) time, O(height) space.

<!-- code: try_every_start -->

## The general form

*Find a pattern starting anywhere: try every start, then match from that start.*

- 1367 Linked List in Binary Tree.
- 572 Subtree of Another Tree.
- 28 Find the Index of the First Occurrence in a String.

## Edge cases

- A one-element list.
- Values matching in the wrong direction (upward).
- A failed partial match followed by a real match lower down.

## Related problems

- 572, 28.
