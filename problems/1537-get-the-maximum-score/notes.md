## The task

Two sorted arrays of distinct numbers. Walk from the left end of either one; whenever you reach a value that
is in **both** arrays, you may switch to the other array. Your score is the sum of the values you walk over.
Return the best score, modulo 10⁹ + 7.

## Background

**Shared values split both arrays into matching stretches.** Between two shared values, you stay on one
array, so you simply pick the stretch with the bigger sum. At a shared value you add it once.

**Two pointers, as in a merge.** Walk both arrays together, adding each value to its own array's running
sum. At a shared value, add the larger of the two running sums plus the shared value, and reset both sums.
At the end, add the larger leftover sum.

**Compare real totals, take the modulus only at the end.** The totals fit in 64 bits.

## Approaches

### 1. Walk both sorted arrays with two pointers; between two shared values keep the sum of each array's segment; at a shared value add the larger segment sum and the value

**Complexity.** O(m + n) time, O(1) space.

<!-- code: segment_sums -->

## The general form

*Paths that can switch between sorted lists at shared points: merge with two pointers and choose the better
stretch between switch points.*

- 1537 Get the Maximum Score.
- 21 Merge Two Sorted Lists.

## Edge cases

- No shared values (the bigger array total).
- Large sums (the modulus at the end).

## Related problems

- 21.
