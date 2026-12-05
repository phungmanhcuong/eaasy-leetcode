## The task

Add up every number whose value appears a multiple of `k` times (all its copies count).

## Background

**Count, then add `value × count`** for the values whose count is divisible by `k`.

## Approaches

### 1. Count each value; add up value times count for the values whose count is divisible by k

**Complexity.** O(n).

<!-- code: count_then_sum -->

## The general form

*Filter by count: count first.*

- 3712 Sum of Elements With Frequency Divisible by K.
- 1748 Sum of Unique Elements.

## Edge cases

- No value qualifies (0).

## Related problems

- 1748.
