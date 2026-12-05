## The task

Return the largest sum of a strictly increasing run of consecutive numbers.

## Background

**Keep the current run's sum.** If the next number is bigger, add it; otherwise start a new run with it. Track
the best sum.

## Approaches

### 1. Keep the sum of the current increasing run; restart it when a number is not bigger than the one before; track the best

**Complexity.** O(n) time, O(1) space.

<!-- code: reset_on_drop -->

## The general form

*Best run with a rule: a running value that resets when the rule breaks.*

- 1800 Maximum Ascending Subarray Sum.
- 674 Longest Continuous Increasing Subsequence.

## Edge cases

- Equal neighbours (they end a run).
- Strictly decreasing (the largest single number).

## Related problems

- 674.
