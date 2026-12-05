## The task

Count the triples `i < j < k` where the three pairwise differences are within the limits `a`, `b` and `c`.

## Background

**The array has at most 100 numbers**, so checking all triples (about 160,000) is fast. Skipping a pair
`(i, j)` early when it already breaks the first limit saves a little more.

## Approaches

### 1. Check every triple i < j < k against the three distance limits

**Complexity.** O(n³).

<!-- code: all_triples -->

## The general form

*Small inputs: check every combination directly.*

- 1534 Count Good Triplets.
- 1395 Count Number of Teams.

## Edge cases

- All limits 0 (only equal numbers).

## Related problems

- 1395.
