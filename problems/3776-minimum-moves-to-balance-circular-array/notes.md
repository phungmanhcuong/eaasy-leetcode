## The task

A circular array has at most one negative number. One move shifts one unit from a spot to a neighbouring spot. Return the fewest moves to make every
number at least 0, or −1 if impossible.

## Background

**Only the negative spot needs help.** Everything else is already fine, and moving a unit `d` steps costs `d` moves. So fill the negative spot from the
closest spots first: distance 1 on both sides, then distance 2, and so on. If the total is negative, it cannot work.

## Approaches

### 1. At most one spot is negative; it must receive what it lacks, and a unit from distance d costs d moves; take units from the spots at distance 1 on both sides, then distance 2, and so on around the circle

**Complexity.** O(n).

<!-- code: nearest_donors -->

## The general form

*Fill one hole from the cheapest sources first: nearest first.*

- 3776 Minimum Moves to Balance Circular Array.
- 2141 Maximum Running Time of N Computers.

## Edge cases

- Nothing negative (0).
- A negative total (−1).

## Related problems

- 2141.
