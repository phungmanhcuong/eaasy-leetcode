## The task

Two groups of points: `m` in the first, `n` in the second (`m ≥ n`, at most 12 each). `cost[i][j]` is the
price of linking point `i` of group 1 with point `j` of group 2. Every point in both groups must have at
least one link. Return the smallest total price.

## Background

**Two kinds of links are enough.**

- Every group-1 point needs at least one link. Give each exactly **one** link in the main search.
- Some group-2 points may still have no link. Each of them then takes its own **cheapest** link. (A
  group-1 point with several links only needs the extra ones to reach such points, and the cheapest link of
  that point is never more expensive.)

**Bitmask DP over group 2.** Go through the group-1 points one by one. The state is the set of group-2
points already covered (a bitmask, at most 2¹² = 4,096 values). For point `i`, try each link `i → j`. At the
end, for each mask, add the cheapest links of the uncovered group-2 points and take the minimum.

**Size.** 12 · 12 · 4,096 ≈ 590,000 steps.

**Related bitmask DPs:** 1434, 1879, 1494.

## Approaches

### 1. Give each point of group 1 one edge, tracking which points of group 2 are covered (bitmask); at the end connect every uncovered group-2 point by its cheapest edge

**Complexity.** O(m · n · 2ⁿ) time, O(2ⁿ) space.

<!-- code: mask_dp_then_leftovers -->

## The general form

*Cover both sides of a small bipartite graph: bitmask over one side, cheapest edges for the leftovers.*

- 1595 Minimum Cost to Connect Two Groups of Points.
- 1434 Number of Ways to Wear Different Hats to Each Other.
- 1879 Minimum XOR Sum of Two Arrays.

## Edge cases

- A single point in each group.
- One group-1 point that is the cheapest partner of everything.

## Related problems

- 1434, 1879.
