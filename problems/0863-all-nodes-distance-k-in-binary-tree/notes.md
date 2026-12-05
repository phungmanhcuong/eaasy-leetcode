## The task

Given a binary tree, a `target` node in it and an integer `k`, return the values of all nodes at distance
exactly `k` from the target (in any order).

## Background

**Distance in a tree ignores the parent/child direction.** A node `k` steps away may be below the target,
above it, or in a different branch reached by going up and then down. A binary tree only stores downward
links, so the upward direction has to be supplied.

**Approach 1: make it a graph.** One traversal records each node's **parent** in a map. Now every node has up
to three neighbours (left, right, parent), and the task is the plain graph question "all nodes at BFS
distance `k` from a source": run `k` rounds of BFS from the target with a visited set (without it the search
would walk back and forth along the same edge).

**Approach 2: one DFS, no parent map.** Let `locate(node)` return the distance from `node` down to the target,
or −1 if the target is not in its subtree.

- At the target itself: collect the nodes `k` levels **below** it; return 0.
- At an ancestor that learns the target is `d + 1` edges away on one side:
  - if `d + 1 == k`, the ancestor itself is an answer;
  - otherwise the remaining `k − (d + 1)` steps continue **into the other subtree**: collect the nodes at
    depth `k − d − 2` below the other child (one step is spent on the edge to that child).

Each node is visited a constant number of times: O(n) time and only the recursion stack as extra memory.

**Tree as undirected graph** is the idea to keep: it also underlies 2385 (time for an infection to spread
from a node), 1245 (tree diameter with two BFS), 834 and "closest leaf" (742).

**Identity, not value.** The target is given as a node: compare references (`==` on objects in Java, `is` in
Python). The tests pass the target by its value, which the adapter resolves to the node.

## Approaches

### 1. Record every node's parent, then run a BFS from the target over children and parent

**Complexity.** O(n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: parent_map_bfs -->

### 2. One DFS that returns the distance to the target and collects nodes on the way back up

**Complexity.** O(n) time, O(h) space.

**Choose it when** extra maps are to be avoided.

<!-- code: dfs_distance_from_target -->

## The general form

*Questions about distance from an arbitrary node of a binary tree: add parent links (or return distances
upward).*

- 863 All Nodes Distance K in Binary Tree.
- 2385 Amount of Time for Binary Tree to Be Infected (farthest node from a start).
- 742 Closest Leaf in a Binary Tree.
- 1123 / 865 Lowest Common Ancestor of Deepest Leaves.
- 236 Lowest Common Ancestor (the "where is the target" return value).

## Edge cases

- `k = 0` (the target itself).
- The target is the root, or a leaf (all answers lie upwards).
- `k` larger than any distance (empty).
- Answers in the sibling subtree, reached through an ancestor.

## Related problems

- 2385, 742 Closest Leaf in a Binary Tree, 236 Lowest Common Ancestor of a Binary Tree, 865.
