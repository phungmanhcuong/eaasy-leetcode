## The task

One operation picks `i` from 0 to 60 and subtracts `2ⁱ + num2` from `num1`. Return the fewest operations to reach exactly
0, or −1.

## Background

**Fix the number of operations `k`.** After `k` operations we subtracted `k · num2` plus `k` powers of two. So we need
`left = num1 − k · num2` to be a sum of exactly `k` powers of two.

**When is that possible?**

- At least: the number of 1 bits of `left` (one power per bit).
- At most: `left` itself (all powers equal to 1).

Any count in between works, because a power `2ⁱ` can be split into two `2ⁱ⁻¹`. So `k` works when
`bits(left) ≤ k ≤ left`. Trying `k` up to 60 is enough.

## Approaches

### 1. With k operations, num1 - k * num2 must be a sum of exactly k powers of two; that works when its number of 1 bits is at most k and it is at least k; try k = 1..60

**Complexity.** O(60).

<!-- code: try_k -->

## The general form

*"Sum of exactly k powers of two": the 1-bit count is the minimum, the number itself the maximum.*

- 2749 Minimum Operations to Make the Integer Zero.
- 1558 Minimum Numbers of Function Calls to Make Target Array.

## Edge cases

- `num2` larger than `num1` (−1).
- Negative `num2` (more operations make `left` bigger).

## Related problems

- 1558.
