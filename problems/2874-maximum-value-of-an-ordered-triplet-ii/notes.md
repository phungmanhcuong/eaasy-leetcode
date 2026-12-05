## The task

Same as [problem 2873](../2873-maximum-value-of-an-ordered-triplet-i/README.md), but with up to 10⁵ numbers: return the largest
`(nums[i] − nums[j]) · nums[k]` over `i < j < k`, or 0.

## Background

**One pass, three roles.** All numbers are positive, so for a fixed `k` we want the biggest `nums[i] − nums[j]` before it.
Walk once and let each number play all three roles, in this order:

1. As `nums[k]`: multiply it by the best difference so far.
2. As `nums[j]`: the best difference may become (largest number so far) − it.
3. As `nums[i]`: it may become the largest number so far.

The order matters: each role only uses numbers that came **before**.

## Approaches

### 1. Walk once, keeping the largest number so far and the largest (earlier number - current number) so far; each new number is a possible nums[k] multiplied by that best difference

**Complexity.** O(n).

<!-- code: one_pass -->

## The general form

*Best value over ordered triples: keep the best "first item", then the best "first two items", as you walk.*

- 2874 Maximum Value of an Ordered Triplet II.
- 121 Best Time to Buy and Sell Stock.

## Edge cases

- Results above 32 bits.

## Related problems

- 2873, 121.
