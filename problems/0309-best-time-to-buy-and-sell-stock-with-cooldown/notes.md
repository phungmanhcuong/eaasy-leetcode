## The task

`prices[i]` is the price of a stock on day `i`. Buy and sell as often as you like, holding at most one share,
with one rule: after a sale you must wait **one day** (a cooldown) before buying again. Return the maximum
profit.

## Background

Problem 122 (unlimited trades) had a greedy answer: collect every rise. The cooldown breaks it: selling today
blocks tomorrow's purchase, so two neighbouring rises may conflict (`[1, 4, 2, 7]`: selling at 4 forbids buying
at 2; the best is one trade 1 → 7). A choice that affects later options needs dynamic programming, and the stock
problems are best written as a **state machine** (problem 121's table).

**Three states.** At the end of each day you are in exactly one situation:

```text
            buy                     sell
   rest ───────────▶ hold ───────────────▶ sold
    ▲  ▲              │ ▲                    │
    │  └── wait ──────┘ └── keep holding     │
    └──────────── one day passes ────────────┘
```

- `hold`: a share is in hand;
- `sold`: a share was sold **today** (so tomorrow buying is not allowed);
- `rest`: no share, and free to buy.

The transitions, using yesterday's values on the right:

```text
hold = max(hold, rest − price)       keep, or buy today (possible only from rest)
sold = hold + price                  sell today
rest = max(rest, sold)               stay free, or come out of the cooldown
```

The cooldown is nothing but the fact that the only arrow into `hold` comes from `rest`, and `sold` reaches
`rest` one day later. **A rule about "what you may do next" becomes a state**; adding states until the
transitions need no memory of the past is the general recipe.

The answer is the best of `sold` and `rest` on the last day (ending with a share in hand is never better).

**The order of updates.** All three new values must be computed from the **old** ones. Unlike problems 123 and
188, mixing in same-day values here would allow buying on the day of a sale, which the cooldown forbids.

## Approaches

### 1. Three states per day: holding, just sold, resting

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: three_states -->

### 2. DP by day: skip the day, or buy here and try every selling day

`best[i]` = best profit from day `i` on, free to buy. Either nothing happens on day `i`, or a share is bought on
day `i` and sold on some later day `j`, after which trading resumes on day `j + 2`.

**Complexity.** O(n²) time (n ≤ 5000: 12.5 million steps), O(n) space.

**Choose it when** deriving the solution: the "+ 2" makes the cooldown explicit. Introducing the `hold` state is
what removes the inner loop (it carries the best "bought earlier" balance along, the running-best optimisation
of problem 188).

<!-- code: dp_take_or_skip -->

## The general form

See the state-machine table in [problem 121](../0121-best-time-to-buy-and-sell-stock/README.md). Rules that turn
into states:

- a cooldown (309) → a "just sold" state;
- a transaction fee (714) → a constant subtracted on one arrow;
- at most k transactions (123, 188) → k copies of the buy/sell pair;
- 198 House Robber is the same machine with "cannot act on adjacent days".

## Edge cases

- Fewer than two days; prices that never rise.
- Two rises separated by a single day (the cooldown makes them conflict).
- A long steady rise (one trade, no cooldown effect).

## Related problems

- 122 Best Time to Buy and Sell Stock II, 714 Best Time to Buy and Sell Stock with Transaction Fee, 188, 198
  House Robber.
