## The task

Room 0 is built first; every other room `i` can only be built after its parent room `prevRoom[i]`. The rooms form
a tree. Count the orders in which all rooms can be built, modulo 10⁹ + 7.

## Background

**A neat formula.** Among all `n!` orders, look at one subtree: its root must come first among the subtree's
rooms. That is true for exactly `1 / (subtree size)` of all orders, and these conditions are independent for
different subtrees. So:

```text
ways = n! / (product of all subtree sizes)
```

(The same answer comes from multiplying "interleaving" binomials as in
[problem 1569](../1569-number-of-ways-to-reorder-array-to-get-same-bst/README.md).)

**Subtree sizes** come from processing rooms from the leaves upward (no recursion, since the tree can be a chain
of 10⁵ rooms). Division modulo a prime uses the modular inverse.

## Approaches

### 1. Valid orders are the orders of n rooms where every room comes after its parent: n! divided by the size of every subtree

**Complexity.** O(n).

<!-- code: factorial_over_sizes -->

## The general form

*Count orders where each node comes after its parent: n! / product of subtree sizes.*

- 1916 Count Ways to Build Rooms in an Ant Colony.
- 1569 Number of Ways to Reorder Array to Get Same BST.

## Edge cases

- A chain (1 way).
- A star (`(n − 1)!` ways).

## Related problems

- 1569.
