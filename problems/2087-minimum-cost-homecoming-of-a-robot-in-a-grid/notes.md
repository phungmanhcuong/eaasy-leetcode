## The task

A robot moves on a grid. Moving into row `r` costs `rowCosts[r]`; moving into column `c` costs `colCosts[c]`. Costs are
not negative. Return the cheapest cost from the start cell to home.

## Background

**The route does not matter.** To get home, the robot must move into every row between start and home (the home row
included, the start row not) at least once, and every such column too. Any shortest route does exactly that, and any
detour only adds more (non-negative) costs. So just add those rows' and columns' costs.

## Approaches

### 1. Any shortest route crosses each row and column between start and home exactly once, and detours only add cost; add the costs of the rows and columns entered on the way

**Complexity.** O(m + n).

<!-- code: add_crossed_lines -->

## The general form

*Look for costs that every path must pay; then no search is needed.*

- 2087 Minimum Cost Homecoming of a Robot in a Grid.
- 64 Minimum Path Sum.

## Edge cases

- Already home (0).
- Moving up or left.

## Related problems

- 64.
