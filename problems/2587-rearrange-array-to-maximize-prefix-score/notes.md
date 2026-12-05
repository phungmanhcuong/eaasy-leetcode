## The task

Rearrange the numbers in any order. The score is the number of positive prefix sums. Return the highest score.

## Background

**Largest numbers first.** That makes every prefix sum as large as it can be: the first `k` numbers are the `k` largest.
Once a prefix sum is no longer positive, every later one is smaller still (only smaller numbers are left).

## Approaches

### 1. Put the largest numbers first; then every prefix sum is as large as possible, so count the prefix sums that are still positive

**Complexity.** O(n log n).

<!-- code: largest_first -->

## The general form

*Maximise how many prefix sums pass a bar: sort so the best items come first.*

- 2587 Rearrange Array to Maximize Prefix Score.
- 1833 Maximum Ice Cream Bars.

## Edge cases

- All numbers negative or zero (0).
- Sums above 32 bits.

## Related problems

- 1833.
