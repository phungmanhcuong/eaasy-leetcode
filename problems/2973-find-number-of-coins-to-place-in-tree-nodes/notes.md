## The task

Every node of a tree has a cost (which may be negative). For each node, look at its subtree:

- fewer than 3 nodes: place 1 coin;
- otherwise: place the largest product of 3 different costs in the subtree, or 0 if that product is negative.

## Background

**Only the extremes matter.** The largest product of 3 numbers is either the 3 largest numbers, or the 2 smallest (two negatives
make a positive) times the largest.

**So each subtree passes up just 5 numbers:** its 2 smallest and 3 largest costs, and its size. A node merges its children's lists
with its own cost, sorts the small list, and trims it back to 5.

## Approaches

### 1. The best product of 3 values uses the 3 largest, or the 2 smallest (most negative) times the largest; so each subtree only needs to pass up its 3 largest and 2 smallest costs, plus its size

**Complexity.** O(n) (each list has at most 5 numbers per child).

<!-- code: top_and_bottom -->

## The general form

*Best product of 3 in every subtree: keep only the top 3 and bottom 2 values per subtree.*

- 2973 Find Number of Coins to Place in Tree Nodes.
- 628 Maximum Product of Three Numbers.

## Edge cases

- All products negative (0 coins).

## Related problems

- 628.
