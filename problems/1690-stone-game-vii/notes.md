## The task

Stones are in a row. Alice and Bob take turns (Alice first) removing the leftmost or the rightmost stone; the
player scores the sum of the stones **still left**. Alice wants the biggest lead, Bob the smallest. Return
Alice's score minus Bob's score.

## Background

**Track the score difference for whoever moves.** Let `best[i][j]` be the largest "(my score) − (your score)"
the player to move can get on stones `i … j`.

- Remove stone `i`: score `sum(i+1 … j)`, then the opponent faces `i+1 … j`.
- Remove stone `j`: score `sum(i … j−1)`, then the opponent faces `i … j−1`.

```text
best[i][j] = max( sum(i+1..j) − best[i+1][j],  sum(i..j−1) − best[i][j−1] )
```

Prefix sums give each sum in O(1). Fill shorter rows of stones first.

**Both players' goals fit this.** Alice maximises the difference; Bob wants to minimise it, which is the same
as maximising his own difference. So one table works for both.

See [problem 1406](../1406-stone-game-iii/README.md) for the same "my score minus yours" idea.

## Approaches

### 1. best[i][j] = largest (my score - opponent's score) on stones i..j: remove the left stone (score = sum of i+1..j) or the right one (sum of i..j-1), minus the opponent's best on what is left

**Complexity.** O(n²) time and space.

<!-- code: interval_difference -->

## The general form

See [problem 1406](../1406-stone-game-iii/README.md): two-player games scored by "my score minus yours".

- 1690 Stone Game VII.
- 877 Stone Game.
- 486 Predict the Winner.

## Edge cases

- Two stones.

## Related problems

- 877, 486.
