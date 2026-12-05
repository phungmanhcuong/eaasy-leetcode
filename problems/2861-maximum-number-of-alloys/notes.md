## The task

There are `n` metals and `k` machines. Machine `j` needs `composition[j][i]` units of metal `i` for one alloy. You have some
metal in stock and can buy more at `cost[i]` per unit, with a total budget. All alloys must be made by the **same** machine.
Return the most alloys you can make.

## Background

**Try each machine.** For one machine, making more alloys always costs at least as much. So binary search the largest count
whose cost fits the budget.

**Cost of making `c` alloys:** for each metal, buy whatever the stock does not cover:
`max(0, c · need[i] − stock[i]) · cost[i]`.

## Approaches

### 1. All alloys must come from one machine; for each machine, binary search the largest count whose missing metal costs at most the budget

**Complexity.** O(k · n · log(budget + stock)).

<!-- code: search_each_machine -->

## The general form

*"The most you can make within a budget", when more always costs more: binary search the count.*

- 2861 Maximum Number of Alloys.
- 875 Koko Eating Bananas.

## Edge cases

- Nothing affordable (0).
- A lot of stock and no budget.

## Related problems

- 875.
