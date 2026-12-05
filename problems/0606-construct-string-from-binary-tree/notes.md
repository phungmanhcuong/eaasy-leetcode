## The task

Write a binary tree as a string in preorder: a node's value, followed by each child subtree in parentheses.
Omit every pair of empty parentheses that is not needed to reconstruct the tree.

## Background

**Preorder with brackets.** The format is `value(left)(right)`. The interesting part is **which empty brackets
may be dropped** without losing information:

| The node has | Written as | Why |
|---|---|---|
| no children | `v` | nothing to show |
| only a left child | `v(left)` | a single group is understood as the left child |
| only a right child | `v()(right)` | the empty group **must stay**: without it the right child would be read as a left child |
| both | `v(left)(right)` | |

So the rule is asymmetric: an empty **right** group is dropped, an empty **left** group is kept whenever a
right child follows. This is the one case that solutions get wrong.

**Build with one shared buffer.** Returning strings from the recursive calls and concatenating them copies every
character once per level of the tree: O(n·h), quadratic on a chain. Appending to a single string builder (or a
list of parts joined at the end) keeps the whole conversion at O(n).

**Iteratively,** the closing bracket must be written *after* the whole subtree, so each node is seen twice: the
first time it is opened (value written, children pushed), the second time it is closed. A "visited" marker
distinguishes the two visits: the standard device for iterative postorder actions (problems 145, 590).

**The inverse problem** (536, Construct Binary Tree from String) parses this format with a stack or recursive
descent, and it is exactly the kept `()` that makes the parse unambiguous.

## Approaches

### 1. Preorder recursion appending to one string builder

**Complexity.** O(n) time; O(h) recursion besides the output.

**Choose it when** asked this question.

<!-- code: recursive_builder -->

### 2. Explicit stack with a visited set to know when to close a bracket

**Complexity.** O(n) time and space.

**Choose it when** recursion is to be avoided.

<!-- code: iterative_stack -->

## The general form

*Turn a tree into text and back:*

- 606 Construct String from Binary Tree, 536 Construct Binary Tree from String.
- 297 Serialize and Deserialize Binary Tree, 449 (markers or bounds make the text self-delimiting).
- 331 Verify Preorder Serialization of a Binary Tree.
- 652 Find Duplicate Subtrees (such strings as keys for identical subtrees).
- 655 Print Binary Tree (a 2-D layout instead of a string).

## Edge cases

- A single node (no brackets).
- A right child without a left child (`()` is required).
- A left child without a right child (no trailing `()`).
- Negative values.

## Related problems

- 536 Construct Binary Tree from String, 297 Serialize and Deserialize Binary Tree, 652, 144.
