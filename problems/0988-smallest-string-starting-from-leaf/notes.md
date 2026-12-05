## The task

Each node holds a letter (`0 → 'a'`, …, `25 → 'z'`). Return the lexicographically smallest string that
**starts at a leaf and ends at the root**.

## Background

**Enumerate the root-to-leaf paths; compare the complete strings.** A DFS carries the string built so far.
Because the string reads from the leaf **up**, each step **prepends** the child's letter. At a leaf, compare
with the best string so far.

**Why a bottom-up "best of the two children" DP is wrong.** It is tempting to compute, for each node, the
smallest string from a leaf up to that node and extend the smaller child's string. But the comparison can
flip when letters are appended **at the end** (the ancestors' letters):

```text
"ab" < "abab"      but      "ab" + "z" = "abz"  >  "abab" + "z" = "ababz"
```

A string that is a proper prefix of another is smaller on its own, yet becomes larger once a big letter
follows. The optimal substructure fails, so complete strings must be compared (case 6 is built on this).

**Cost.** Each leaf comparison costs O(h): O(n · h) overall, fine for 8,500 nodes.

**Leaf definition.** A node with **one** child is not a leaf: its string does not count.

**Root-to-leaf path family.** 257 (list the paths), 129 (sum root-to-leaf numbers), 112 / 113 (path sum),
1022 (binary numbers).

## Approaches

### 1. DFS carrying the string from the current node up to the root; compare complete strings at the leaves

**Complexity.** O(n · h) time.

<!-- code: dfs_with_suffix -->

## The general form

*Process every root-to-leaf path: DFS with the accumulated path, act at the leaves.*

- 988 Smallest String Starting From Leaf.
- 257 Binary Tree Paths, 113 Path Sum II.
- 129 Sum Root to Leaf Numbers, 1022 Sum of Root To Leaf Binary Numbers.
- 1457 Pseudo-Palindromic Paths in a Binary Tree.

## Edge cases

- A single node.
- A node with one child (not a leaf).
- A leaf string that is a prefix of another leaf's string below a common ancestor.
- Leaves at different depths.

## Related problems

- 257 Binary Tree Paths, 129 Sum Root to Leaf Numbers, 113.
