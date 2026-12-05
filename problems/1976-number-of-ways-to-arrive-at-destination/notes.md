## The task

A city has roads with travel times. Count the **shortest** routes from place 0 to place `n − 1`, modulo
10⁹ + 7.

## Background

**Dijkstra's algorithm, plus a counter.** While finding the shortest times, keep for each place how many shortest
routes reach it:

- a **shorter** route found: the count becomes the count of the place we came from;
- an **equally short** route found: add that count.

Because Dijkstra finishes places in order of distance, a place's count is complete before it is used to extend
routes further. Times can be large, so use 64-bit numbers.

## Approaches

### 1. Run Dijkstra from 0; when a shorter way to a node is found, copy the count; when an equally short way is found, add the count

**Complexity.** O(E log n).

<!-- code: dijkstra_count -->

## The general form

*Count shortest paths: Dijkstra (or BFS) carrying a counter.*

- 1976 Number of Ways to Arrive at Destination.
- 1786 Number of Restricted Paths From First to Last Node.
- 743 Network Delay Time.

## Edge cases

- Only one route.
- Large times (64 bits).

## Related problems

- 1786, 743.
