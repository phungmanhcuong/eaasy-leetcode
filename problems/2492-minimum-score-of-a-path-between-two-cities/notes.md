## The task

The *score* of a path is the smallest road weight on it. A path from city 1 to city `n` may repeat cities and roads.
Return the smallest possible score (cities 1 and `n` are connected).

## Background

**Repeats make it easy.** Since roads can be reused, a path can go from city 1 to any road in its connected part, cross it,
come back, and still end at city `n`. So the answer is the smallest road weight anywhere in city 1's connected part.

## Approaches

### 1. A path may repeat roads, so it can visit any road in the part of the map that city 1 belongs to (city n is in it too); the answer is the smallest road weight in that part

**Complexity.** O(n + E).

<!-- code: component_min_edge -->

## The general form

*Read the rules for what a path may do: with repeats allowed, a path can reach the whole connected part.*

- 2492 Minimum Score of a Path Between Two Cities.
- 1971 Find if Path Exists in Graph.

## Edge cases

- A smaller road in a different part of the map (does not count).

## Related problems

- 1971.
