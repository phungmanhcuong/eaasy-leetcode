## The task

For each cap `x` from 1 to `n`, replace every number by `min(number, x)`. Is there a subsequence whose sum is exactly `k`? Return the answers for all
`x`.

## Background

**Split by the cap.** Numbers below `x` keep their value; the `c` numbers at or above `x` all become `x`. So the question is: can some of the small
numbers plus `j` copies of `x` (with `0 ≤ j ≤ c`) add up to `k`?

**Grow the small part.** As `x` increases, numbers stop being capped one at a time (in sorted order). Keep a subset-sum bitset of the uncapped numbers,
adding each number once. Then check `k − j · x` for every allowed `j`.

## Approaches

### 1. Sort the numbers; for a cap x, numbers below x stay as they are and the c numbers at or above x all become x; keep a subset-sum bitset of the numbers below x (adding them as x grows), and check whether k - j * x is reachable for some j from 0 to c

**Complexity.** O(n · k / 64 + k log n).

<!-- code: small_ones_plus_copies_of_x -->

## The general form

*Subset sums under a changing cap: a growing bitset for the uncapped items, plus "j copies of the cap" for the rest.*

- 3685 Subsequence Sum After Capping Elements.
- 416 Partition Equal Subset Sum.

## Edge cases

- `k` larger than the total (always false).

## Related problems

- 416.
