## The task

A shop is a grid: 0 is a wall, 1 is an empty cell, and a bigger number is an item with that price. From the start
cell, return the `k` best-ranked items with a price in the given range. Rank: shorter walking distance first, then lower
price, then smaller row, then smaller column.

## Background

**BFS gives walking distances.** Walls block the way.

**Then sort by the four rules in order.** Collect every item in the price range with its distance, sort, and keep the
first `k`. (A BFS that stops after enough distance levels is faster, but sorting everything is simpler and fast
enough.)

## Approaches

### 1. BFS from the start to get each cell's distance; collect the items whose price is in range; sort them by distance, then price, then row, then column; return the first k

**Complexity.** O(m · n · log(m · n)).

<!-- code: bfs_and_sort -->

## The general form

*"Nearest k, with tie-breakers": BFS for distances, then sort by a tuple of rules.*

- 2146 K Highest Ranked Items Within a Price Range.
- 1091 Shortest Path in Binary Matrix.

## Edge cases

- The start cell itself is an item.
- Fewer than `k` items reachable.

## Related problems

- 1091.
