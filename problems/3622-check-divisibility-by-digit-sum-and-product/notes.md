## The task

Is `n` divisible by (sum of its digits + product of its digits)?

## Background

**Compute both and check.** The sum is at least 1, so there is no division by zero.

## Approaches

### 1. Add up the digits and multiply them, then check whether n is divisible by their sum

**Complexity.** O(digits).

<!-- code: sum_plus_product -->

## The general form

*Digit properties: take the digits one by one with `% 10` and `/ 10`.*

- 3622 Check Divisibility by Digit Sum and Product.
- 1281 Subtract the Product and Sum of Digits of an Integer.

## Edge cases

- A 0 digit (the product is 0).

## Related problems

- 1281.
