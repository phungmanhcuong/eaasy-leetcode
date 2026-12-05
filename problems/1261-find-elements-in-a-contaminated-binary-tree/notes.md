## The task

A binary tree was built with the rule: the root is 0, a left child of `x` is `2x + 1`, and a right child is
`2x + 2`. Then every value was overwritten with −1. Build a structure that recovers the tree and answers
`find(target)`: does the value appear in the tree?

## Background

**Recover the values with the same rule.** Walk the tree from the root, setting each child's value from
its parent's. This is the numbering of a binary heap stored in an array.

**Answer queries with a hash set.** Store every recovered value. Each `find` is then one lookup.

**A no-memory alternative.** The path to a value can be read from the value itself. Write `target + 1` in
binary; after the leading 1, each bit says go left (0) or right (1). Walk that path in the tree:
O(log target) per query and no extra memory.

**Related heap-numbering problems:** 919 (complete binary tree inserter), 958 (check completeness), 662
(maximum width), 1104 (zigzag labels).

## Approaches

### 1. Restore the values top-down (left child 2x + 1, right child 2x + 2) and keep them in a hash set

**Complexity.** O(n) to build, O(1) per `find`, O(n) memory.

<!-- code: recover_into_set -->

## The general form

See [problem 919](../0919-complete-binary-tree-inserter/README.md): heap numbering of tree positions.

- 1261 Find Elements in a Contaminated Binary Tree.
- 919, 958, 662, 1104.

## Edge cases

- A tree with only the root.
- Values that would exist in a full tree but are missing here.
- Chains to one side.

## Related problems

- 919, 662, 1104.
