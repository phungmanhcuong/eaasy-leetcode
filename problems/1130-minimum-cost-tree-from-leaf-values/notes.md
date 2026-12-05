## The task

Build a binary tree in which every node has 0 or 2 children, the leaves read left to right are the given
array, and every non-leaf node's value is the **product of the largest leaf in its left subtree and the
largest leaf in its right subtree**. Return the minimum possible sum of the non-leaf values.

## Background

**Interval DP (the direct model).** The root splits the leaves into a left part `arr[i..k]` and a right
part `arr[k+1..j]`:

```text
cost[i][j] = min over k of  cost[i][k] + cost[k+1][j] + max(arr[i..k]) · max(arr[k+1..j])
```

O(n³), fine for n ≤ 40. The same shape as 1039 (polygon triangulation) and matrix-chain multiplication.

**A greedy view: leaves are removed one at a time.** Building the tree bottom-up, each internal node
"merges" two adjacent groups and the smaller of the two maxima never matters again. Equivalently: repeatedly
pick two adjacent values `a` and `b`, pay `a · b`, and **remove the smaller**. Each leaf except the overall
maximum is removed exactly once, and when it is removed it is multiplied by a larger neighbour. To minimise
the total, every leaf should be removed by the **smallest possible larger neighbour**: its nearest greater
element to the left or to the right, whichever is smaller.

**Monotonic stack.** Keep the remaining leaves on a decreasing stack. When a new value `x` arrives and the
top is `≤ x`, the top is a local minimum between `stack[-2]` and `x`: remove it at cost
`top · min(stack[-2], x)`. At the end the stack is decreasing; combine from the right (each element is
removed by its left neighbour, its only greater neighbour).

O(n) instead of O(n³), and the same technique as 1000-style merges with a "smaller neighbour" rule, 2289,
and the classical "minimum cost to remove all but the largest" problems.

## Approaches

### 1. Decreasing stack: a leaf that is not larger than its right neighbour is removed at the cost of itself times its smaller neighbour

**Complexity.** O(n) time, O(n) space.

**Choose it when** the greedy argument can be given.

<!-- code: monotonic_stack -->

### 2. Interval DP: split the leaves into a left and a right subtree; the root costs the product of the two maxima

**Complexity.** O(n³) time, O(n²) space.

**Choose it when** deriving the solution from the statement.

<!-- code: interval_dp -->

## The general form

See the table in [problem 1000](../1000-minimum-cost-to-merge-stones/README.md): interval DP, and its
monotonic-stack shortcut when the cost depends only on neighbouring maxima.

- 1130 Minimum Cost Tree From Leaf Values.
- 1039 Minimum Score Triangulation of Polygon, 312 Burst Balloons.
- 739 / 496 Next greater element (the stack).
- 2289 Steps to Make Array Non-decreasing.

## Edge cases

- Two leaves (one product).
- Equal values.
- Monotone arrays (one chain of merges).
- A small value between two large ones (paired with the smaller of them).

## Related problems

- 1039, 312 Burst Balloons, 496 Next Greater Element I.
