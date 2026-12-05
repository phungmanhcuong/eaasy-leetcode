## The task

Can the array become strictly increasing by removing exactly one number?

## Background

**Look at the first place it fails.** If `nums[i] ≤ nums[i − 1]`, one of these two numbers must be removed (any
other removal leaves this pair next to each other). So try removing each of them and check the whole array.

## Approaches

### 1. Find the first place where the array stops increasing; removing either of the two numbers there is the only chance; check both

**Complexity.** O(n).

<!-- code: first_drop -->

## The general form

*One allowed fix: find the first problem; the fix must involve it.*

- 1909 Remove One Element to Make the Array Strictly Increasing.
- 665 Non-decreasing Array.
- 680 Valid Palindrome II.

## Edge cases

- Already increasing.
- Removing the very first number.

## Related problems

- 665, 680.
