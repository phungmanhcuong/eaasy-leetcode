## The task

Cities form a tree with the capital at 0. One representative lives in each other city and must get to the capital. Each
city has a car with `seats` seats; people can switch cars along the way. Each road a car drives costs 1 litre. Return the
least fuel.

## Background

**Look at each road separately.** Everyone in the subtree below a road must cross it. Sharing cars as much as possible,
that takes `⌈size / seats⌉` cars, so that many litres. People can always gather and ride together on the way up, so this
is reachable for every road at once.

**Subtree sizes** come from one pass, children before parents.

## Approaches

### 1. Everyone in a subtree must cross the edge above it to reach the capital; they share cars, so that edge needs ceil(size / seats) litres; add this over all edges

**Complexity.** O(n).

<!-- code: cars_per_edge -->

## The general form

*Cost per tree edge from how many things must cross it: subtree sizes.*

- 2477 Minimum Fuel Cost to Report to the Capital.
- 979 Distribute Coins in Binary Tree.

## Edge cases

- No roads (0).
- Seats larger than the whole country.

## Related problems

- 979.
