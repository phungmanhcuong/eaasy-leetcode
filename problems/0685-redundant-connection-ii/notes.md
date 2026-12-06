## The task

A **rooted tree** (every node except the root has exactly one parent; edges point from parent to child) on `n`
nodes received one extra directed edge. Return an edge whose removal restores a rooted tree; if several
qualify, the one that appears last.

## Background

The directed version of [problem 684](../0684-redundant-connection/README.md). In a rooted tree **every node
has in-degree 1 except the root (0)**. One extra edge `u → v` breaks this in one of three ways:

| Where the extra edge points | Result |
|---|---|
| to the root | every node has one parent, and there is a **cycle** (no node with two parents) |
| to a non-root node, from a non-descendant | a node with **two parents**, no cycle |
| to a non-root node, from one of its descendants | a node with **two parents** *and* a cycle |

**Step 1: look for a node with two parents.** If it exists, the answer is one of the two edges entering it
(removing anything else leaves the node with two parents). Call them `first` and `second` in input order.

**Step 2: decide with union-find, leaving `second` out.** Add all edges except `second`:

- **no cycle appears** → removing `second` works, and it is the later one: return `second`;
- **a cycle appears** → `second` was not the problem: return `first` (with `second` removed the remaining
  graph still contains a cycle, so the cycle must run through `first`);
- **no node had two parents** (case 1) → the edge that closes the cycle, exactly as in problem 684.

Why leave out `second` and not `first`: if both are removable the later one must be returned, so try it first.

**The brute-force check** removes each edge in turn, from the last backwards, and tests the definition:
every node has at most one parent, exactly one root, all nodes reachable from it. O(n²), with no case analysis:
the reference that the three-case reasoning is tested against.

## Approaches

### 1. Find the node with two parents (two candidate edges); union-find without the later candidate decides

**Complexity.** O(n log n) time, because the union-find shortens paths but does not join by size; adding union by size would make it O(n·α(n)). O(n) space.

**Choose it when** asked this question.

<!-- code: two_parents_then_cycle -->

### 2. From the last edge backwards, remove one edge and test whether a rooted tree remains

**Complexity.** O(n²) time.

**Choose it when** correctness matters more than speed (n ≤ 1000), or to validate approach 1.

<!-- code: try_removing_each_edge -->

## The general form

See the union-find table in [problem 684](../0684-redundant-connection/README.md).

*Validating a rooted tree: in-degrees first, then cycles / reachability.*

- 685 Redundant Connection II.
- 1361 Validate Binary Tree Nodes (in-degree ≤ 1, one root, all reachable).
- 261 Graph Valid Tree (undirected).
- 207 Course Schedule (cycle detection in a directed graph).
- 2360 Longest Cycle in a Graph (out-degree ≤ 1: functional graph).

## Edge cases

- A cycle through the root with no two-parent node.
- Two parents without a cycle (the later edge).
- Two parents with a cycle (the candidate that lies on the cycle, even if it is the earlier one).
- The cycle not involving the first nodes of the input.

## Related problems

- 684 Redundant Connection, 1361 Validate Binary Tree Nodes, 207 Course Schedule.
