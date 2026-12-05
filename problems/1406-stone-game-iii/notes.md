## The task

Stones with values (possibly negative) are in a row. Alice and Bob take turns, Alice first; on a turn a player
takes the next 1, 2 or 3 stones. Each plays as well as possible. Who ends with the higher total: `"Alice"`,
`"Bob"`, or `"Tie"`?

## Background

**Track the score difference.** Let `best[i]` be the largest possible value of
"(score of the player about to move) − (score of the other player)" when the remaining stones start at `i`.

If the mover takes `k` stones worth `took`, the opponent then moves with value `best[i + k]`, so:

```text
best[i] = max over k = 1, 2, 3 of  took(k) − best[i + k]
```

Fill from the end. Alice wins if `best[0] > 0`, Bob if `< 0`, otherwise a tie.

**Why the difference works.** It folds both players into one number: whatever is good for the mover is
equally bad for the other.

**Related stone games:** 1140 (stone game II), 877, 486, 1510.

## Approaches

### 1. best[i] = largest (my score - opponent's score) from stone i on: take 1, 2 or 3 stones, then the opponent plays best[i + k]

**Complexity.** O(n) time, O(n) space (O(1) with three variables).

<!-- code: suffix_difference -->

## The general form

See [problem 1140](../1140-stone-game-ii/README.md): game DP with "my score minus yours".

- 1406 Stone Game III.
- 1140 Stone Game II.
- 486 Predict the Winner.

## Edge cases

- One stone (positive or negative).
- All zeros (tie).
- Negative stones that are better left to the opponent.

## Related problems

- 1140, 486.
