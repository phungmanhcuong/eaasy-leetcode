## The task

A full binary tree is a boolean expression: leaves are 0 (false) or 1 (true); inner nodes are 2 (OR) or 3 (AND). Return
its value.

## Background

**Evaluate children first,** then combine them with the node's operator.

## Approaches

### 1. A leaf is its own value (0 or 1); an inner node is the OR (2) or the AND (3) of its two children's results

**Complexity.** O(n).

<!-- code: evaluate -->

## The general form

*Expression trees: evaluate bottom-up.*

- 2331 Evaluate Boolean Binary Tree.
- 1106 Parsing A Boolean Expression.

## Edge cases

- A single leaf.

## Related problems

- 1106.
