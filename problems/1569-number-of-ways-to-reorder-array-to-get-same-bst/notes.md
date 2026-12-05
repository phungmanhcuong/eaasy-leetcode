## The task

Inserting the numbers of a permutation one by one into an empty binary search tree (BST) builds a certain
tree. Count the **other** orders of the same numbers that build exactly the same tree, modulo 10⁹ + 7.

## Background

**The first number is always the root.** After it, the smaller numbers go into the left subtree and the
larger ones into the right subtree. The two sides never affect each other.

**What must stay the same?** The order **within** the left side must build the same left subtree, and the
order within the right side must build the same right subtree. But the two sides can be **interleaved** in
any way.

**Counting the interleavings.** After the root there are `n − 1` positions. Choosing which of them hold the
left-side numbers gives `C(n − 1, L)` ways, where `L` is the left side's size. So

```text
ways(order) = C(n − 1, L) · ways(left order) · ways(right order)
```

and the answer is `ways − 1` (the original order does not count).

**Binomials modulo a prime.** Build Pascal's triangle up to `n` (Java), or use exact big integers (Python's
`comb`) and reduce.

**Related:** 96 (unique BSTs: counting shapes), 1916 (count ways to build rooms: the same interleaving count
on a general tree).

## Approaches

### 1. The first number is the root; the smaller numbers build the left subtree and the larger the right; their orders can be interleaved in C(n - 1, left size) ways; multiply recursively and subtract the original order

**Complexity.** O(n²) time and space.

<!-- code: interleave_subtrees -->

## The general form

*Count orders that keep each part's internal order: multiply binomial "interleaving" counts.*

- 1569 Number of Ways to Reorder Array to Get Same BST.
- 1916 Count Ways to Build Rooms in an Ant Colony.
- 96 Unique Binary Search Trees.

## Edge cases

- A sorted input (a chain: only one order, answer 0).
- One number (0).

## Related problems

- 1916, 96.
