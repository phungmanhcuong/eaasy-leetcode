## The task

Nodes of a doubly linked list have `prev`, `next` and an optional `child` pointer to the head of another such
list, to any depth. **Flatten** the structure into a single-level doubly linked list in which a node's child
list comes directly after the node and before the node's original `next`. All `child` pointers must end up
null.

## Background

**The structure is a tree, and the wanted order is its preorder.** Read `child` as "left subtree" and `next` as
"right subtree": the flattened list visits *node, everything under child, everything under next*. This is
problem 114 (Flatten Binary Tree to Linked List) with doubly linked nodes.

**Splicing in place, O(1) memory.** Walk the list with one pointer. When the current node has a child:

1. find the **tail** of the child's level (follow `next` only);
2. connect that tail to the node's old `next`;
3. connect the node to the child;
4. clear the `child` pointer.

Then simply continue with `node.next`, which is now the child. Deeper children are still attached to nodes that
lie **ahead** in the list, so the same loop meets them later and splices them in turn. No recursion, no stack.

Each node is visited once by the main loop and at most once more by a tail search: O(n).

**With a stack: explicit preorder.** Pop a node, link it behind the previously visited one, push its `next` and
then its `child` (so the child is popped first). The stack holds the "continuations" (the `next` nodes waiting
for their turn), at most one per nesting level.

**Doubly linked means two pointers per link.** Every splice must set `prev` as well as `next`; forgetting
`node.next.prev = tail` (with the null check) or leaving a `child` pointer set are the usual failures, and they
are invisible if only the forward order is inspected. The tests here verify both directions and the cleared
children.

## Approaches

### 1. Walk the list; at a node with a child, splice the whole child list in right behind it

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: splice_child_in_place -->

### 2. Depth-first traversal with a stack: child before next

**Complexity.** O(n) time, O(depth) space.

**Choose it when** you prefer to state the order (preorder) and let the stack do the bookkeeping.

<!-- code: stack_preorder -->

## The general form

*Flatten a nested structure into a sequence in depth-first order:*

- 430 Flatten a Multilevel Doubly Linked List.
- 114 Flatten Binary Tree to Linked List (the same splice: left subtree's tail to the right child).
- 341 Flatten Nested List Iterator (lazily, with a stack).
- 897 Increasing Order Search Tree (inorder relinking).
- 138 Copy List with Random Pointer (interleaving and unweaving list nodes in place).

## Edge cases

- An empty list.
- A child on the last node of a level (nothing to reconnect behind it).
- Children nested several levels deep.
- A child list whose own last node has a child.

## Related problems

- 114 Flatten Binary Tree to Linked List, 341 Flatten Nested List Iterator, 138, 206 Reverse Linked List.
