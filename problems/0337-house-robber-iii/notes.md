## The task

Houses form a binary tree. Robbing two directly linked houses (a parent and its child) triggers the alarm.
Return the largest total that can be robbed.

## Background

Problem 198 (houses in a row) on a **tree**: choose a set of nodes with no two adjacent and with maximum total
value (a maximum-weight independent set, hard on general graphs and easy on trees).

**A tempting wrong idea:** add up alternate levels and take the better. It fails because the best choice may
skip two levels in a row in one place (`4 → 1 → 2 → 3` as a chain: take 4 and 3).

**Tree DP: two answers per node.** A single number per subtree ("the best total here") is not enough for the
parent: it also has to know **whether the subtree's root was used**. So each node reports two values:

```text
robbed(node)  = node.val + skipped(left) + skipped(right)
skipped(node) = max(robbed(left), skipped(left)) + max(robbed(right), skipped(right))
```

- If the node is robbed, both children must be skipped.
- If it is skipped, each child subtree is independent and takes whichever of its two options is better (skipping
  a node does **not** force robbing its children).

A postorder traversal computes the pair for the children first and combines them in O(1). The answer is the
better of the root's two values.

**The principle.** In a tree DP the value returned by a subtree must carry exactly the information the parent
needs. Here that is one bit (root used or not), so the "DP table" is a pair. Problem 124 returned "best path
that can be extended upwards"; problem 968 (cameras) needs three states.

**The first formulation one writes** recurses on grandchildren: `best(node) = max(val + best(grandchildren),
best(children))`. Without a memo it recomputes subtrees exponentially (each node is reached from its parent and
its grandparent, like naive Fibonacci); with a memo keyed by node it is O(n). The pair version needs no memo
because every node is visited once.

## Approaches

### 1. Postorder returning two values per node: best with the node robbed, best with it skipped

**Complexity.** O(n) time, O(h) recursion stack.

**Choose it when** asked this question.

<!-- code: rob_skip_pair -->

### 2. Recursion over 'rob this node and its grandchildren, or its children', with a memo

**Complexity.** O(n) time and O(n) space for the memo.

**Choose it when** deriving the solution; then explain why returning a pair removes the memo.

<!-- code: memo_grandchildren -->

## The general form

See the "postorder returns one thing, a global tracks another" table in
[problem 124](../0124-binary-tree-maximum-path-sum/README.md). Tree DPs whose state is a small tuple:

| Problem | What a subtree reports |
|---|---|
| 337 House Robber III | (best with root used, best with root unused) |
| 968 Binary Tree Cameras | three states: covered with camera / covered without / not covered |
| 979 Distribute Coins in Binary Tree | surplus or deficit of coins |
| 1372 Longest ZigZag Path | (longest ending with a left step, with a right step) |
| 2646 Minimize the Total Price of the Trips | (halved, not halved) on a general tree |

## Edge cases

- A single node.
- A chain (the linear House Robber).
- Children that together beat a large parent, and the reverse.
- The best set skipping two consecutive levels.

## Related problems

- 198 House Robber, 213 House Robber II, 968 Binary Tree Cameras, 124 Binary Tree Maximum Path Sum.
