## The task

Return every path from the root of a binary tree to a leaf, each written as its node values joined by `->`.

## Background

The root-to-leaf pattern of [problem 112](../0112-path-sum/README.md) with the path itself as the state carried
down, and a formatting step at the leaves. Problem 113 collected the paths that had a given sum; here every path
is collected, as text.

**Two ways to carry the path** (as in problem 113):

- **One shared list, push on entry and pop on exit** (backtracking). At a leaf the list is joined into a string,
  which also makes the copy that the result needs.
- **A separate string per branch.** Each child gets `path + "->" + value`. No undo, at the cost of building a
  new string at every node: O(depth) work per node, O(n·h) in total instead of O(n) plus the output.

For a tree with at most 100 nodes the difference is nothing; on deep trees repeated string concatenation is the
classic accidental quadratic. Joining a list once at the end is the cheap way to build text piece by piece
(`StringBuilder` in Java, `"".join` in Python).

**The leaf test, again.** A path ends at a node with **no** children. A node with one child is not a leaf, and a
missing child does not end a path. Writing the recursion as "null → emit the path" would emit a path twice at
every leaf and once at every one-child node.

## Approaches

### 1. Depth-first with one shared path, joined at the leaves

**Complexity.** O(n) for the walk, plus the size of the output (each of up to n/2 paths has up to h values).

**Choose it when** asked this question.

<!-- code: backtracking -->

### 2. Loop with a stack of (node, path text so far)

**Complexity.** O(n·h) time and memory for the path strings.

**Choose it when** recursion is unwanted.

<!-- code: iterative -->

## The general form

See the root-to-leaf table in problem 112. Text-building members: 988 Smallest String Starting From Leaf, 1457
Pseudo-Palindromic Paths (carry a bitmask of digit parities instead of the path), 129 Sum Root to Leaf Numbers.

## Edge cases

- A single node (one path, no arrow).
- Negative and multi-digit values.
- A node with exactly one child.

## Related problems

- 112 Path Sum, 113 Path Sum II, 129 Sum Root to Leaf Numbers, 988 Smallest String Starting From Leaf.
