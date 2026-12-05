## The task

The *network rank* of two cities is the number of roads touching either of them (a road between the two
counts once). Return the largest network rank over all pairs of cities.

## Background

**Count each city's roads (its degree).** For a pair `(a, b)`, the rank is `degree(a) + degree(b)`, minus 1
if a road joins `a` and `b` directly (that road was counted in both degrees).

With at most 100 cities, simply try every pair: about 5,000 pairs.

## Approaches

### 1. Count each city's roads; for every pair the rank is degree(a) + degree(b), minus 1 if a road joins them (it would be counted twice)

**Complexity.** O(n² + roads).

<!-- code: pair_degrees -->

## The general form

*Count edges touching a pair of nodes: add degrees, subtract the shared edge.*

- 1615 Maximal Network Rank.
- 1761 Minimum Degree of a Connected Trio in a Graph.

## Edge cases

- No roads (0).
- The two best cities joined by a road.

## Related problems

- 1761.
