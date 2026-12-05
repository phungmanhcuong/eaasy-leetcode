## The task

Employees form a tree with the CEO (employee 1) at the top. Each employee may buy their stock once at `present[i]` and sell it at `future[i]`. If an
employee's direct boss bought, the employee pays only half (rounded down). Spend at most `budget`. Return the largest total profit.

## Background

**What an employee needs to know.** Only whether their direct boss bought (that decides the price).

**Tree knapsack.** For each employee and each "boss bought / did not buy" state, compute the best profit of their whole team for every budget
from 0 to `budget`. Children are independent, so their tables are merged like a knapsack: try every way to split the budget.

- If the employee does not buy, the children see "boss did not buy".
- If they buy (paying full or half price), the children see "boss bought".

## Approaches

### 1. For each employee and each 'did the boss buy' state, compute the best profit for every budget in their team; children's tables are merged like a knapsack; buying gives the children the discount

**Complexity.** O(n · B²) for budget `B`.

<!-- code: tree_knapsack -->

## The general form

*Budgeted choices on a tree: one knapsack table per node, merged child by child, with a flag for what the parent chose.*

- 3562 Maximum Profit from Trading Stocks with Discounts.
- 337 House Robber III.

## Edge cases

- Buying at a loss (never chosen).
- Not enough budget for anyone (0).

## Related problems

- 337.
