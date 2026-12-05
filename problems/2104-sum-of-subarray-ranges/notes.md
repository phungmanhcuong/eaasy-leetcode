## The task

The *range* of a subarray is its largest number minus its smallest. Return the sum of the ranges of all subarrays.

## Background

**Split the sum.** The total is (the sum of every subarray's max) minus (the sum of every subarray's min).

**Count where each number is the max.** `nums[i]` is the max of every subarray that starts after the nearest bigger
number on its left and ends before the nearest bigger number on its right. That gives `(i − left) · (right − i)`
subarrays. A monotonic stack finds both neighbours for every index in one pass, as in
[problem 907](../0907-sum-of-subarray-minimums/README.md). To count each subarray once when values repeat, one side
uses "bigger" and the other "bigger or equal".

With at most 1,000 numbers, checking all pairs of ends (O(n²)) also works.

## Approaches

### 1. The answer is (sum of every subarray's max) minus (sum of every subarray's min); a monotonic stack finds, for each number, how many subarrays it is the max of and the min of

**Complexity.** O(n).

<!-- code: stack_contribution -->

## The general form

See [problem 907](../0907-sum-of-subarray-minimums/README.md): sums over all subarrays of a max or min, via each
number's contribution.

- 2104 Sum of Subarray Ranges.
- 907 Sum of Subarray Minimums.

## Edge cases

- Equal numbers (count each subarray once).
- Negative numbers.

## Related problems

- 907.
