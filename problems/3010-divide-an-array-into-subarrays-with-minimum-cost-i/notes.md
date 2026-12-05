## The task

Cut the array into 3 pieces. A piece costs its first number. Return the smallest total cost.

## Background

**The first piece always starts at index 0**, so `nums[0]` is always paid. The other two pieces can start at any two later indexes, so pick
the two smallest numbers after index 0.

## Approaches

### 1. The first piece always costs nums[0]; the other two pieces can start anywhere, so pick the two smallest numbers after it

**Complexity.** O(n).

<!-- code: two_smallest_rest -->

## The general form

*Pieces that cost their first number: you are choosing the start positions.*

- 3010 Divide an Array Into Subarrays With Minimum Cost I.
- 3013 Divide an Array Into Subarrays With Minimum Cost II.

## Edge cases

- Exactly 3 numbers.

## Related problems

- 3013.
