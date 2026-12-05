## The task

Return 1, −1 or 0: the sign of the product of all numbers.

## Background

**Never compute the product** (it overflows). Only the sign matters: any zero makes it 0; otherwise it is negative
exactly when the count of negative numbers is odd.

## Approaches

### 1. A zero makes the product 0; otherwise the sign is negative exactly when there is an odd number of negative numbers

**Complexity.** O(n).

<!-- code: sign_only -->

## The general form

*Signs of products: count negatives, check for zero.*

- 1822 Sign of the Product of an Array.
- 152 Maximum Product Subarray.

## Edge cases

- A zero anywhere.

## Related problems

- 152.
