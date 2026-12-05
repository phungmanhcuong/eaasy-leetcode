## The task

A gang has `n` members. Crime `i` needs `group[i]` members (a member takes part in at most one crime) and
yields `profit[i]`. Count the subsets of crimes that use **at most `n`** members and yield **at least
`minProfit`**, modulo 10⁹ + 7.

## Background

**A counting knapsack with two dimensions.** Each crime is taken or not (0/1). Two quantities matter: members
used (a capacity, at most `n`) and profit gained (a threshold, at least `minProfit`).

**The obstacle: profit is unbounded.** The total profit can reach 100 · 100 = 10⁴, but the question only asks
whether it is **at least** `minProfit ≤ 100`. All profits ≥ `minProfit` are equivalent: **cap** the profit
dimension:

```text
new profit = min(minProfit, old profit + profit[i])
```

so the state `p = minProfit` means "the requirement is met". This "saturating" dimension is the key idea, and
it is the standard treatment of "at least" constraints in knapsacks (compare 2585, 1049; "at most" constraints
need no cap because larger values are simply dropped).

**Recurrence.** `ways[m][p]` = number of subsets (of the crimes processed so far) using exactly `m` members
with capped profit `p`. For each crime, update in **decreasing** `m` so that the crime is used once:

```text
ways[m + g][min(minProfit, p + pr)] += ways[m][p]
```

Start with `ways[0][0] = 1` (the empty subset); the answer sums `ways[m][minProfit]` over all `m ≤ n`.
When `minProfit = 0`, the empty scheme is counted: it uses no members and meets the requirement.

**Top-down mirror.** `count(i, members left, profit still needed)`, with the needed profit clamped at 0: the
same cap seen from the other side.

**Cost.** 100 crimes × 100 members × 100 profit = 10⁶ updates.

## Approaches

### 1. 0/1 knapsack counting subsets by (members used, profit capped at minProfit)

**Complexity.** O(G·n·minProfit) time, O(n·minProfit) space for `G` crimes.

**Choose it when** asked this question.

<!-- code: knapsack_capped_profit -->

### 2. Top-down over (crime index, members left, profit still needed)

**Complexity.** O(G·n·minProfit) time and space.

**Choose it when** deriving the state.

<!-- code: memo_over_crimes -->

## The general form

*Knapsack with several dimensions; "at least" constraints are handled by saturating the dimension.*

- 879 Profitable Schemes (members ≤ n, profit ≥ minProfit).
- 474 Ones and Zeroes (two capacities).
- 416 Partition Equal Subset Sum, 494 Target Sum (one dimension).
- 2585 Number of Ways to Earn Points, 518 Coin Change II (counting).
- 1155 Number of Dice Rolls With Target Sum.

## Edge cases

- `minProfit = 0` (the empty scheme counts).
- A crime that needs more members than the gang has.
- Crimes with zero profit (they double the count when affordable).
- Profit far above the requirement (capped).

## Related problems

- 474 Ones and Zeroes, 416 Partition Equal Subset Sum, 494 Target Sum, 518.
