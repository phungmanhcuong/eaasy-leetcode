## The task

Find the longest subsequence where the gaps between neighbours (`|a − b|`) never grow: each gap is at most the one before it.

## Background

**Small values.** Numbers are between 1 and 300, so there are only 300 possible end values and gaps from 0 to 299.

**State.** `best[v][d]` is the longest subsequence ending in value `v` whose last gap is at least `d`. A single number has no gap yet, so it
counts for every `d`.

**Adding a number `x`.** For every earlier value `v`, the new gap is `d = |x − v|`. The previous gap must be at least `d`, so the new length is
`best[v][d] + 1`. Then store these lengths for `x` as a suffix maximum over `d`.

## Approaches

### 1. Values are at most 300; best[v][d] = longest subsequence ending in value v whose last gap is at least d; for a new number x, extend from every earlier value v with gap |x - v|, then store the results as a suffix maximum over d

**Complexity.** O(n · V) with `V = 300`.

<!-- code: value_and_gap -->

## The general form

*Subsequence DP with a rule between neighbours: when values are small, use (last value, last step) as the state.*

- 3409 Longest Subsequence With Decreasing Adjacent Difference.
- 1027 Longest Arithmetic Subsequence.

## Edge cases

- All numbers equal (every gap is 0).

## Related problems

- 1027.
