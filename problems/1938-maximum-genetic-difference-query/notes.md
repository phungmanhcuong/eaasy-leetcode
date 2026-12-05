## The task

Each node of a rooted tree has a genetic value equal to its own number. For each query `(node, val)`, return the
largest `val XOR p`, where `p` is any node on the path from `node` up to the root (including both).

## Background

**The values on the root path are exactly what a DFS has "on its stack".** So answer the queries during a DFS
(offline): when the DFS enters a node, add its value to a bit trie; answer every query asked at that node; when the
DFS leaves the node, remove its value again.

**A trie with removal.** Each trie node counts how many stored values pass through it; a branch with count 0 is
treated as missing. The biggest XOR is found by choosing the opposite bit whenever possible
([problem 421](../0421-maximum-xor-of-two-numbers-in-an-array/README.md)).

**No recursion:** the tree can be a chain of 10⁵ nodes, so the DFS uses an explicit stack.

## Approaches

### 1. Group queries by node; walk the tree with a DFS keeping a bit trie of the values on the current root path (insert on the way down, remove on the way up); answer each node's queries from the trie

**Complexity.** O((n + q) · 18).

<!-- code: dfs_with_trie -->

## The general form

*Queries about the path from a node to the root: answer them during one DFS, keeping the path in a structure
that supports add and remove.*

- 1938 Maximum Genetic Difference Query.
- 1707 Maximum XOR With an Element From Array.
- 421 Maximum XOR of Two Numbers in an Array.

## Edge cases

- The query node is the root.
- A long chain.

## Related problems

- 1707, 421.
