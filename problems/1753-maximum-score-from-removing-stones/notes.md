## The task

Three piles of stones. Each turn you take one stone from two **different** non-empty piles and score 1 point.
The game ends when fewer than two piles are non-empty. Return the most points.

## Background

**Two limits.**

- Each turn removes 2 stones, so you cannot score more than `total / 2`.
- Each turn uses at least one stone from outside the largest pile, so you cannot score more than
  `total − largest`.

**The smaller limit can always be reached.** Always take from the two biggest piles. If the largest pile is
bigger than the other two together, every turn uses one of the small stones, giving `total − largest`.
Otherwise the piles stay balanced and you can keep going until at most one stone is left, giving `total / 2`.

## Approaches

### 1. Each turn removes two stones, so the score is at most total / 2; and the two smaller piles together can only pair with so much, so it is also at most total - largest

**Complexity.** O(1).

<!-- code: formula -->

## The general form

*Pair items from different groups: limited by half the total and by everything outside the biggest group.*

- 1753 Maximum Score From Removing Stones.
- 1953 Maximum Number of Weeks for Which You Can Work.

## Edge cases

- One pile much bigger than the others.

## Related problems

- 1953.
