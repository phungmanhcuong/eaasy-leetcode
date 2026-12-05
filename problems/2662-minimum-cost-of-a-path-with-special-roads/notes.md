## The task

Moving from `(x1, y1)` to `(x2, y2)` normally costs `|x1 − x2| + |y1 − y2|`. Special roads take you from one point to
another for a fixed cost (one way). Return the cheapest way from `start` to `target`.

## Background

**Only a few points matter.** Between special roads you just walk straight (Manhattan distance). So the only interesting
stops are the start and the ends of the special roads.

**Dijkstra over road ends.** From any stop, you can walk to the target, or walk to some road's start and take that road to
its end. There are at most 200 roads, so trying every road from every stop is cheap.

## Approaches

### 1. Only the start and the ends of special roads matter as stops; from any stop you can walk to the target, or walk to a road's start and take the road; run Dijkstra over these stops

**Complexity.** O(r² log r).

<!-- code: key_point_dijkstra -->

## The general form

*Shortest paths in open space with a few shortcuts: Dijkstra over the shortcut endpoints only.*

- 2662 Minimum Cost of a Path With Special Roads.
- 743 Network Delay Time.

## Edge cases

- A special road that is worse than walking.

## Related problems

- 743.
