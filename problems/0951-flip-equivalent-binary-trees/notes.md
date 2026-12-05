## The task

A *flip* swaps the left and right subtrees of a node. Two binary trees (with **unique** node values) are
*flip equivalent* if one can be turned into the other by some flips. Decide whether they are.

## Background

**Recursive definition.** Trees `A` and `B` are flip equivalent iff

- both are empty; or
- both are non-empty with equal root values, and their children match **either straight**
  (`A.left ~ B.left` and `A.right ~ B.right`) **or crossed** (`A.left ~ B.right` and `A.right ~ B.left`).

This is the "same tree" recursion (100) with a second way to pair the children; with only the crossed pairing
it is the "mirror" test (101).

**Cost.** In general, trying both pairings at every node could branch four ways. Here values are unique: a
pairing whose roots differ fails immediately, so at most one pairing survives and the work is linear in the
smaller tree.

**Canonical form.** A flip-equivalence class has a natural representative: at every node put the child with
the smaller value first (an absent child counts as −1). Two trees are equivalent iff their canonical
traversals (with markers for absent children) are equal. Normalise-then-compare is the general way to test
equivalence under a group of rearrangements (anagram keys, 49; rotated strings, 796; isomorphic tree hashing,
652).

## Approaches

### 1. Recurse on both trees: the children match either straight or crossed

**Complexity.** O(min(n₁, n₂)) time, O(height) stack.

**Choose it when** asked this question.

<!-- code: recursive_match -->

### 2. Bring both trees into a canonical shape (smaller child value first) and compare their traversals

**Complexity.** O(n₁ + n₂) time and space.

<!-- code: canonical_order -->

## The general form

*Comparing two trees by simultaneous recursion:*

| Problem | Child pairing |
|---|---|
| 100 Same Tree | left-left, right-right |
| 101 Symmetric Tree | left-right, right-left |
| 951 Flip Equivalent Binary Trees | either |
| 572 Subtree of Another Tree | same-tree test at every node |
| 617 Merge Two Binary Trees | left-left, right-right, building a result |

## Edge cases

- Both trees empty (true); exactly one empty (false).
- A single child on different sides.
- The same set of values with different parent relations.

## Related problems

- 100 Same Tree, 101 Symmetric Tree, 572 Subtree of Another Tree.
