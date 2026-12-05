## The task

From an array of distinct integers build the *maximum binary tree*: the root is the maximum; its left subtree
is built the same way from the elements to the left of the maximum, its right subtree from the elements to the
right.

## Background

**The definition is the recursive algorithm.** Find the maximum of the range, make it the root, recurse on both
sides. Each level of recursion scans its range, so the cost is O(n log n) for balanced splits and **O(n²)** for
a sorted array (every split is one-sided).

**The resulting tree is a Cartesian tree:** a heap by value (every parent is larger than its children) whose
inorder traversal is the original array. It can be built in **O(n)** with a monotonic stack.

**Building left to right.** Keep a stack of nodes whose values **decrease** from bottom to top (the right spine
of the tree built so far). For a new element `x`:

1. **Pop everything smaller than `x`.** Those elements lie to the left of `x` and are smaller: they belong to
   `x`'s left subtree. The **last** one popped (the largest of them) becomes `x`'s left child; the others are
   already attached below it as right children.
2. If the stack is not empty, its top is larger than `x` and lies to its left: `x` becomes that node's **right
   child** (replacing the previous right child, which has just been re-attached under `x`).
3. Push `x`.

At the end the bottom of the stack is the overall maximum, the root. Each element is pushed and popped once.

**What the stack reveals.** For each element, its parent in the Cartesian tree is the **smaller of its nearest
greater neighbours** on the left and on the right: the "next greater element" structure of problem 496. That
connection is why the same monotonic stack builds the tree.

Cartesian trees link several topics: range-maximum queries are lowest common ancestors in this tree, a treap is
a Cartesian tree with random priorities, and the largest rectangle in a histogram (84) is a traversal of the
min-version.

## Approaches

### 1. Build the tree left to right with a decreasing stack

**Complexity.** O(n) time, O(n) space.

**Choose it when** linear time is requested.

<!-- code: monotonic_stack -->

### 2. Recursion: the maximum is the root; build the two sides

**Complexity.** O(n²) in the worst case (sorted input), O(n log n) on average.

**Choose it when** asked this question: it is the definition, and fast enough for n ≤ 1000.

<!-- code: recursive_max_split -->

## The general form

See the monotonic-stack table in [problem 496](../0496-next-greater-element-i/README.md).

- 654 Maximum Binary Tree (build the Cartesian tree).
- 998 Maximum Binary Tree II (append one value: walk the right spine).
- 1008 Construct BST from Preorder (a stack over the right spine, by key order).
- 84 Largest Rectangle in Histogram, 907 Sum of Subarray Minimums (each element's range as an extreme: the
  tree's subtrees).
- 108 Convert Sorted Array to BST (split at the middle instead of at the maximum).

## Edge cases

- Increasing input (a left chain) and decreasing input (a right chain).
- A single element.
- The maximum at either end.

## Related problems

- 998 Maximum Binary Tree II, 496 Next Greater Element I, 84 Largest Rectangle in Histogram, 108.
