## The task

`customers[i]` is `Y` if customers come in hour `i`, `N` if not. Closing at hour `j` costs 1 for every open hour with no
customers and 1 for every closed hour with customers. Return the earliest hour with the smallest cost.

## Background

**Move the closing hour step by step.** Compared with closing at hour 0, keeping hour `i` open saves 1 if it is a `Y` and
costs 1 if it is an `N`. A running total gives every closing hour's cost (up to a constant), so just track the smallest.

## Approaches

### 1. Start with closing at hour 0 (penalty = number of Y's); moving the closing hour past a Y lowers the penalty by 1, past an N raises it by 1; keep the earliest hour with the smallest penalty

**Complexity.** O(n).

<!-- code: running_penalty -->

## The general form

See [problem 2155](../2155-all-divisions-with-the-highest-score-of-a-binary-array/README.md): score every split point
with a running count.

- 2483 Minimum Penalty for a Shop.
- 2155 All Divisions With the Highest Score of a Binary Array.

## Edge cases

- Never any customers (close at 0).
- Customers every hour (stay open to the end).

## Related problems

- 2155.
