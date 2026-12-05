## The task

Levels are possible (1) or impossible (0). Clearing a level gives +1 point, failing gives −1. Alice plays the first levels, Bob the rest;
each must play at least one. Return the fewest levels Alice must play to score more than Bob, or −1.

## Background

**Running score.** Turn each level into +1 or −1. Bob's score is the total minus Alice's. Move the split point from left to right and stop
at the first point where Alice is ahead.

## Approaches

### 1. Score each level +1 or -1; walk the split point and compare Alice's running score with the rest of the total

**Complexity.** O(n).

<!-- code: running_score -->

## The general form

*Best split point: running total on the left, total minus that on the right.*

- 3096 Minimum Levels to Gain More Points.
- 2270 Number of Ways to Split Array.

## Edge cases

- Alice can never win (−1).

## Related problems

- 2270.
