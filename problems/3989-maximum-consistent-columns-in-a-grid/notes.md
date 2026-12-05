## The task

Remove some columns (keeping at least one, in order). In every row, neighbouring kept columns must differ by at most `limit`. Return the most columns
you can keep.

## Background

**Only neighbours matter.** The rule only compares kept columns that end up next to each other. So this is a longest chain: column `a` can come right
before column `b` if every row's values in `a` and `b` are within `limit`.

**DP.** `best[b]` = most columns in a good choice that ends with column `b` = 1 + the best `best[a]` over earlier columns `a` that fit with `b`.

## Approaches

### 1. Two columns can sit next to each other when every row differs by at most limit between them; best[b] = 1 + the best best[a] over earlier columns a that fit with b, and the answer is the largest best[b]

**Complexity.** O(n² · m).

<!-- code: longest_chain -->

## The general form

*Longest chain where only neighbours must be compatible: an O(n²) DP like the longest increasing subsequence.*

- 3989 Maximum Consistent Columns in a Grid.
- 300 Longest Increasing Subsequence.

## Edge cases

- No two columns fit (1).

## Related problems

- 300, 1048.
