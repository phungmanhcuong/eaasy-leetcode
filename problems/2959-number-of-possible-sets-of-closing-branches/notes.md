## The task

A company has `n` branches (at most 10) joined by roads. It may close some branches; roads to closed branches cannot be used.
Count the sets of closed branches such that every two remaining branches are at most `maxDistance` apart. Closing all branches
counts too.

## Background

**Try every choice.** With at most 10 branches there are at most 1024 sets. For each set of kept branches:

- keep only roads between kept branches (the shortest one if there are several),
- run Floyd-Warshall to get all shortest distances,
- check every pair.

## Approaches

### 1. There are at most 10 branches, so try every set of branches to keep; run Floyd-Warshall on the roads between kept branches and check that every pair is close enough

**Complexity.** O(2ⁿ · (n³ + E)).

<!-- code: subset_floyd -->

## The general form

*Few nodes, choose which to keep: try every subset, run an all-pairs shortest path on each.*

- 2959 Number of Possible Sets of Closing Branches.
- 1334 Find the City With the Smallest Number of Neighbors at a Threshold Distance.

## Edge cases

- One branch (2 sets: keep it or close it).

## Related problems

- 1334.
