## The task

`prices[i]` is the price of a stock on day `i`. Make **at most two** trades (buy then sell, twice), never holding
more than one share. Return the maximum profit.

## Background

With one trade the answer was a running minimum (121); with unlimited trades a greedy sum (122). "At most two"
sits between them and needs real dynamic programming. Two formulations, each a general technique.

**1. A state machine.** At any moment you are in one of four stages:

```text
        buy            sell            buy            sell
start ------> buy1 ------> sell1 ------> buy2 ------> sell2
```

Keep, for each stage, the best balance achievable so far having reached it. Each day every stage may be improved
from the stage before it:

```text
buy1  = max(buy1,  −price)
sell1 = max(sell1, buy1 + price)
buy2  = max(buy2,  sell1 − price)
sell2 = max(sell2, buy2 + price)
```

Updating the four in this order on the same day means a stage may use the value its predecessor got *today*.
That only allows a buy and a sale on the same day, a trade with profit 0, so it changes nothing. `sell2 ≥ sell1 ≥
0` always holds, so "at most two" is covered by returning `sell2`.

**2. Split the timeline.** Two non-overlapping trades are separated by some day `i`: one trade inside days
`0 … i`, the other inside days `i … n − 1`. Compute `before[i]` (best single trade ending by day `i`, problem
121 scanning left to right) and `after[i]` (best single trade starting on day `i` or later, the mirror scan from
the right), and take the best `before[i] + after[i]`. This is the "best to the left + best to the right" pattern
of problem 42.

## Approaches

### 1. Four running states: buy1, sell1, buy2, sell2

**Complexity.** Time O(n), space O(1).

**Choose it when** asked this question; it generalises at once to `k` trades (two arrays of length `k`, problem
188).

<!-- code: four_states -->

### 2. Best single trade before each day + best after it

**Complexity.** Time O(n), space O(n).

**Choose it when** you see the problem as "two instances of 121"; it does not extend to three or more trades.

<!-- code: left_right_split -->

## The general form

See the state-machine table in [problem 121](../0121-best-time-to-buy-and-sell-stock/README.md). With `k` trades
allowed the states are `buy[1..k]` and `sell[1..k]` with the same four-line update in a loop. When `k ≥ n/2` the
limit never binds and the greedy of problem 122 applies.

## Edge cases

- Prices that only fall: 0.
- One long rise: one trade is better than two (the second stage simply repeats the first).
- More than two separate rises: choose the best pair.
- A single day.

## Related problems

- 121, 122, 188, 309, 714 (the stock family), 42 Trapping Rain Water (left + right decomposition).
