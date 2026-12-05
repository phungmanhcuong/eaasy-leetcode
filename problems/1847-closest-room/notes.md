## The task

Rooms have an id and a size. For each query `(preferred, minSize)`, return the id of a room with size at least
`minSize` whose id is closest to `preferred` (the smaller id on ties), or −1.

## Background

**Answer the queries from the biggest `minSize` down.** Then the set of big-enough rooms only grows: sort the
rooms by size (largest first) and add each room's id to a sorted set when its size reaches the current query's
minimum. (The same "offline" trick as
[problem 1697](../1697-checking-existence-of-edge-length-limited-paths/README.md).)

**The closest id** is one of the two neighbours of `preferred` in the sorted set: the largest id at or below it,
and the smallest id at or above it.

## Approaches

### 1. Sort rooms by size and queries by minimum size, both from largest; add room ids that are big enough to a sorted set; the answer is the closest id in the set

**Complexity.** O((n + q) log n) in Java; the Python list insert is O(n) per room.

<!-- code: offline_sorted_ids -->

## The general form

*Queries with a threshold and a "closest" lookup: process queries by threshold, keep a sorted set.*

- 1847 Closest Room.
- 1697 Checking Existence of Edge Length Limited Paths.
- 1707 Maximum XOR With an Element From Array.

## Edge cases

- No room big enough (−1).
- Two rooms equally close (the smaller id).

## Related problems

- 1697, 1707.
