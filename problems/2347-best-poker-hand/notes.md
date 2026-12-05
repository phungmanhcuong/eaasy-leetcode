## The task

Five cards have ranks and suits. Return the best of these hands: "Flush" (all suits equal), "Three of a Kind", "Pair",
"High Card".

## Background

**Check from best to worst** and return the first that fits. Four cards of one rank still count as "Three of a Kind".

## Approaches

### 1. Check the hands from best to worst: all suits equal (Flush), a rank three or more times, a rank twice, otherwise High Card

**Complexity.** O(1).

<!-- code: rank_checks -->

## The general form

*Classify by rules in priority order: return at the first rule that matches.*

- 2347 Best Poker Hand.
- 1185 Day of the Week.

## Edge cases

- Four of a kind.

## Related problems

- 1185.
