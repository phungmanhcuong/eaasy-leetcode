## The task

In a **perfect** binary tree (every inner node has two children, all leaves on one level) each node has an extra
pointer `next`. Set every `next` to the node immediately to its right on the same level, or null for the last
node of a level. The follow-up asks for constant extra memory (the recursion stack does not count).

## Background

**Level order with a queue** (problem 102) solves it at once: nodes of one level leave the queue consecutively;
link each to the one after it. That costs O(w) memory for the queue, up to n/2.

**The pointers being built can replace the queue.** Once a level is linked, it is a linked list: it can be
walked from left to right through `next` without any queue. And while walking level `d`, the links of level
`d + 1` can be created:

```text
        1
      /   \
     2  →  3            level d is linked
    / \   / \
   4 → 5 → 6 → 7        two kinds of links to create on level d + 1
     (a)  (b)  (a)
```

- (a) **inside one parent:** `node.left.next = node.right`;
- (b) **across the gap between two parents:** `node.right.next = node.next.left`, which is reachable exactly
  because level `d` is already linked.

Then move down to the leftmost node of the next level and repeat. The tree is processed with two moving
pointers: O(1) extra memory.

"Use the structure you have just built as the data structure for the next step" is the idea; it is the same
economy as Morris traversal (94) and the interleaved copies of problem 138.

**Why perfection matters.** Both link rules assume that every child exists (`node.left`, `node.right`,
`node.next.left`). In an arbitrary tree the next node on a level may be several parents away and any child may be
missing: that is problem 117, which needs a more careful "find the next existing child" step.

## Approaches

### 1. Use the next pointers of each finished level to link the level below

**Complexity.** Every node is visited once: O(n) time, O(1) extra space.

**Choose it when** the follow-up is asked.

<!-- code: level_by_level_links -->

### 2. Recursion: link the two children and the child across the gap

A preorder walk: a node's own `next` has been set by its parent before the node is visited, so rule (b) can use
it. (It must be preorder: the links of a level are needed before the level below is processed.)

**Complexity.** O(n) time, O(h) = O(log n) stack.

**Choose it when** the shortest code is wanted.

<!-- code: recursive -->

### 3. Level order with a queue

**Complexity.** O(n) time, O(w) space.

**Choose it when** in doubt; it also works unchanged for any binary tree (problem 117).

<!-- code: bfs_queue -->

## The general form

See the per-level table in problem 102. Linking levels sideways:

- 116 (perfect tree) and 117 (any tree).
- 199 Right Side View: the last node of each level, without links.
- 1161 Maximum Level Sum, 2471 Minimum Number of Operations to Sort a Binary Tree by Level: other per-level work.
- 430 Flatten a Multilevel Doubly Linked List: the opposite direction, levels spliced into one list.

## Edge cases

- Empty tree; a single node.
- Links across subtrees that are far apart (`5 → 6` in the picture, and deeper levels).
- The last node of each level keeps `next = null`.

## Related problems

- 117 Populating Next Right Pointers in Each Node II, 102 Binary Tree Level Order Traversal, 199 Binary Tree
  Right Side View.
