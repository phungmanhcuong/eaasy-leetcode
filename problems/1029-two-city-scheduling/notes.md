## The task

`2n` people must fly to two cities, **exactly `n` to each**. Person `i` costs `costs[i][0]` to fly to A and
`costs[i][1]` to B. Return the minimum total cost.

## Background

**Without the balance constraint** everyone would take the cheaper city. The constraint forces some people
onto their more expensive option; the question is who.

**Think in differences.** Start with everybody in B: cost `Σ b`. Moving person `i` to A changes the total by
`aᵢ − bᵢ`. Exactly `n` people must be moved, so move the `n` with the **smallest** `aᵢ − bᵢ` (the largest
savings, or the smallest losses):

```text
sort by (a − b);   first n → A,   last n → B
```

**Exchange argument.** If `x` goes to A and `y` to B while `a_x − b_x > a_y − b_y`, swapping the two changes
the cost by `(a_y − b_y) − (a_x − b_x) < 0`: an improvement. So an optimal assignment has no such pair, which
is exactly the sorted split.

**DP alternative.** `best[a]` = cheapest cost for the people processed so far with `a` of them in A: a
knapsack over the count, O(n²). No insight needed, and it generalises to more cities or capacities where
the greedy does not.

**Selection instead of sorting.** Only the partition into the `n` smallest differences matters: quickselect
gives O(n) on average.

**The "sort by the difference of two options" greedy** recurs in 1833-style choices, 2611 (mice and cheese:
exactly k items to the first mouse), 1383-style pairings, 630, 1665 (minimum initial energy: sort by
`minimum − actual`).

## Approaches

### 1. Send everyone to city B, then refund the n people for whom switching to A saves the most (smallest costA - costB)

**Complexity.** O(n log n) time.

**Choose it when** asked this question.

<!-- code: sort_by_difference -->

### 2. DP over people and the number sent to city A

**Complexity.** O(n²) time, O(n) space.

**Choose it when** the greedy proof is not available, or constraints are more general.

<!-- code: dp_count_to_a -->

## The general form

*Choose exactly k items for option 1 and the rest for option 2: sort by the gain of switching.*

- 1029 Two City Scheduling (k = n of 2n).
- 2611 Mice and Cheese (exactly k to the first mouse, maximise).
- 1665 Minimum Initial Energy to Finish Tasks (order by difference).
- 406, 1353 (other exchange-argument greedies).
- 416 Partition Equal Subset Sum (when only DP works).

## Edge cases

- Everyone prefers the same city (half must take the other).
- Equal costs.
- Two people.

## Related problems

- 2611 Mice and Cheese, 1665, 455 Assign Cookies.
