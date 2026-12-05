## The task

Return one root node for every **kind of subtree that occurs more than once** in a binary tree. Two subtrees
are duplicates if they have the same structure and the same values.

## Background

Comparing every pair of subtrees directly is O(n²) comparisons of O(n) each. The efficient approach gives each
subtree a **key that is equal exactly for identical subtrees**, and counts keys in a hash map (the "group by a
canonical key" pattern of problems 49 and 609).

**Key 1: a serialisation.** A postorder traversal builds, for each node, the string
`value,left-serialisation,right-serialisation` with a marker for null. As shown in problem 297, a traversal
with null markers determines the tree uniquely, so equal strings mean identical subtrees. Requirements: a
**separator** between values (`12` versus `1, 2`), and **null markers** (to distinguish a left child from a
right child).

The catch is size: the string of a subtree is as long as the subtree, so building and hashing all of them costs
O(n²) characters on a degenerate tree.

**Key 2: an id per distinct shape.** Assign small integers instead of strings. A subtree is identified by the
triple *(value, id of the left subtree, id of the right subtree)*; a map from triples to ids hands out a new id
the first time a triple is seen. Every key now has **constant size**, so the whole algorithm is O(n). This is
*hash consing*: the same trick identifies equal sub-expressions in compilers and builds minimal automata.

**Reporting each kind once.** A shape may occur three or more times: add the node to the result when the count
of its key reaches **exactly 2**, not on every repetition.

**Why postorder.** A node's key depends on its children's keys, so children are processed first; the function
returns the key to the parent: the pattern of problems 508 and 563.

## Approaches

### 1. Postorder: serialise every subtree to a string and count the strings

**Complexity.** O(n) nodes, but the strings have total length up to O(n²).

**Choose it when** asked this question; simplest to explain.

<!-- code: serialize_subtrees -->

### 2. Postorder: give each distinct (value, left id, right id) triple a small integer id

**Complexity.** O(n) time and space.

**Choose it when** a linear bound is requested.

<!-- code: subtree_ids -->

## The general form

See the grouping table in [problem 609](../0609-find-duplicate-file-in-system/README.md) and the tree-shape
table in [problem 572](../0572-subtree-of-another-tree/README.md).

- 652 Find Duplicate Subtrees (all repeated subtrees).
- 572 Subtree of Another Tree (one pattern tree).
- 1948 Delete Duplicate Folders in System (the same on a trie of folders).
- 508 Most Frequent Subtree Sum (a much weaker key: the sum).
- 297 Serialize and Deserialize Binary Tree (the uniqueness of the key).

## Edge cases

- A kind of subtree that occurs three or more times (reported once).
- Same values in mirrored positions (not duplicates).
- Multi-digit and negative values (the separator).
- No duplicates at all.

## Related problems

- 572 Subtree of Another Tree, 297 Serialize and Deserialize Binary Tree, 609, 1948.
