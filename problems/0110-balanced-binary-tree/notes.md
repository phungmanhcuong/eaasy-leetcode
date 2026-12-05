## The task

Decide whether a binary tree is height-balanced: at **every** node, the heights of the left and right subtrees
differ by at most one.

## Background

**Two pieces of information per subtree.** To decide about a node one needs the *heights* of its subtrees; to
decide about the whole tree one needs *whether every subtree is balanced*. A recursive function returns one
value, and the question is how to carry both.

**The direct translation is wasteful.** "A tree is balanced if its two heights are close and both subtrees are
balanced" calls `height` at every node, and each call walks the whole subtree. On a chain that is 1 + 2 + … + n
= O(n²) node visits: the heights are recomputed again and again.

**Compute once, bottom-up.** Let one function return the height **and** signal imbalance. Since a height is never
negative, −1 is free to mean "this subtree is not balanced". Every node is then visited once, and as soon as −1
appears it travels straight up without further work.

This "return value plus flag" device was announced in problem 104's table (110, 543, 124): the value *returned*
to the parent (a height) is not the value *asked for* (a yes/no). Alternatives to a sentinel are a pair
`(height, balanced)`, an exception, or a field that records the verdict.

**Do not confuse** height-balanced with *complete* or *perfect* trees, or with "leaf depths differ by at most
one". `[1, 2, 2, 3, 3, null, null, 4, 4]` has all its leaves within depths 2–4… and the definition here is about
subtree heights at each node, which that tree violates at the root (3 against 1).

## Approaches

### 1. One pass: height, or a marker for "not balanced"

**Complexity.** O(n) time, O(h) stack.

**Choose it when** asked this question.

<!-- code: bottom_up -->

### 2. Check each node with a separate height computation

**Complexity.** O(n log n) when the tree is balanced (each level costs O(n)), O(n²) for a chain.

**Choose it when** explaining the definition; then name the repeated work and move to approach 1. That step,
from "recompute below every node" to "return what the parent needs", is the lesson.

<!-- code: top_down -->

## The general form

*A property that must hold at every node and depends on a quantity computed from the subtrees:* return the
quantity, track the property on the side.

| Problem | Returned to the parent | Tracked on the side |
|---|---|---|
| 110 Balanced Binary Tree | height | any imbalance |
| 543 Diameter of Binary Tree | height | best `left + right` |
| 124 Binary Tree Maximum Path Sum | best downward path | best path through any node |
| 687 Longest Univalue Path | longest equal-value arm | best two arms joined |
| 1373 Maximum Sum BST | (is BST, min, max, sum) | best sum |
| 98 Validate BST (bottom-up form) | (min, max) | validity |

## Edge cases

- The empty tree is balanced.
- A tree whose root looks balanced while a deeper node is not.
- Chains of three nodes.

## Related problems

- 104 Maximum Depth of Binary Tree, 543 Diameter of Binary Tree, 108 Convert Sorted Array to BST,
  1382 Balance a Binary Search Tree.
