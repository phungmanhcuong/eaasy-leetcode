## The task

Insert a value (guaranteed not to be present) into a binary search tree and return the root. Any resulting
valid BST is accepted.

## Background

**Insert where the search fails.** Search for the value as in
[problem 700](../0700-search-in-a-binary-search-tree/README.md). Since it is absent, the search ends at a
**null link**: precisely the position where the value would have been found. Attach a new **leaf** there. No
existing node moves, so the BST property is preserved everywhere.

**Recursive form: return the (possibly new) subtree.** `insert(node, val)` returns the root of the subtree
after insertion: a new node when `node` is null, otherwise `node` itself after assigning the result of the
recursive call to the correct child. The caller's `root.left = insert(root.left, val)` handles "the child was
null" and "the child existed" uniformly: the same convention as deletion (450) and trimming (669).

**Iterative form.** Walk down keeping the current node; when the child link in the required direction is
null, attach the leaf. A null root is the one special case. O(1) extra memory.

**Other valid answers.** The value could also be inserted higher up with a rotation or by restructuring (for
example as the new root, splitting the tree). Leaf insertion is the simplest, and it is what an unbalanced BST
does; balanced trees (AVL, red-black) insert a leaf the same way and then **rebalance** on the way back up.

**Shape depends on insertion order.** Inserting sorted keys one by one produces a chain of height `n`; this is
why problem 108 builds from the middle, and why self-balancing trees exist.

## Approaches

### 1. Recursion that returns the subtree with the value inserted

**Complexity.** O(h) time, O(h) stack.

**Choose it when** asked this question.

<!-- code: recursive_insert -->

### 2. Walk down to the null link where the value belongs and attach a leaf

**Complexity.** O(h) time, O(1) space.

**Choose it when** recursion is to be avoided.

<!-- code: iterative_insert -->

## The general form

See [problem 669](../0669-trim-a-binary-search-tree/README.md): tree surgery by returning the new subtree root.

- 700 Search in a BST (the walk).
- 701 Insert into a BST (attach at the null link).
- 450 Delete Node in a BST (replace by successor / child).
- 1008 Construct BST from Preorder Traversal (repeated insertion, or bounds).
- 108 Convert Sorted Array to BST (balanced construction).

## Edge cases

- An empty tree (the new node is the root).
- A value smaller or larger than everything (the end of the left or right spine).
- A value between a node and its child (goes below, not between).

## Related problems

- 700 Search in a Binary Search Tree, 450 Delete Node in a BST, 1008, 108.
