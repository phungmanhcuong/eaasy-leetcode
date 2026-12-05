## The task

The *subtree sum* of a node is the sum of all values in the subtree rooted at it. Return the subtree sum(s)
that occur most often in the tree (all of them if there is a tie).

## Background

**One postorder pass computes every subtree sum.** A node's subtree sum is its own value plus the subtree sums
of its two children. A recursive function that **returns** the sum of its subtree gives every node's sum in
O(n) total; recomputing each sum from scratch would be O(n²) on a degenerate tree.

**Do something with each value on the way up.** While the recursion unwinds, each sum is recorded in a hash map
of counts. This is the two-part shape of most tree problems:

```text
value = combine(node, solve(left), solve(right))       ← what the parent needs (returned)
use(value)                                             ← what the problem asks (side effect / global)
```

Problems 543 (diameter), 124 (maximum path sum), 563 (tilt), 652 (duplicate subtrees) and 1339 are the same
skeleton with a different `combine` and a different `use`.

**Finishing.** The modes are the keys with the maximum count; with ties, return all of them.

## Approaches

### 1. Postorder: each call returns its subtree sum and records it in a counter

**Complexity.** O(n) time, O(n) space for the map (and O(h) for the recursion).

<!-- code: postorder_count -->

## The general form

See the table in [problem 124](../0124-binary-tree-maximum-path-sum/README.md): *a postorder function returns
one quantity and uses it for another.*

| Problem | Returned | Used for |
|---|---|---|
| 508 Most Frequent Subtree Sum | subtree sum | frequency count |
| 563 Binary Tree Tilt | subtree sum | add up |left − right| |
| 1339 Maximum Product of Splitted Binary Tree | subtree sum | best (total − s) · s |
| 652 Find Duplicate Subtrees | serialisation / id of the subtree | frequency count |
| 2265 Count Nodes Equal to Average of Subtree | (sum, count) | compare with the node's value |

## Edge cases

- A single node.
- All sums different (every sum is an answer).
- Zeros and negative values (different subtrees may have equal sums).

## Related problems

- 563 Binary Tree Tilt, 652 Find Duplicate Subtrees, 1339, 437 Path Sum III.
