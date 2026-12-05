## The task

Given daily prices and a transaction fee, buy and sell one share any number of times (holding at most one
share at a time) to maximise profit. The fee is paid once per completed buy-sell transaction.

## Background

**A state machine with two states.** At the end of each day you either **hold** a share or hold **cash**
only. Track the best profit for each state:

```text
cash = max(cash,  hold + price − fee)        keep cash, or sell today
hold = max(hold,  cash − price)              keep the share, or buy today
```

Both right-hand sides use **yesterday's** values. (Using today's `cash` when computing `hold` happens to give
the same answers here, because selling and re-buying on the same day only loses the fee; keeping the previous
value is the cleaner habit.) Start with `cash = 0`, `hold = −prices[0]`; the answer is the final `cash`.

Where the fee is charged (on buying or on selling) does not matter, as long as it is charged once per
transaction.

**This is the template for the whole stock family.** Every variant is the same machine with different states
or transitions:

| Problem | Change to the machine |
|---|---|
| 121 one transaction | `hold = max(hold, −price)` (buy only from zero profit) |
| 122 unlimited transactions | this recurrence with fee = 0 |
| 714 transaction fee | subtract the fee on selling |
| 309 cooldown | buying uses the cash from two days ago |
| 123 / 188 at most k transactions | one (hold, cash) pair per transaction count |

**The greedy alternative.** Keep an *effective buy price* `buy = price + fee`: the threshold a sale must
exceed.

- A lower `price + fee` is a better entry: update `buy`.
- A price above `buy` yields profit `price − buy`: take it, and set `buy = price` (**without** the fee): if the
  price rises further, the extra gain is added as if the earlier sale had not happened: one transaction, one
  fee. If the price first drops by more than the fee, the first branch starts a genuinely new transaction.

The greedy merges or splits transactions exactly as the fee dictates; the DP is easier to trust and to adapt.

## Approaches

### 1. Two running values: best profit while holding a share and while holding none

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: hold_and_cash -->

### 2. Greedy: track an effective buy price (price + fee); sell on any gain and keep the option to sell higher for free

**Complexity.** O(n) time, O(1) space.

**Choose it when** you can explain the "provisional sale".

<!-- code: greedy_effective_buy -->

## The general form

See the stock table in [problem 309](../0309-best-time-to-buy-and-sell-stock-with-cooldown/README.md).

*DP over days with a small set of states (a state machine):* the stock problems, 198 House Robber (robbed /
not robbed yesterday), 376 Wiggle Subsequence (last move up / down), 552 Student Attendance Record, 1186.

## Edge cases

- Falling prices (no transaction).
- A rise smaller than the fee (no transaction).
- A dip smaller than the fee inside a rise (hold through it) versus a deeper dip (two transactions).
- Fee 0 (problem 122).

## Related problems

- 122 Best Time to Buy and Sell Stock II, 309 Best Time to Buy and Sell Stock with Cooldown, 123, 188.
