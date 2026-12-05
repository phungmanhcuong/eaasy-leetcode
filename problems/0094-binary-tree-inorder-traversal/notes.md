## The task

Return the values of a binary tree in **inorder**: for every node, first its whole left subtree, then the node,
then its whole right subtree.

## Background

**Three depth-first orders.** A depth-first walk meets every node three times: on the way down, between its two
subtrees, and on the way up. Taking the value at one of these moments gives preorder, inorder or postorder:

| Order | Sequence | Typical use |
|---|---|---|
| preorder | node, left, right | copy or serialize a tree; top-down information |
| **inorder** | left, node, right | **a binary search tree comes out sorted** |
| postorder | left, right, node | sizes, heights, deleting a tree; bottom-up information |

The sorted-output property is why inorder matters: validating a search tree (98), finding its k-th smallest value
(230), and turning it into a sorted list are all inorder walks.

**Recursion is a stack.** The recursive version keeps "which nodes am I inside of" on the call stack. The loop
version keeps the same information in its own stack; the Morris version stores it in the tree itself, in the unused
`right` pointers of some nodes.

## Approaches

### 1. Recursion

The definition, written down.

**Complexity.** Time O(n). Space O(h) for the call stack, where h is the height: O(log n) for a balanced tree, O(n)
for a chain.

**Choose it when** the tree is not extremely deep. For chains of 10⁴ and more nodes Python needs a raised recursion
limit, and Java can overflow its stack at around 10⁴–10⁵ frames.

<!-- code: recursive -->

### 2. Loop with an explicit stack

Go left as far as possible, pushing each node. Then pop a node (its left side is finished), record it, and repeat
the same procedure on its right child.

**Why it is correct.** A node is recorded when popped; it is popped only after everything pushed above it, which is
its whole left subtree, has been popped. Its right subtree is pushed only after it. That is the inorder.

**Complexity.** Time O(n): every node is pushed and popped once. Space O(h).

**Choose it when** depth may be large, or when the walk must be **paused and resumed**: the stack plus the current
node is the complete state, which is how a tree iterator is built (173 BST Iterator).

<!-- code: iterative_stack -->

### 3. Morris traversal (threads, no stack)

The stack is needed only to find the way back from a left subtree to its root. Morris stores that way back in the
tree: before going left from `node`, find the last node of the left subtree in inorder (its rightmost node, the
*predecessor*) and point its empty `right` to `node`. Arriving at `node` a second time through this thread means
the left side is finished: remove the thread, record `node`, go right.

**Complexity.** Time O(n): each edge is walked at most three times (once down, twice while searching for
predecessors). Extra space O(1). The tree is changed during the walk and restored at the end.

**Choose it when** O(1) memory is required (99 Recover Binary Search Tree asks for it). Do not use it when other
threads read the tree at the same time, or when the walk may stop early without restoring the threads.

<!-- code: morris -->

## The general form

*Visit a tree in a fixed order and do something at each node.* The three versions above are templates; only the
line `res.add(node.val)` changes:

- **Validate a search tree (98):** compare each value with the previous one.
- **k-th smallest (230):** count visits, stop at k (the loop version makes stopping easy).
- **Two-pointer tricks on a search tree (653):** two iterators, one forward and one in reverse inorder.
- **Preorder / postorder:** the recursive version moves one line; the loop version of postorder needs a
  "last visited" marker or a reversed modified preorder.

## Edge cases

- Empty tree.
- A chain to the left or to the right (maximum depth).

## Related problems

- 144 Preorder Traversal, 145 Postorder Traversal, 102 Level Order Traversal.
- 98 Validate Binary Search Tree, 230 Kth Smallest Element in a BST, 173 Binary Search Tree Iterator,
  99 Recover Binary Search Tree.
