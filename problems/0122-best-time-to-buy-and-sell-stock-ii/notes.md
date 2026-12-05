## The task

`prices[i]` is the price of a stock on day `i`. You may buy and sell as often as you like, holding at most one
share at a time (selling and buying again on the same day is allowed). Return the maximum total profit.

## Background

**Greedy by decomposition.** Any trade "buy on day `i`, sell on day `j`" earns the sum of the daily changes in
between (see problem 121). With unlimited trades, each daily change can be taken or left **independently**: hold
the share over the days when the price rises and be out of the market when it falls. So the optimum is simply

```text
profit = Σ max(prices[i] − prices[i−1], 0)
```

No plan can beat this, since no day's contribution can exceed `max(change, 0)`; and this plan achieves it. A
greedy algorithm with a two-line proof: bound every solution from above, then show the greedy one meets the
bound.

Seen on a chart, it buys at every valley and sells at every peak; summing day-by-day rises gives the same total
as valley-to-peak trades without having to find the valleys and peaks.

**The general tool: a state machine.** The greedy shortcut dies as soon as trades are limited, cost a fee or
need a cooldown. What survives is the DP with two states per day:

```text
cash = best profit with no share in hand      cash' = max(cash, hold + price)     sell
hold = best profit with one share in hand     hold' = max(hold, cash − price)     buy
```

All the stock problems (121, 122, 123, 188, 309, 714) are this machine with more states or an extra term.

## Approaches

### 1. Greedy: add every day-to-day rise

**Complexity.** Time O(n), space O(1).

**Choose it when** asked this question.

<!-- code: sum_of_rises -->

### 2. Two states: holding a share or not

**Complexity.** Time O(n), space O(1).

**Choose it when** preparing for the variants: add `− fee` to the sale for 714, a third state for 309, an index
for the number of trades for 123 / 188.

<!-- code: hold_cash_states -->

## The general form

See the state-machine table in [problem 121](../0121-best-time-to-buy-and-sell-stock/README.md).

## Edge cases

- Prices that only fall or stay flat: 0.
- A single day.
- A plateau inside a rise (no trade is lost by ignoring zero changes).

## Related problems

- 121, 123, 188, 309, 714 (the stock family), 55 Jump Game (another greedy with an invariant).
