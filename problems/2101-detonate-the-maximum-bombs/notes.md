## The task

Each bomb has a position and a blast radius. A bomb that explodes sets off every bomb inside its circle, and those set
off others, and so on. You may set off one bomb. Return the most bombs that can explode.

## Background

**The arrows go one way.** A big bomb can reach a small one that cannot reach it back. So build a **directed** graph:
`i → j` when bomb `j` is inside bomb `i`'s circle (compare squared distances, using 64-bit numbers).

**Try every start.** With at most 100 bombs, a BFS from each bomb is cheap. Union-find would be wrong here, because
it treats the arrows as two-way.

## Approaches

### 1. Bomb i sets off bomb j when j is inside i's circle (not always the other way round), so draw arrows i -> j; BFS from every bomb and keep the largest number of bombs reached

**Complexity.** O(n³) in the worst case.

<!-- code: bfs_from_each -->

## The general form

*One-way influence: a directed graph, then a search from each start.*

- 2101 Detonate the Maximum Bombs.
- 547 Number of Provinces.

## Edge cases

- Coordinates whose squares do not fit in 32 bits.

## Related problems

- 547.
