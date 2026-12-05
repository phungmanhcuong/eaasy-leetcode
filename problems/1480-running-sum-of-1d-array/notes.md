## The task

Return the running sum: position `i` holds `nums[0] + … + nums[i]`.

## Background

**Each running sum is the previous one plus the current number.** One pass.

These *prefix sums* are a basic tool: the sum of any piece `nums[i..j]` is `prefix[j] − prefix[i−1]`. Many
problems build on them (303, 560, 1413).

## Approaches

### 1. Each output value is the previous output value plus the current number

**Complexity.** O(n).

<!-- code: running_total -->

## The general form

*Prefix sums: build once, then get any range sum in O(1).*

- 1480 Running Sum of 1d Array.
- 303 Range Sum Query - Immutable.
- 560 Subarray Sum Equals K.

## Edge cases

- Negative numbers.
- One element.

## Related problems

- 303, 560.
