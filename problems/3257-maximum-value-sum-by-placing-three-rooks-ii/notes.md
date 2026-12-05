## The task

Same as [problem 3256](../3256-maximum-value-sum-by-placing-three-rooks-i/README.md), on a board up to 500 × 500.

## Background

**The same filtering works.** Keeping only the 3 best cells per row and per column leaves at most 1500 candidates, and the short search looks
at only a handful of them. Sorting each row is the main cost.

## Approaches

### 1. Same as 3256: keep the 3 best cells of each row, then the 3 best of each column, sort, and search the first few candidates

**Complexity.** O(m · n · log(m · n)).

<!-- code: top_candidates -->

## The general form

See [problem 3256](../3256-maximum-value-sum-by-placing-three-rooks-i/README.md).

- 3257 Maximum Value Sum by Placing Three Rooks II.
- 3256 Maximum Value Sum by Placing Three Rooks I.

## Edge cases

- A 3 × 3 board (the rooks form a permutation).

## Related problems

- 3256.
