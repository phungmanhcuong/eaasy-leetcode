## The task

Painting digit `d` (1–9) costs `cost[d − 1]`. Paint the largest possible number whose total cost is
**exactly** `target` (digits can repeat; no zeros). Return it as a string, or `"0"` if impossible.

## Background

**A bigger number has more digits first.** Any number with more digits is larger. So the first goal is the
**most digits**; only then do the digits' values matter.

**Step 1: the most digits for each budget.** This is an unbounded knapsack:

```text
most[t] = max over digits d with cost[d] ≤ t of  most[t − cost[d]] + 1
```

with `most[0] = 0` and "impossible" for budgets that cannot be spent exactly.

**Step 2: build the number from the left.** At each position, try digits from 9 down to 1 and take the
first one that still leaves a budget from which the remaining digits can be painted
(`most[t − cost[d]] == most[t] − 1`). Choosing the largest possible digit at the front makes the whole number
largest.

**Related knapsack problems:** 322 (coin change), 518, 279.

## Approaches

### 1. most[t] = most digits whose costs add up to exactly t; then build the answer from the left, choosing the largest digit that keeps the rest reachable

**Complexity.** O(9 · target) time, O(target) space.

<!-- code: most_digits_then_greedy -->

## The general form

*Largest number under a budget: first maximise the length (knapsack), then choose digits greedily from the
left.*

- 1449 Form Largest Integer With Digits That Add up to Target.
- 322 Coin Change.
- 179 Largest Number.

## Edge cases

- No exact way to spend the budget (`"0"`).
- Equal costs (pick 9).
- A cheap digit that allows many digits.

## Related problems

- 322, 179.
