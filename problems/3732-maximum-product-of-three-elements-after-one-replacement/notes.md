## The task

Replace exactly one number with any value from −10⁵ to 10⁵. Then pick three numbers (different positions) and return the largest possible product.

## Background

**The replaced number is the third factor.** It can be `10⁵` or `−10⁵`, whichever makes the product positive. So the best product is `10⁵` times the
largest absolute product of two other numbers: the two largest absolute values.

## Approaches

### 1. The replaced number can be 100000 or -100000, so the product is 100000 times the product of the other two (with the sign chosen to make it positive); pick the two numbers with the largest absolute values

**Complexity.** O(n).

<!-- code: two_biggest_magnitudes -->

## The general form

*One free value in a product: it takes the extreme with the right sign; the rest is "largest absolute product".*

- 3732 Maximum Product of Three Elements After One Replacement.
- 628 Maximum Product of Three Numbers.

## Edge cases

- Zeros (the answer can be 0).

## Related problems

- 628.
