## The task

A tree with `n` nodes is given by its edges. Any node can be chosen as the root. Return all roots for which the
height of the rooted tree is as small as possible.

## Background

**Trying every root is O(n²).** Computing the height from one root is a traversal, O(n); doing it for all roots
is too slow for n = 2·10⁴. The answer has structure: the best roots are the **centre** of the tree.

**Fact: a tree has one centre or two adjacent centres.** Take a longest path in the tree (a *diameter*). The
height from any root is at least half its length, and the middle node(s) of the diameter achieve that. If the
diameter has an odd number of nodes the middle is one node; if even, two.

Two linear ways to find the centre:

**1. Peel the leaves (a topological sort on an undirected tree).** A leaf is never a better root than its
neighbour (unless the tree has at most two nodes). So remove all leaves at once; the nodes that become leaves
form the next layer; repeat until one or two nodes are left. Removing a full layer shortens every longest path
by one at each end, so the middle is preserved. The bookkeeping is Kahn's algorithm (problem 207) with degrees:
a node becomes a leaf when its degree drops to 1.

The stopping rule is by count: continue while **more than two** nodes remain. Stopping when "no leaves are left"
would peel the centre away too.

**2. The middle of a diameter by two breadth-first searches.** From any node, the farthest node `a` is an end of
some diameter; from `a`, the farthest node `b` is the other end. Record parents during the second search, walk
the path from `b` back to `a`, and take its middle. The "two BFS" method for the diameter of a tree is a classic
on its own (543, 1245, 1522).

## Approaches

### 1. Remove leaves layer by layer until one or two nodes remain

**Complexity.** Each node and edge is handled once: O(n) time and space.

**Choose it when** asked this question.

<!-- code: peel_leaves -->

### 2. The middle of a longest path (two breadth-first searches)

**Complexity.** Two traversals: O(n).

**Choose it when** the diameter is wanted too, or the peeling argument is not at hand.

<!-- code: diameter_middle -->

## The general form

*Centre, diameter and radius of a tree:*

- 310 Minimum Height Trees (centre).
- 543 Diameter of Binary Tree, 1245 Tree Diameter, 1522 Diameter of N-Ary Tree (two BFS, or the postorder
  "longest two arms" of problem 124).
- 2603 Collect Coins in a Tree: peel leaves that are irrelevant, then two more layers.
- 834 Sum of Distances in Tree, 2581 Count Number of Possible Root Nodes: *rerooting* DP: an answer for every
  root in O(n) by reusing the answer of the parent.
- 207 / 210: the directed version of peeling (Kahn's algorithm).

## Edge cases

- A single node (it has no edges and is its own centre).
- Two nodes (both are centres).
- A path: one or two middle nodes, by parity.
- A star: the hub.

## Related problems

- 543 Diameter of Binary Tree, 1245 Tree Diameter, 207 Course Schedule, 834 Sum of Distances in Tree.
