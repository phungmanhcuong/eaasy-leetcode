## The task

Count the nodes of a **complete** binary tree: every level is full except possibly the last, and the last level
is filled from the left. The algorithm must run in less than O(n) time.

## Background

Counting the nodes of an arbitrary tree needs a visit to every node. The promise "complete" contains almost all
the information; the only unknown is **how many nodes the last level has**.

**Facts about complete trees.**

- A perfect tree with `h` levels has `2ʰ − 1` nodes.
- The leftmost path reaches the last level, so the height is found by walking left: O(log n).
- Both subtrees of the root are complete, and **at least one of them is perfect**.

**Approach A: decide which subtree is perfect.** Compare the heights of the two subtrees, each measured along
its own left edge:

```text
left height == right height   the last level reaches into the right subtree, so the LEFT subtree is perfect
left height >  right height   the last level ends inside the left subtree, so the RIGHT subtree is perfect
                              (with one level fewer)
```

The perfect side is counted by formula (`2ʰ − 1`, plus 1 for the root gives `2ʰ`); recurse into the other side
only. Each level of recursion costs two height walks of O(log n), and there are O(log n) levels: **O(log² n)**.

**Approach B: binary search the last level.** Number the positions of the last level `0 … 2ᵈ − 1` from the left.
The nodes present are a prefix of these positions (filled from the left): a monotone predicate, so binary search
finds the last position that holds a node. To test position `k`, walk from the root reading the **bits of `k`**
from the highest: 0 means left, 1 means right. Each test is O(log n), and there are O(log n) tests.

The second approach shows two reusable ideas: **the path to a node in a complete tree is the binary
representation of its index** (the same numbering as a heap stored in an array), and binary search over
positions that are never materialised.

## Approaches

### 1. Compare the heights of the two subtrees: one of them is perfect

**Complexity.** O(log² n) time, O(log n) stack.

**Choose it when** asked this question.

<!-- code: compare_heights -->

### 2. Binary search for the last node on the bottom level

**Complexity.** O(log² n) time, O(1) extra space.

**Choose it when** you want the iterative version, or the index-to-path idea itself.

<!-- code: binary_search_last_level -->

### 3. Visit every node

**Complexity.** O(n) time. It ignores the structure and does not meet the requirement; the reference version.

<!-- code: count_all -->

## The general form

*Use the shape guarantee of a complete tree: it is an array in disguise.* Node `i` (1-based, level order) has
children `2i` and `2i + 1`, and its path from the root is the binary form of `i` after the leading 1.

- 222 Count Complete Tree Nodes.
- 919 Complete Binary Tree Inserter: find the insertion point by the bits of `n + 1`.
- 958 Check Completeness of a Binary Tree, 662 Maximum Width of Binary Tree: number the nodes with `2i`, `2i + 1`.
- Binary heaps (215, 23, 295) rely on the same indexing.

## Edge cases

- Empty tree; one node.
- A perfect tree (the last level is full).
- The last level holding exactly one node, and exactly half.

## Related problems

- 958 Check Completeness of a Binary Tree, 919 Complete Binary Tree Inserter, 104 Maximum Depth of Binary Tree,
  662 Maximum Width of Binary Tree.
