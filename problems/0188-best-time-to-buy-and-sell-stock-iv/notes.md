## The task

`prices[i]` is the price of a stock on day `i`. Make **at most k** transactions (a purchase followed by a sale),
holding at most one share at a time. Return the maximum profit.

## Background

The general member of the stock family (see the table in
[problem 121](../0121-best-time-to-buy-and-sell-stock/README.md)). Problem 123 solved k = 2 with four running
values; here the same machine has `2k` states.

**The state machine.**

```text
sell[0] --buy--> buy[1] --sell--> sell[1] --buy--> buy[2] --sell--> sell[2] ... --> sell[k]
```

`buy[j]` is the best balance after the j-th purchase, `sell[j]` the best profit after the j-th sale, both "so
far". Each day every state may be improved from its predecessor:

```text
buy[j]  = max(buy[j],  sell[j−1] − price)
sell[j] = max(sell[j], buy[j]   + price)
```

Using the freshly updated `sell[j−1]` and `buy[j]` on the same day only permits buying and selling on one day,
a transaction with profit 0, which changes nothing; so the order of updates inside a day does not matter.
`sell[k]` already includes solutions with fewer transactions (`sell[j] ≥ sell[j−1]`).

**The table view and its optimisation.** `profit[t][d]` = best profit with at most `t` transactions in days
`0 … d`:

```text
profit[t][d] = max( profit[t][d−1],                                   rest on day d
                    max over b < d of  profit[t−1][b] − price[b] + price[d] )   buy on b, sell on d
```

The inner maximum over the buying day `b` would make it O(n²k). But `profit[t−1][b] − price[b]` does not depend
on `d`: keep its running maximum (`bestBuy`) while `d` advances, and each cell costs O(1). **Carrying the best
value of the "left part" of a transition along the scan** is one of the most common DP optimisations; `bestBuy`
is exactly the `buy` state of the machine above.

**When k is large.** With n days at most ⌊n/2⌋ transactions can make money. If `k ≥ n/2` the limit never binds,
and the greedy sum of rises (problem 122) gives the answer in O(n).

## Approaches

### 1. 2k running states: buy[j], sell[j] for each transaction

**Complexity.** O(n·k) time, O(k) space.

**Choose it when** asked this question.

<!-- code: k_states -->

### 2. Table profit[t][day] with a running best "buy" value

**Complexity.** O(n·k) time, O(n) space (two rows).

**Choose it when** deriving the solution from the definition: write the O(n²k) recurrence, then notice the
running maximum.

<!-- code: dp_days_transactions -->

## The general form

See the stock table in problem 121. The optimisation "replace an inner maximum over earlier indices by a
running value" also drives 1014 Best Sightseeing Pair (`a[i] + i` kept, `a[j] − j` added), 1937 Maximum Number of
Points with Cost (left and right sweeps), 1031 Maximum Sum of Two Non-Overlapping Subarrays.

For very large `k` and `n`, the problem has an O(n log n) solution by "Lagrangian relaxation" (charge a fee per
transaction and binary search the fee), also known as the Aliens trick or WQS binary search.

## Edge cases

- Prices that never rise: 0.
- `k` larger than the number of profitable trades.
- `k = 1` (problem 121) and `k = 2` (problem 123) must give the same answers as those problems.
- A single day.

## Related problems

- 121, 122, 123, 309, 714 (the stock family), 1014 Best Sightseeing Pair.
