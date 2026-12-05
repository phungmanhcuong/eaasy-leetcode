## The task

Given binary strings and two limits `m` and `n`, return the size of the largest subset of the strings that
contains **at most `m` zeros and at most `n` ones** in total.

## Background

**A knapsack with two capacities.** Each string is an item with two "weights" (its number of zeros and its
number of ones) and value 1; the knapsack has a zero-capacity `m` and a one-capacity `n`. Each item is taken or
not: the 0/1 knapsack of problem 416, with a **two-dimensional** capacity instead of one.

**The DP.** `best[z][o]` = the most strings that can be chosen using at most `z` zeros and `o` ones. For each
string with `(zeros, ones)`:

```text
best[z][o] = max( best[z][o],  best[z − zeros][o − ones] + 1 )
```

**Both loops run downwards**, for the reason explained in problem 416: the table is updated in place, and
iterating from high capacities to low ones guarantees that `best[z − zeros][o − ones]` is still the value from
*before* this string was considered, so the string is counted at most once. (The explicit three-dimensional
table indexed by "first i strings" makes this obvious and costs a factor of `len(strs)` in memory; the rolling
version is its compression.)

**"At most", not "exactly".** With every cell initialised to 0 the table means "at most this much capacity
used", so the answer is simply `best[m][n]`.

**Greedy does not work.** Taking the shortest strings first, or those with the fewest zeros, fails because the
two resources trade off against each other; only the DP weighs both.

Complexity: O(L) to count characters plus O(k·m·n) for `k` strings: 600 × 100 × 100 = 6 million updates.

## Approaches

### 1. 0/1 knapsack with two capacities: zeros and ones

**Complexity.** O(k·m·n) time, O(m·n) space.

<!-- code: knapsack_2d -->

## The general form

See the knapsack tables in problems 322 and 416. Knapsacks with more than one constraint:

- 474 Ones and Zeroes (two capacities, count items).
- 879 Profitable Schemes (members ≤ n, profit ≥ p: one capacity is a threshold, capped in the state).
- 1049 Last Stone Weight II, 494 Target Sum (one capacity).
- 2742 Painting the Walls (cost against time covered).
- 956 Tallest Billboard (state = difference between two piles).

## Edge cases

- A string that exceeds a limit on its own.
- Limits large enough for everything.
- Duplicate strings (each is a separate item).
- Short strings beating fewer long ones.

## Related problems

- 416 Partition Equal Subset Sum, 494 Target Sum, 879 Profitable Schemes, 322 Coin Change.
