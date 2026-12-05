## The task

`n` cities are connected by `n − 1` one-way roads; ignoring directions, they form a tree. Turn around as few
roads as possible so that every city can reach city 0.

## Background

**Every road must point toward city 0.** In a tree, there is exactly one route from each city to city 0. So
every road must point "toward the root". A road pointing away from city 0 has to be turned; one pointing
toward it is fine.

**Walk the tree from city 0.** Store each road in both directions, marked "points the way I walk" or not.
Walking outward from city 0, a road that points the way we walk points **away** from 0: count it.

**Related:** 1443 (tree walks), 2858, 834.

## Approaches

### 1. Walk the tree from city 0 using roads in both directions; every road we walk in its own direction points away from 0 and must be turned

**Complexity.** O(n) time and space.

<!-- code: walk_from_zero -->

## The general form

*Directed edges on a tree: walk it ignoring direction, and count the edges that face the wrong way.*

- 1466 Reorder Routes to Make All Paths Lead to the City Zero.
- 2858 Minimum Edge Reversals So Every Node Is Reachable.

## Edge cases

- All roads already point to 0.
- A chain pointing away from 0 (every road turns).

## Related problems

- 2858.
