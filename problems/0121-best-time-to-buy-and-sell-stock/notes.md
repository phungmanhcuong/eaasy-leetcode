## The task

`prices[i]` is the price of a stock on day `i`. Buy on one day and sell on a **later** day to maximise the
profit. Return that profit, or 0 if no trade makes money.

## Background

**Fix one end of the pair.** The answer is the largest `prices[j] − prices[i]` over pairs `i < j`: O(n²) pairs.
Fix the **selling day** `j`: the best buying day for it is the cheapest day before `j`. That minimum can be
carried along the scan, so every selling day is evaluated in O(1).

This "for each right end, keep the best left end seen so far" idea is the same as problem 1 (the map of seen
values), problem 53's prefix form, and many others: an O(n²) search over pairs becomes O(n) when the best partner
of the current element can be **maintained** instead of searched.

**Order of the two updates.** The profit for today is computed with the minimum of the *earlier* days, then the
minimum is updated with today's price. (Doing it the other way round only allows "buy and sell today", profit 0,
which is harmless here, but in variants with a cooldown or a fee the order matters.)

**The same problem as maximum subarray.** The profit of buying on day `i` and selling on day `j` is the sum of
the daily changes between them:

```text
prices[j] − prices[i] = (p[i+1] − p[i]) + (p[i+2] − p[i+1]) + … + (p[j] − p[j−1])
```

So the best single trade is the maximum-sum contiguous run of the **difference array**: Kadane's algorithm
(problem 53). Turning a question about endpoints into one about a subarray of differences (and back, with prefix
sums) is a standard change of view.

## Approaches

### 1. One pass: cheapest price so far

**Complexity.** Time O(n), space O(1).

**Choose it when** asked this question.

<!-- code: running_min -->

### 2. Maximum subarray of the daily changes

**Complexity.** Time O(n), space O(1).

**Choose it when** you want the link to Kadane, which is the door to the harder stock problems written as state
machines.

<!-- code: kadane_on_differences -->

## The general form

*The stock family as a state machine:* on each day you are in a state (holding or not, how many trades used,
cooling down) and move between states by buying, selling or waiting.

| Problem | Constraint | States |
|---|---|---|
| 121 | one trade | cheapest so far / best profit |
| 122 | any number of trades | holding / not holding |
| 123 | two trades | 4 states (buy1, sell1, buy2, sell2) |
| 188 | k trades | 2k states |
| 309 | cooldown after a sale | holding / sold yesterday / free |
| 714 | fee per trade | holding / not holding, fee on the sale |

## Edge cases

- Prices that only fall: 0.
- A single day.
- The global maximum before the global minimum.
- The best trade not involving the global minimum or maximum.

## Related problems

- 122, 123, 188, 309, 714 (the stock family), 53 Maximum Subarray.
