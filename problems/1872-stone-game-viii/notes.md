## The task

Stones are in a row. On each turn a player (Alice first) picks `x ≥ 2`, removes the `x` leftmost stones, scores
their sum, and puts one stone with that sum back on the left. When one stone is left, the game ends. Return
Alice's score minus Bob's with perfect play.

## Background

**Every move scores a prefix sum of the original row.** The stone put back holds the sum of everything removed so
far. So removing up to original index `i` always scores `prefix[i]`, and the next player must go past `i`.

**DP from the right.** Let `best(i)` = the best "(mover's score) − (other's score)" when the mover may stop at any
index `≥ i`:

```text
best(i) = max( best(i + 1),  prefix[i] − best(i + 1) )
```

(stopping later, or stopping at `i` and letting the opponent continue). The first move must take at least 2
stones, so the answer is `best(1)`.

## Approaches

### 1. Every move scores a prefix sum of the original stones; going from the right, best = max(best, prefix[i] - best) gives the best score difference for the player to move

**Complexity.** O(n).

<!-- code: suffix_best -->

## The general form

See [problem 1406](../1406-stone-game-iii/README.md): game DP on "my score minus yours".

- 1872 Stone Game VIII.
- 1406 Stone Game III.
- 1690 Stone Game VII.

## Edge cases

- Two stones (Alice must take both).
- All negative stones.

## Related problems

- 1406, 1690.
