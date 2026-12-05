## The task

Return every **full binary tree** (each node has 0 or 2 children) with exactly `n` nodes, all values 0, in any
order.

## Background

**The structure of a full binary tree.** A single node, or a root with two full binary trees as children. If
the left subtree has `l` nodes, the right has `n − 1 − l`:

```text
trees(1) = { a single node }
trees(n) = { root(L, R) :  L ∈ trees(l),  R ∈ trees(n − 1 − l),  l = 1, 3, 5, …, n − 2 }
```

**Parity.** Every full binary tree has an **odd** number of nodes (each internal node adds two children to the
count: `n = 2 · internal + 1`). So even `n` gives an empty answer, and only odd subtree sizes need to be
tried.

**Memoise by size.** `trees(k)` is needed many times; compute each size once. The subtrees stored for a size
can be **shared** by many larger trees (the same node object appears as a child in several results). That is
safe because the trees are never modified; deep-copying would cost more and is unnecessary for output.

**How many?** With `n = 2m + 1` nodes there are `C_m` trees, the m-th **Catalan number** (1, 1, 2, 5, 14, 42,
132, 429, 1430, 4862 for n = 1, 3, …, 19): the same count as binary trees with `m` nodes (96), ways to
parenthesise `m + 1` factors (241) or balanced strings of `m` bracket pairs (22). The output size bounds the
running time from below.

**The generation pattern**: *for every split of the size, combine every left result with every right result*:
is shared with 95 (unique BSTs II), 241 and 22.

## Approaches

### 1. Recursively: the root, a full tree of l nodes on the left and one of n - 1 - l on the right, for every odd l

**Complexity.** Proportional to the number of trees produced (Catalan growth).

**Choose it when** asked this question.

<!-- code: memo_by_size -->

### 2. The same table filled for sizes 1, 3, 5, ... in order

**Complexity.** The same.

**Choose it when** recursion is to be avoided.

<!-- code: bottom_up_by_size -->

## The general form

*Enumerate all recursive structures of a given size: split the size, take the product of the two sides.*

- 894 All Possible Full Binary Trees.
- 95 Unique Binary Search Trees II (the root's value splits the keys).
- 241 Different Ways to Add Parentheses (split at each operator).
- 22 Generate Parentheses.
- 96 Unique Binary Search Trees (counting only: Catalan numbers).

## Edge cases

- Even `n` (no tree).
- `n = 1` (the single node).
- The largest `n` (thousands of trees: sharing subtrees keeps memory reasonable).

## Related problems

- 95 Unique Binary Search Trees II, 96, 241 Different Ways to Add Parentheses, 22.
