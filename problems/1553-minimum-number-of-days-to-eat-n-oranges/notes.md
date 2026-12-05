## The task

There are `n` oranges. Each day you eat either 1 orange, or half of them (if the count is divisible by 2), or
two thirds of them (if divisible by 3). Return the fewest days to eat them all. (`n` can be 2 · 10⁹.)

## Background

**A table of all counts up to `n` is too big.** But eating one orange at a time is only useful to reach a
count divisible by 2 or 3, so that a big step can follow.

- To halve: first eat `n mod 2` single oranges, then halve: `n mod 2 + 1` days, leaving `n / 2`.
- To take two thirds: first eat `n mod 3` single oranges, then do it: `n mod 3 + 1` days, leaving `n / 3`.

```text
days(n) = 1 + min( n mod 2 + days(n / 2),  n mod 3 + days(n / 3) )
```

**Only a few counts ever appear.** Every count reached is `n` divided by some `2^a · 3^b` (rounded down), so
there are only about `log₂ n · log₃ n` ≈ 600 of them. A memo makes it instant.

**Why never eat more single oranges than that?** Eating 2 singles and then halving can be replaced by halving
first and then eating 1 single: fewer days.

## Approaches

### 1. Eat single oranges only to reach a multiple of 2 or 3, then divide: days(n) = 1 + min(n % 2 + days(n / 2), n % 3 + days(n / 3))

**Complexity.** O(log² n) time and space.

<!-- code: memo_divide -->

## The general form

*Huge numbers with "divide" moves: only the values n / (2^a · 3^b) are reachable; memoise on them.*

- 1553 Minimum Number of Days to Eat N Oranges.
- 991 Broken Calculator.
- 397 Integer Replacement.

## Edge cases

- `n = 1`.
- Very large `n`.

## Related problems

- 991, 397.
