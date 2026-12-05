## The task

Buy at most two different machines with a total cost strictly below `budget`. Return the largest total capacity (0 if nothing is affordable).

## Background

**One machine alone** works if its cost is below the budget.

**Two machines.** Sort by cost. For each machine, look only at earlier (cheaper or equal) machines as partners, so each pair is checked once. The
affordable partners form a block at the start of the sorted list (binary search finds its end); a prefix maximum gives the best capacity in that block.

## Approaches

### 1. Sort machines by cost; for each machine, the best partner is the highest capacity among cheaper-or-equal earlier machines whose cost keeps the total under budget (binary search plus a prefix maximum); also try machines alone

**Complexity.** O(n log n).

<!-- code: best_partner_below -->

## The general form

*Best pair under a total limit: sort, binary search the partners, prefix maximum for the best one.*

- 3814 Maximum Capacity Within Budget.
- 2054 Two Best Non-Overlapping Events.

## Edge cases

- Nothing affordable (0).

## Related problems

- 2054.
