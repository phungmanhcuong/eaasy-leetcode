## The task

Delete the node with a given key from a binary search tree (if it exists) and return the root of the resulting
tree, which must still be a binary search tree. Time proportional to the height.

## Background

**Find, then repair.** The search is the usual BST descent. Removing the node leaves a hole, and how to fill it
depends on its children:

| The node has | What takes its place |
|---|---|
| no children | nothing (null) |
| one child | that child (its whole subtree keeps its order relative to the parent) |
| two children | a node that is larger than everything on the left and smaller than everything on the right |

**The two-children case.** The key that fits is the **inorder successor**: the smallest key of the right
subtree (go right once, then left as far as possible). Equally good: the predecessor, the largest key of the
left subtree. The standard method copies the successor's key into the node and then deletes the successor from
the right subtree; that second deletion is easy, because the successor has **no left child** (it is a leaf or
has only a right child).

**"Return the new subtree root" recursion.** Writing the function as *"delete key from this subtree and return
the subtree's (possibly new) root"*, with the caller storing the result (`root.left = delete(root.left, key)`),
makes every re-linking automatic, including deletion of the root itself. No parent pointers and no special
cases: the same idiom as removing from a linked list recursively (203) and as problem 669 / 701.

**The alternative repair.** Instead of copying a key, **re-link**: the right subtree takes the node's place,
and the left subtree is attached as the left child of the right subtree's smallest node. Correct and simple,
and node identities are preserved, but the tree's height can grow by the height of the left subtree: repeated
deletions degrade the balance.

**Several valid results** exist (successor or predecessor, copy or re-link); the judge accepts any tree that is
a BST with the right keys.

## Approaches

### 1. Recursive delete: a node with two children takes its successor's value, then the successor is deleted

**Complexity.** O(h) time and recursion depth.

**Choose it when** asked this question: the textbook method (Hibbard deletion).

<!-- code: replace_with_successor -->

### 2. Recursive delete: with two children, hang the left subtree under the smallest node of the right subtree

**Complexity.** O(h) time; may increase the height.

**Choose it when** node values must not be copied (nodes carry other data or are referenced elsewhere).

<!-- code: hang_left_under_successor -->

## The general form

*Modify a BST and keep its ordering, with a recursion that returns the new subtree root:*

- 450 Delete Node in a BST.
- 701 Insert into a Binary Search Tree.
- 669 Trim a Binary Search Tree (delete everything outside a range).
- 776 Split BST, 1038 / 538 (rewrite values in reverse inorder).
- 108 / 1382 (rebuild a balanced tree from the sorted keys).

## Edge cases

- The key is absent (the tree is returned unchanged).
- Deleting the root, also when it is the only node.
- A node with one child on either side.
- A successor that has a right subtree.

## Related problems

- 701 Insert into a Binary Search Tree, 669 Trim a Binary Search Tree, 285 Inorder Successor in BST, 98 Validate
  Binary Search Tree.
