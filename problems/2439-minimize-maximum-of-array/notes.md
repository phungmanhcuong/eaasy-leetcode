## The task

One operation moves 1 from `nums[i]` to `nums[i − 1]` (for `i ≥ 1`, while `nums[i] > 0`). Return the smallest possible
value of the largest number.

## Background

**Value only moves left.** So the first `i + 1` numbers always hold at least their starting sum. Spread as evenly as
possible, their largest is at least `⌈prefix sum / (i + 1)⌉`.

**That bound can always be reached.** Pushing value leftwards can even out any prefix, so the answer is the largest of
these bounds over all prefixes.

## Approaches

### 1. Value can only move left, so the first i + 1 numbers can never total less than their sum: the max is at least ceil(prefix sum / (i + 1)) for every i; that bound can be reached, so take the largest

**Complexity.** O(n).

<!-- code: prefix_averages -->

## The general form

*Values that can only flow one way: each prefix (or suffix) gives a lower bound; the answer is the largest bound.*

- 2439 Minimize Maximum of Array.
- 1011 Capacity To Ship Packages Within D Days.

## Edge cases

- The first number is already the biggest.
- Sums above 32 bits.

## Related problems

- 1011.
