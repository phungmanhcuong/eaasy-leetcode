## The task

Pick two numbers from the array that share no set bit (`a & b = 0`). Return the largest product, or 0 if no such pair exists.

## Background

**Best partner for `x`.** A partner may only use bits that `x` does not use, the mask `~x`. So we need, for every mask, the largest number whose bits
all lie inside it.

**Sum-over-subsets DP.** Start with each number at its own mask. Then for each bit, let every mask with that bit take the best of the mask without it.
After all bits, `best[mask]` covers every number inside the mask. (A number never pairs with itself unless it is 0, whose product is 0 anyway.)

## Approaches

### 1. For every bit mask, find the largest number in nums whose bits all lie inside the mask (sum-over-subsets DP); then each number x pairs best with the largest number inside the bits x does not use

**Complexity.** O(n + B · 2^B) for `B` bits (about 20).

<!-- code: best_submask -->

## The general form

*"Best item whose bits fit inside a mask", for every mask: sum-over-subsets (SOS) DP.*

- 3670 Maximum Product of Two Integers With No Common Bits.
- 318 Maximum Product of Word Lengths.

## Edge cases

- No pair without shared bits (0).

## Related problems

- 318.
