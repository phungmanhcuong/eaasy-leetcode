## The task

Given a binary **search** tree and two of its nodes `p` and `q`, return their lowest common ancestor: the deepest
node that has both as descendants, where a node counts as a descendant of itself.

## Background

**The lowest common ancestor is where the paths to `p` and `q` part.** Walk from the root towards both targets
at once. As long as both lie in the same subtree, the walk continues that way. The first node at which they
would go different ways, or which is one of the targets itself, is the answer: above it every node is a common
ancestor, below it no node is.

**In a search tree the direction is known from the values alone.** At a node with value `v`:

```text
p, q both < v     both targets are in the left subtree:  go left
p, q both > v     both are in the right subtree:         go right
otherwise         v lies between them (or equals one):   this is the split point
```

No searching, no visited information, no return values: one descent of length at most the height. Stated as a
value condition: **the answer is the first node on the way down whose value lies in `[min(p, q), max(p, q)]`.**

Compare with problem 236, the same question on an arbitrary binary tree: there nothing tells which way the
targets are, so the whole tree may have to be explored (O(n)). The ordering invariant of a search tree turns an
exploration into a single guided path; that is the theme of every BST problem (search, insert, range queries,
k-th element).

**How the tests are written.** The solution receives **nodes**, not values. Each case gives the tree and the two
values; a small adapter finds the nodes with those values, calls the solution, and reports the value of the node
returned.

## Approaches

### 1. Walk down from the root until the two targets split

**Complexity.** O(h) time, O(1) space.

**Choose it when** asked this question.

<!-- code: iterative_descent -->

### 2. The same descent, written recursively

**Complexity.** O(h) time, O(h) stack (the calls are tail calls, which Java and Python do not optimise).

<!-- code: recursive_descent -->

## The general form

*Lowest common ancestor, by what the tree offers:*

| Setting | Method |
|---|---|
| search tree (235) | descend by comparing values: O(h) |
| any binary tree (236) | postorder search: a node is the answer when the targets are found in two different places below it |
| parent pointers (1650) | align the depths and walk up together (problem 160's idea) |
| many queries on one tree | binary lifting (1483) or Euler tour + range minimum: O(log n) or O(1) per query |
| deepest leaves (1123, 865) | return (depth, node) from each subtree |

## Edge cases

- One target is an ancestor of the other (the answer is that target).
- The targets given in either order.
- The answer is the root.
- Both targets deep in the same subtree.

## Related problems

- 236 Lowest Common Ancestor of a Binary Tree, 1650 Lowest Common Ancestor of a Binary Tree III, 98 Validate
  Binary Search Tree, 700 Search in a Binary Search Tree.
