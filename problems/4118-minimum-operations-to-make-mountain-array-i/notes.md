## The task

One operation adds or subtracts 1 from a number, and numbers must stay at least 1. Make the array rise strictly to a peak (not at either end) and then
fall strictly. Return the fewest operations, or −1.

## Background

**Rising part.** `up[i][v]` = the cheapest way to make `nums[0..i]` strictly rising with the last number equal to `v`. It is `|nums[i] − v|` plus the
best `up[i − 1][u]` with `u < v`; a running minimum over `u` makes each row O(V). Starting values from 1 keeps everything positive.

**Falling part.** `down[i][v]` is the same for `nums[i..]` strictly falling, built from the right.

**Joining at the peak.** For a peak `i` (not first or last) with value `v`, the cost is `up[i][v] + down[i][v]`, minus `|nums[i] − v|` because the peak
was counted twice. Values above `max(nums) + n` never help, so `V = max(nums) + n`.

## Approaches

### 1. up[i][v] = cheapest way to make nums[0..i] strictly rising and positive, ending with value v; down[i][v] the same for nums[i..] strictly falling; both use a running minimum over smaller values; the answer is the best peak i in the middle and value v of up + down - (the peak counted twice)

**Complexity.** O(n · V), with `V ≤ 2000`.

<!-- code: up_and_down_dp -->

## The general form

*Make an array follow a shape with ±1 steps: DP over (position, value) with a running minimum.*

- 4118 Minimum Operations to Make Mountain Array I.
- 1671 Minimum Number of Removals to Make Mountain Array.

## Edge cases

- Fewer than 3 numbers (−1).
- Many 1s (some must be raised, since numbers cannot go below 1).

## Related problems

- 1671, 2263.
