## The task

You get a tree, an exact copy of it, and a **node** (`target`) of the original tree. Return the node at the
same place in the copy.

## Background

**Walk both trees at the same time.** Move through the original and the copy in step: whenever you go left
in one, go left in the other. When the original node **is** the target (the same object, not just the same
value), the node you are on in the copy is the answer.

**Why compare the node itself, not its value?** In a harder version of the problem values may repeat; two
nodes with the same value would then be confused. Comparing the object always works.

**How it is tested here.** The test builds the original tree and a separate copy, passes the real target
node, and checks that the returned node belongs to the copy.

## Approaches

### 1. Walk the original and the cloned tree side by side; when the original node is the target, return the cloned node at the same place

**Complexity.** O(n) time, O(height) space.

<!-- code: walk_in_parallel -->

## The general form

*Two trees with the same shape: walk them together.*

- 1379 Find a Corresponding Node of a Binary Tree in a Clone of That Tree.
- 100 Same Tree.
- 617 Merge Two Binary Trees.

## Edge cases

- The target is the root.
- A tree that is a single chain.
- A single node.

## Related problems

- 100, 617.
