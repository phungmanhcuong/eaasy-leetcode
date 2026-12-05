## The task

Return the *diameter* of a binary tree: the number of **edges** on the longest path between any two nodes. The
path need not pass through the root.

## Background

**Every path has a highest node.** A path in a tree goes up from one end to a turning point and down to the
other end. If the turning point is node `v`, the path consists of the deepest descent into `v`'s left subtree
plus the deepest descent into its right subtree:

```text
longest path that bends at v  =  height(left subtree) + height(right subtree)        (in edges)
```

where the height of a subtree counts its nodes on the longest downward path (0 for an empty subtree). The
diameter is the maximum of this quantity over all nodes.

**One postorder pass.** A function that returns the height of each subtree visits every node once. While it is
there, it has both child heights in hand and can update a global best with their sum. That is the
**"return one thing, record another"** pattern of problem 124 (maximum path sum), in its simplest form:

- *returned to the parent:* `1 + max(left, right)`: a path continuing upwards can use only **one** arm;
- *recorded:* `left + right`: a path that turns here uses **both**.

**The slow version** computes, for each node separately, the two heights by fresh traversals: O(n·h), up to
O(n²). The fast version is the same computation with the repeated height calls removed by reusing the returned
values.

**Edges versus nodes.** With the null height defined as 0, `left + right` is already the number of edges of the
bent path; no ±1 is needed. Mixing conventions is the usual source of off-by-one answers.

The same idea gives the diameter of a general tree (longest two child arms: 1245, 1522) and, with two
traversals instead, the "farthest node from the farthest node" method used in problem 310.

## Approaches

### 1. Postorder returning the height; at each node try left height + right height

**Complexity.** O(n) time, O(h) recursion stack.

**Choose it when** asked this question.

<!-- code: height_with_global -->

### 2. For every node compute both subtree heights separately

**Complexity.** O(n·h): O(n log n) on a balanced tree, O(n²) on a chain.

**Choose it when** deriving the solution; then remove the repeated work.

<!-- code: height_per_node -->

## The general form

See the table in [problem 124](../0124-binary-tree-maximum-path-sum/README.md). Paths that bend at a node:

| Problem | Arm value returned | Recorded at the bend |
|---|---|---|
| 543 Diameter of Binary Tree | height | left + right |
| 124 Binary Tree Maximum Path Sum | best downward sum (clamped at 0) | node + left + right |
| 687 Longest Univalue Path | longest equal-value arm | left arm + right arm |
| 1245 Tree Diameter, 1522 (N-ary) | longest arm | the two longest arms |
| 2246 Longest Path With Different Adjacent Characters | longest valid arm | the two longest valid arms |

## Edge cases

- A single node (0).
- A chain (the path is the whole tree).
- The longest path lying entirely inside one subtree.

## Related problems

- 124 Binary Tree Maximum Path Sum, 687 Longest Univalue Path, 104 Maximum Depth of Binary Tree, 1245 Tree
  Diameter.
