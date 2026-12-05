## The task

The *alternating sum* of a sequence is `a₀ − a₁ + a₂ − a₃ + …`. Choose a subsequence with the largest alternating
sum and return it.

## Background

**Two states.** While walking the array, keep:

- the best sum where the **next** chosen number would be **added** (an even number chosen so far, including none);
- the best sum where the next chosen number would be **subtracted** (an odd number chosen).

For each number `x`, either skip it, or choose it: adding `x` moves from the first state to the second, subtracting
`x` moves from the second to the first.

**A neat equivalent:** the answer is the first number plus every rise (`max(0, nums[i] − nums[i−1])`) along the way.

## Approaches

### 1. Keep the best sum of a chosen subsequence whose next number would be added (even) and one whose next would be subtracted (odd); update both for each number

**Complexity.** O(n) time, O(1) space.

<!-- code: two_states -->

## The general form

*Choices that alternate between two roles: DP with one state per role.*

- 1911 Maximum Alternating Subsequence Sum.
- 122 Best Time to Buy and Sell Stock II.
- 376 Wiggle Subsequence.

## Edge cases

- Increasing arrays (just the largest number).

## Related problems

- 122, 376.
