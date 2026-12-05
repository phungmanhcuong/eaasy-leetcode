## The task

Keep each number that is strictly bigger than everything on its left, or strictly bigger than everything on its right. Return them in order.

## Background

**Largest so far from each side.** A pass from the right gives the largest number after each index; a running maximum gives the largest before it.
An empty side counts as 0, so the first and last numbers always qualify.

## Approaches

### 1. Compute the largest number before each index and after each index; keep a number if it beats everything on its left or everything on its right

**Complexity.** O(n).

<!-- code: beats_one_side -->

## The general form

*"Bigger than everything on one side": prefix and suffix maximums.*

- 3912 Valid Elements in an Array.
- 1299 Replace Elements with Greatest Element on Right Side.

## Edge cases

- All numbers equal (only the first and last).
- One number.

## Related problems

- 1299.
