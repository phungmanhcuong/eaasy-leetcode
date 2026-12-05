## The task

Remove edges from a connected graph so that it splits into at most `k` connected groups. A group's cost is its heaviest remaining edge (0 if it has
none). Make the most expensive group as cheap as possible and return that cost.

## Background

**Keep only light edges.** If the answer is `W`, keep exactly the edges of weight at most `W`; we need that to leave at most `k` groups.

**Kruskal finds the smallest such `W`.** Add edges from the lightest up, joining groups. The moment there are at most `k` groups, the last edge used
is the answer.

## Approaches

### 1. Join groups with the cheapest edges first (Kruskal); stop as soon as there are at most k groups; the last edge used is the answer, since every component then uses only edges at most that heavy

**Complexity.** O(E log E).

<!-- code: join_cheapest -->

## The general form

*"Split into at most k groups and minimise the largest edge inside": Kruskal, stopped at k groups.*

- 3613 Minimize Maximum Component Cost.
- 1584 Min Cost to Connect All Points.

## Edge cases

- `k ≥ n` (no edge needed: 0).

## Related problems

- 1584.
