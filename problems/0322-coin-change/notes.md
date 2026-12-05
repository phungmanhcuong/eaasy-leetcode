## The task

Given coin denominations (an unlimited supply of each) and an amount, return the **fewest coins** that add up
to exactly the amount, or −1 if it cannot be done.

## Background

**Greedy fails.** "Always take the largest coin that fits" works for well-designed currencies and fails in
general: with coins {1, 3, 4} and amount 6, greedy gives 4 + 1 + 1 (three coins); the best is 3 + 3. Whenever a
locally best choice can block a better combination, examine all choices: dynamic programming.

**The DP: think about the last coin.** Let `fewest[a]` be the fewest coins for amount `a`. Whatever the best
combination is, it has a last coin `c`, and the rest is a best combination for `a − c`:

```text
fewest[0] = 0
fewest[a] = 1 + min( fewest[a − c]  for each coin c ≤ a )
```

This is the **unbounded knapsack** (each item may be used any number of times) with "minimise the count" as the
objective. Problem 279 (perfect squares) is the same DP with the squares as coins.

**Unreachable amounts.** Initialise with a value larger than any real answer. `amount + 1` is convenient: the
answer never exceeds `amount` (all coins ≥ 1), and adding 1 to it cannot overflow, which `Integer.MAX_VALUE`
would.

**Loop order.** For a *minimum count* both orders work: amounts outside and coins inside, or coins outside and
amounts inside (increasing, so that a coin can be reused). The order matters in the sibling problem 518 (count
the *combinations*), where coins must be the outer loop to avoid counting permutations.

**As a shortest path.** Amounts are nodes; adding a coin is an edge of length 1. The fewest coins is the
shortest path from 0 to the amount: breadth-first search, visiting each amount once. Same bound, and it stops as
soon as the target is reached.

**Complexity note.** O(amount × coins) is *pseudo-polynomial*: it depends on the numeric value of the amount
(up to 10⁴ here), not on the size of the input. No algorithm polynomial in the input size is known for the
general problem.

## Approaches

### 1. DP over amounts: fewest coins for every amount up to the target

**Complexity.** O(amount × coins) time, O(amount) space.

**Choose it when** asked this question.

<!-- code: dp_bottom_up -->

### 2. Breadth-first search over amounts: each level is one more coin

**Complexity.** O(amount × coins) in the worst case; stops at the first level that reaches the target.

**Choose it when** you want to show the shortest-path view, or the answer is expected to be small.

<!-- code: bfs -->

## The general form

*Knapsack family: reach a total with given items.*

| Problem | Items reusable? | Objective |
|---|---|---|
| 322 Coin Change | yes | fewest items |
| 279 Perfect Squares | yes | fewest items (items = squares) |
| 518 Coin Change II | yes | number of combinations (coins in the outer loop) |
| 377 Combination Sum IV | yes | number of ordered sequences (amounts in the outer loop) |
| 416 Partition Equal Subset Sum, 494 Target Sum | no (0/1) | reachable? / count (amounts iterated downwards) |
| 983 Minimum Cost For Tickets, 2466 | yes | DP over a position with a few step sizes |

## Edge cases

- Amount 0 (zero coins, not −1).
- No combination exists.
- A coin larger than the amount (and near the 32-bit limit: do not add it to anything).
- Coins given in any order.

## Related problems

- 518 Coin Change II, 279 Perfect Squares, 377 Combination Sum IV, 983 Minimum Cost For Tickets.
