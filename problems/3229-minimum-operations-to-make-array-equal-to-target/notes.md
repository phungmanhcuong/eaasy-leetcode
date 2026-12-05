## The task

One operation adds 1 to every number in a subarray, or subtracts 1 from every number in it. Return the fewest operations to turn `nums` into
`target`.

## Background

**Work with the differences** `d[i] = target[i] − nums[i]`. Positive parts need "add" ranges, negative parts need "subtract" ranges.

**Ranges can continue.** Walking left to right, ranges that cover index `i − 1` can also cover index `i` for free. So new ranges are needed only
when `|d|` grows, or when the sign changes (then all `|d|` ranges are new).

## Approaches

### 1. Work with d[i] = target[i] - nums[i]; one operation adds or subtracts 1 on a range; walking left to right, each time |d| grows (or the sign changes) we need that many new operations

**Complexity.** O(n).

<!-- code: rising_steps -->

## The general form

See [problem 1526](../1526-minimum-number-of-increments-on-subarrays-to-form-a-target-array/README.md): range +1 operations: count how
much the needed amount rises from one index to the next.

- 3229 Minimum Operations to Make Array Equal to Target.
- 1526 Minimum Number of Increments on Subarrays to Form a Target Array.

## Edge cases

- Signs that switch back and forth.

## Related problems

- 1526.
