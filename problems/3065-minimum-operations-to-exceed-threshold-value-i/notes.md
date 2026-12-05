## The task

One operation removes the smallest number. Return the fewest operations until every number is at least `k`.

## Background

**Exactly the numbers below `k` have to go**, and removing the smallest each time removes them first. Count them.

## Approaches

### 1. Each operation removes the smallest number, so exactly the numbers below k must go; count them

**Complexity.** O(n).

<!-- code: count_small -->

## The general form

*"Remove the smallest until all pass": count the ones that fail.*

- 3065 Minimum Operations to Exceed Threshold Value I.
- 3066 Minimum Operations to Exceed Threshold Value II.

## Edge cases

- All numbers already at least `k` (0).

## Related problems

- 3066.
