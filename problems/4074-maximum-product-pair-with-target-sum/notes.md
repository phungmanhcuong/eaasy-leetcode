## The task

Find positions `i`, `j` with `nums[i] + nums[j] = target` and `nums[i] > nums[j]` whose product is largest. Return any such pair, or `[-1, -1]`.

## Background

**Small input.** With at most 100 numbers, try every pair. Several pairs can share the best product, and any of them is accepted, so the tests check the
pair's sum, order and product.

## Approaches

### 1. With at most 100 numbers, try every pair with the right sum and the first number bigger, and keep the one with the largest product

**Complexity.** O(n²).

<!-- code: check_pairs -->

## The general form

*Best pair under a rule, small input: try all pairs.*

- 4074 Maximum Product Pair With Target Sum.
- 1 Two Sum.

## Edge cases

- Equal numbers (not allowed: the first must be bigger).
- Negative products.

## Related problems

- 1.
