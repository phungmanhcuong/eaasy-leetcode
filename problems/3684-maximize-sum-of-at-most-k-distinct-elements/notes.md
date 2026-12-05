## The task

Pick at most `k` numbers with different values to make the sum as large as possible. Return them from largest to smallest. All numbers are positive.

## Background

**Positive numbers only add.** So take as many as allowed, the largest different values.

## Approaches

### 1. All numbers are positive, so more is better: take the different values, sort them from large to small, and keep the first k

**Complexity.** O(n log n).

<!-- code: top_k_distinct -->

## The general form

*Top `k` different values: a set, sorted.*

- 3684 Maximize Sum of At Most K Distinct Elements.
- 414 Third Maximum Number.

## Edge cases

- Fewer than `k` different values.

## Related problems

- 414.
