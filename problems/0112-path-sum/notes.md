## The task

Decide whether a binary tree has a path from the root to a **leaf** whose values add up to a given target.

## Background

**Top-down information as a parameter.** A path is known from the top: the sum so far is information that flows
from the root to the leaves. In a recursion, such information travels as an **argument**. Passing "what is still
needed" (`target − value`) instead of "what was collected" keeps a single number and makes the leaf test
`rest == 0`. This is the counterpart of problems 104 and 110, where information flowed upwards as return values.

**The path must end at a leaf.** Three mistakes come from ignoring that word:

- returning true when the remaining sum reaches 0 at an inner node (`[1, 2]`, target 1);
- treating a missing child as the end of a path: with `if node is None: return rest == 0`, the tree `[1, 2]` and
  target 1 gives true through the missing right child of the root;
- answering true for an empty tree with target 0. There is no path at all.

So the base cases are: *no node → false*; *leaf → compare*; otherwise *either child*.

**No pruning by size.** Values can be negative, so a sum that has overshot the target can come back. Stopping a
branch because "the sum is already too large" is wrong here; it would be valid only with non-negative values.

## Approaches

### 1. Recursion: subtract the node's value on the way down

**Complexity.** O(n) time, O(h) stack; `or` stops at the first path found.

**Choose it when** asked this question.

<!-- code: recursive -->

### 2. Loop with a stack of (node, remaining sum)

The parameter of the recursion is stored next to each node on an explicit stack.

**Complexity.** O(n) time, O(h) space.

**Choose it when** recursion depth is a concern, or as the template for the other root-to-leaf problems: the pair
`(node, state carried from the root)` is all a depth-first walk needs.

<!-- code: iterative -->

## The general form

*Questions about root-to-leaf paths:* carry the path's state down, decide at the leaves.

| Problem | State carried down | At a leaf |
|---|---|---|
| 112 Path Sum | remaining sum | is it 0? |
| 113 Path Sum II | remaining sum + the path | record the path |
| 129 Sum Root to Leaf Numbers | the number so far | add it |
| 257 Binary Tree Paths | the path | format it |
| 1022 Sum of Root To Leaf Binary Numbers | the bits so far | add |
| 437 Path Sum III | prefix sums in a hash map | (paths may start and end anywhere) |

## Edge cases

- Empty tree: false for every target, including 0.
- The sum is reached at a node that is not a leaf.
- Negative values and negative targets.
- A single node.

## Related problems

- 113 Path Sum II, 437 Path Sum III, 129 Sum Root to Leaf Numbers, 257 Binary Tree Paths.
