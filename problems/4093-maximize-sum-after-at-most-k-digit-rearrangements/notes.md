## The task

Up to `k` times, rearrange the digits of one number. Return the largest possible sum.

## Background

**Best rearrangement of one number.** Put its digits from largest to smallest (zeros end up last, so there is no leading zero). That gives the biggest
value, and rearranging one number does not affect the others.

**Pick the k best.** Each number gains `best − original` (never negative). Add the `k` largest gains to the sum. Numbers up to 10⁹ can become up to
about 9.9 · 10⁹, so use 64-bit integers.

## Approaches

### 1. Each number's best rearrangement is its digits from largest to smallest; the gain of rearranging it never hurts the others, so add the k largest gains to the sum

**Complexity.** O(n log n).

<!-- code: biggest_gains -->

## The general form

*At most k independent improvements: compute each one's gain and take the k largest.*

- 4093 Maximize Sum After at Most K Digit Rearrangements.
- 1323 Maximum 69 Number.

## Edge cases

- Numbers already in the best order (gain 0).

## Related problems

- 1323, 670.
