## The task

Return the largest number of non-overlapping subarrays whose sum is exactly `target`. (Numbers can be
negative.)

## Background

**Take the subarray that ends earliest, then start over.** As in interval scheduling, finishing a subarray
as early as possible leaves the most room for later ones.

**Spotting a subarray that ends here:** with prefix sums, a subarray ending at the current index has sum
`target` when some earlier prefix equals `current prefix − target`
([problem 560](../0560-subarray-sum-equals-k/README.md)). Keep those prefixes in a set.

**Starting over.** After taking a subarray, the next one must start after it, so clear the set and restart
the prefix at 0.

## Approaches

### 1. Keep the prefix sums seen since the last chosen subarray; as soon as one gives sum target, take it and start over from here

**Complexity.** O(n) time and space.

<!-- code: reset_prefix_set -->

## The general form

*Most non-overlapping pieces with a property: take each piece as soon as it ends, then reset.*

- 1546 Maximum Number of Non-Overlapping Subarrays With Sum Equals Target.
- 560 Subarray Sum Equals K.
- 435 Non-overlapping Intervals.

## Edge cases

- `target = 0` with zeros (each zero is a subarray).
- Negative numbers.

## Related problems

- 560, 435.
