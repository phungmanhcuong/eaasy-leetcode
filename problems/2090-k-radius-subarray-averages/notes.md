## The task

For each index, return the average (rounded down) of the `2k + 1` numbers centred on it, or −1 if there are fewer than
`k` numbers on either side.

## Background

**A sliding window of size `2k + 1`.** Add the new number, drop the one that left, and write the average at the
window's centre. The sum can pass 32 bits, and `2k + 1` can be larger than the array.

## Approaches

### 1. Slide a window of size 2k + 1, keeping its sum (64-bit); the centre gets sum / (2k + 1); indexes without k neighbours on both sides get -1

**Complexity.** O(n).

<!-- code: window_sum -->

## The general form

*Fixed-size window sums: add the new item, drop the old one.*

- 2090 K Radius Subarray Averages.
- 643 Maximum Average Subarray I.

## Edge cases

- `k = 0` (each number itself).
- A window larger than the array (all −1).

## Related problems

- 643.
