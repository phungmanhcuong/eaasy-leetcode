## The task

Return the maximum of `|a.val − b.val|` over all pairs of nodes where `a` is an **ancestor** of `b`.

## Background

**Ancestor-descendant pairs live on root-to-node paths.** For a node `b`, its ancestors are exactly the
nodes on the path from the root. The best partner for `b` is the path's **minimum or maximum**. So carry
those two numbers down the tree:

```text
visit(node, low, high):
    low, high = min(low, node.val), max(high, node.val)
    best = max(best, high − low)
    visit children with (low, high)
```

`high − low` on a path is always realised by two nodes of that path, one above the other: an
ancestor-descendant pair.

**Top-down vs. bottom-up.** The mirror image computes, for each node, the min and max of its **subtree** and
compares the node with them. Both are O(n); passing information down is simpler here because no return
values need combining.

**Not across branches.** Values in different subtrees are not related: `[50, 0, 100]` gives 50, not 100.
Carrying the range along the path enforces this automatically.

**Depth.** The tree has up to 5,000 nodes and may be a chain: explicit stack.

**Pattern: "state inherited from ancestors".** 1448 (count good nodes: path maximum), 98 (validate BST:
allowed range), 1022 / 129 (path value), 437 (path sum III: prefix sums along the path).

## Approaches

### 1. Carry the minimum and maximum of the current root-to-node path; every node compares itself with both

**Complexity.** O(n) time, O(h) space.

<!-- code: path_min_max -->

## The general form

*A quantity over ancestor-descendant pairs: propagate a summary of the path downward.*

- 1026 Maximum Difference Between Node and Ancestor (min and max).
- 1448 Count Good Nodes in Binary Tree (max).
- 98 Validate Binary Search Tree (bounds).
- 437 Path Sum III (prefix-sum counts).
- 2096-style path queries.

## Edge cases

- Two nodes.
- All values equal (0).
- Extremes in different branches (not a valid pair).
- The best pair deep inside, not involving the root.

## Related problems

- 1448, 98 Validate Binary Search Tree, 124.
