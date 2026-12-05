## The task

Each hour you drink A or B and get that hour's energy. Switching from one drink to the other costs one hour with no energy. Return the most
energy over all hours.

## Background

**Two running totals.** Keep the best total if the last hour was A, and if it was B.

- Drinking A now: either you drank A last hour, or you drank B two hours ago and spent last hour switching.
- The same for B.

## Approaches

### 1. best_A[i] = most energy if you drink A at hour i; you came from A at hour i - 1, or from B at hour i - 2 (hour i - 1 was spent switching); same for B

**Complexity.** O(n).

<!-- code: two_drinks -->

## The general form

*Switching costs a turn: DP with one state per option, looking two steps back for a switch.*

- 3259 Maximum Energy Boost From Two Drinks.
- 198 House Robber.

## Edge cases

- Never switching is best.

## Related problems

- 198.
