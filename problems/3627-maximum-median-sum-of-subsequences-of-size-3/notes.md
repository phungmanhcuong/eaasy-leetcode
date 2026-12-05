## The task

Repeatedly take any 3 numbers from the array, gain their median, and remove them, until the array is empty. Return the largest total gain.

## Background

**Each group costs one bigger number and one smaller number.** To gain a median `m`, the group needs one number at least `m` and one at most `m`.
The best plan spends the smallest numbers as the "small" ones and alternates the largest: the largest number goes with the 2nd largest (gain), the
3rd with the 4th (gain), and so on.

## Approaches

### 1. Sort from big to small; each group of 3 needs one number bigger than its median and can use the smallest number as the third, so the medians are the 2nd, 4th, 6th, ... largest numbers, n / 3 of them

**Complexity.** O(n log n).

<!-- code: every_second_large -->

## The general form

*Greedy groups where only a middle value counts: give away the extremes cheaply, take every second large value.*

- 3627 Maximum Median Sum of Subsequences of Size 3.
- 1561 Maximum Number of Coins You Can Get.

## Edge cases

- Exactly three numbers.

## Related problems

- 1561.
