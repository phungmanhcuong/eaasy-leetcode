## The task

Given a binary tree (not a search tree) and two of its nodes `p` and `q`, return their lowest common ancestor:
the deepest node that has both as descendants, a node being a descendant of itself.

## Background

In a search tree (problem 235) the values say which way to go. Here they say nothing; the targets must be
**found**, and the answer assembled from where they are found.

**Bottom-up: each subtree reports what it contains.** Let a function return, for the subtree under `node`:

```text
both targets inside   → their lowest common ancestor
exactly one inside    → that target
none inside           → null
```

With that contract the recursion writes itself:

- `node` is null → null. `node` is `p` or `q` → return `node` (whatever is below cannot change the answer for
  this subtree: if the other target is below, `node` is the LCA; if not, `node` is "the one found").
- Otherwise ask both children. If **both** return something, one target was found on each side: `node` is where
  the two paths meet, the LCA. If only one side returns something, pass it up unchanged: it is either the LCA
  found deeper down or the single target found so far.

One function, one return value with a double meaning. This is the "return to the parent what the parent needs"
pattern of problems 104, 110 and 124, and the compact form works because the problem guarantees that both
targets exist in the tree. (If a target might be absent, a count of targets found must be returned as well:
problem 1644.)

**Top-down alternative: ancestors as chains.** Record every node's parent during a traversal. The ancestors of
`p` form a chain up to the root; walk up from `q` until a node of that chain is met. This turns the tree problem
into "first common node of two linked lists" (problem 160) and is the natural method when parent pointers
already exist (1650).

**Identity, not value.** Targets are compared with `==` / `is`: they are nodes of the tree.

## Approaches

### 1. Postorder: return what was found below each node

**Complexity.** Every node is visited at most once: O(n) time, O(h) stack.

**Choose it when** asked this question.

<!-- code: postorder -->

### 2. Record each node's parent, then intersect the two ancestor chains

**Complexity.** O(n) time and space; the traversal stops as soon as both targets have been reached.

**Choose it when** recursion depth is a concern, or several queries will reuse the parent map.

<!-- code: parent_map -->

## The general form

See the table in [problem 235](../0235-lowest-common-ancestor-of-a-binary-search-tree/README.md). The postorder
contract "report what you contain" extends to:

- 1644 LCA II (targets may be missing): return also how many were found.
- 1676 LCA IV (many targets): the same code with a set of targets.
- 865 / 1123 Smallest Subtree with all the Deepest Nodes: return (depth, candidate).
- 1740 Find Distance in a Binary Tree: distance = depth(p) + depth(q) − 2·depth(LCA).
- 2096 Step-By-Step Directions: paths from the LCA to both targets.

## Edge cases

- One target is an ancestor of the other.
- A target is the root.
- Both targets deep in one subtree.
- Values that do not follow any order (nothing may be inferred from them).

## Related problems

- 235 Lowest Common Ancestor of a Binary Search Tree, 1650 Lowest Common Ancestor of a Binary Tree III, 160
  Intersection of Two Linked Lists, 1123 Lowest Common Ancestor of Deepest Leaves.
