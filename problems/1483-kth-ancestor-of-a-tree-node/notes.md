## The task

A tree is given by each node's parent (the root has −1). Answer many questions: "what is the `k`-th ancestor
of this node?" (the node `k` steps up), or −1 if there is none.

## Background

**Walking up one step at a time is too slow** for a long chain and many questions.

**Binary lifting: remember jumps of 1, 2, 4, 8, … steps.** For every node, store the ancestor 2^j steps above
it, for each `j`. These are built from each other: a jump of 2^j is two jumps of 2^(j−1).

**Answering a question.** Write `k` in binary, for example 13 = 8 + 4 + 1. Then jump 8, then 4, then 1 step.
That is at most 17 jumps for any `k` up to 5 · 10⁴. If a jump goes past the root, the answer is −1.

**The same table** also finds the lowest common ancestor of two nodes quickly (236, 2846).

## Approaches

### 1. Store each node's 2^j-th ancestor for every j; answer a query by jumping along the set bits of k

**Complexity.** O(n log n) to build, O(log n) per question.

<!-- code: binary_lifting -->

## The general form

*Many "jump k steps" questions on fixed links: precompute jumps of every power of two.*

- 1483 Kth Ancestor of a Tree Node.
- 236 Lowest Common Ancestor of a Binary Tree.
- 2836 Maximize Value of Function in a Ball Passing Game.

## Edge cases

- `k` larger than the depth (−1).
- The root itself.
- A long chain.

## Related problems

- 236, 2836.
