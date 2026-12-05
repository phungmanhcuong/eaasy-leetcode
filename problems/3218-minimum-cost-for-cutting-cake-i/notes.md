## The task

A cake of `m × n` must be cut along every horizontal and vertical line. Each line has a price, paid once for **each piece** the cut goes
through. Return the cheapest total.

## Background

**Cuts get more expensive over time.** A horizontal cut goes through every column of pieces made so far; every vertical cut made earlier
adds one more column. So a cut's price is multiplied by how many cuts of the other kind came before it.

**Expensive cuts first.** Make the most expensive cut while it is multiplied by the smallest number. Always take the most expensive cut left
of either kind.

## Approaches

### 1. A cut is paid once for every piece it crosses, and pieces only multiply; so make the most expensive cuts first, while they cross the fewest pieces

**Complexity.** O(m log m + n log n).

<!-- code: expensive_cuts_first -->

## The general form

*Costs that get multiplied by how late you act: do the most expensive things first.*

- 3218 Minimum Cost for Cutting Cake I.
- 3219 Minimum Cost for Cutting Cake II.

## Edge cases

- A 1 × 1 cake (no cuts, 0).

## Related problems

- 3219.
