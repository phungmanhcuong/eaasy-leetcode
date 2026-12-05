## The task

You may make at most `k` trades. A trade is either normal (buy, then sell on a later day) or short (sell first, then buy back on a later day).
Trades may not overlap, and a new trade cannot start on the day the previous one ends. Return the most money you can make.

## Background

**Three states each day.** Holding nothing, holding a bought share, or owing a share you sold short. Also track how many trades are finished.

**Moves between states.**

- From "nothing": buy (pay the price) or sell short (get the price).
- From "holding": sell (get the price), and the trade is done.
- From "owing": buy back (pay the price), and the trade is done.

Each day's new values are built from the day before, so a trade cannot close and a new one open on the same day.

## Approaches

### 1. Day by day, keep the best money for each number of finished trades in three states: holding nothing, holding a bought share, or owing a sold-short share; closing a trade moves to the next count

**Complexity.** O(n · k).

<!-- code: free_long_short -->

## The general form

*Stock trading rules: a small state machine per day, plus a counter of finished trades.*

- 3573 Best Time to Buy and Sell Stock V.
- 188 Best Time to Buy and Sell Stock IV.

## Edge cases

- Prices that only go down (short trades help).
- One day (0).

## Related problems

- 188.
