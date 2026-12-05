## The task

Implement an iterator over a binary search tree that returns its values in ascending order: `next()` gives the
next smallest value, `hasNext()` says whether one is left. The follow-up asks for average O(1) time per call and
O(h) memory, where h is the height of the tree.

## Background

**An iterator is a traversal that can be paused.** The values in ascending order are the inorder traversal
(problem 94). A recursive traversal cannot stop in the middle and hand back control; its state lives on the call
stack. The **loop version with an explicit stack** has its whole state in a data structure, so the loop body can
be split across calls:

```text
inorder loop                               iterator
-----------------------------------        ---------------------------------------
while node or stack:
    while node: push; node = node.left     constructor / after each next: push the left spine
    node = stack.pop()                     next(): pop
    visit(node)                                    return its value
    node = node.right                              push the left spine of node.right
```

**The invariant.** The stack holds exactly the nodes that have been reached but not yet returned, each with its
left subtree already finished; the top is the smallest remaining value. `hasNext()` is "is the stack non-empty".

**Amortised O(1).** A single `next()` may push many nodes (a long left spine), but every node is pushed once and
popped once over the whole iteration: `n` calls cost O(n) in total. The stack never holds more than one node per
level: O(h) memory.

**Eager versus lazy.** Flattening the tree into an array in the constructor is simpler and gives worst-case O(1)
per call, at the price of O(n) memory and O(n) work even if only the first few values are ever requested. Lazy
iteration does work only as it is asked for; that is what makes it composable (merging two trees, stopping
early, iterating a huge or changing structure).

## Approaches

### 1. Controlled inorder: a stack of the left spine

**Complexity.** Amortised O(1) per call, O(h) memory.

**Choose it when** asked this question; it meets the follow-up.

<!-- code: stack_lazy -->

### 2. Flatten the tree into an array up front

**Complexity.** O(n) construction, O(1) per call, O(n) memory.

**Choose it when** all values will be consumed anyway and simplicity matters.

<!-- code: flatten_first -->

## The general form

*Turn a traversal into an iterator by keeping its stack explicitly:*

- 173 BST Iterator (forward); 1586 BST Iterator II (also backwards: keep the produced values).
- 653 Two Sum IV, 1214 Two Sum BSTs: a forward and a reverse iterator used as two pointers.
- 341 Flatten Nested List Iterator, 251 Flatten 2D Vector: a stack of positions in nested containers.
- 284 Peeking Iterator, 281 Zigzag Iterator: adapters around iterators.
- 272 Closest Binary Search Tree Value II: two iterators moving outwards from a target.

## Edge cases

- A single node.
- Chains (the stack holds everything, or one node at a time).
- `hasNext()` called several times in a row.
- A right child that has its own left subtree.

## Related problems

- 94 Binary Tree Inorder Traversal, 341 Flatten Nested List Iterator, 653 Two Sum IV, 230 Kth Smallest Element in
  a BST.
