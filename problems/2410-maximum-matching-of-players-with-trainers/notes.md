## The task

A player can be matched with a trainer whose capacity is at least the player's ability. Each takes part in at most one
match. Return the most matches.

## Background

**Weakest first.** Sort both. Give the weakest player the weakest trainer that is strong enough; stronger trainers are
saved for stronger players. A trainer too weak for this player is too weak for every later one too.

## Approaches

### 1. Sort players and trainers; give each player, weakest first, the weakest trainer that can still train them

**Complexity.** O(n log n + m log m).

<!-- code: greedy_match -->

## The general form

See [problem 455](../0455-assign-cookies/README.md): match items to big-enough partners: sort both, two pointers.

- 2410 Maximum Matching of Players With Trainers.
- 455 Assign Cookies.

## Edge cases

- More players than trainers.

## Related problems

- 455.
