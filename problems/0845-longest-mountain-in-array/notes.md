## The task

A *mountain* is a subarray of length at least 3 that strictly increases to a peak and then strictly decreases.
Return the length of the longest mountain, or 0.

## Background

**Describe a mountain by its peak.** A peak at index `i` has a strictly rising run ending at `i` and a strictly
falling run starting at `i`, **both non-empty**:

```text
length = up[i] + down[i] + 1          up[i] = rising steps ending at i,  down[i] = falling steps starting at i
```

`up` is a left-to-right run-length DP (`up[i] = up[i−1] + 1` if `arr[i−1] < arr[i]`, else 0); `down` is the
mirror image from the right. The left-pass / right-pass combination again (135 candy, 42 rain water, 821).

**One pass, O(1) memory.** Walk the array: from a start index climb while the values strictly increase (reach
the peak), then descend while they strictly decrease (reach the foot). If both phases moved, a mountain from
start to foot was found. Continue **from the foot**: it can be the start of the next mountain. If nothing moved
(a flat step or the start of a descent with no climb… the descent loop moves in that case), advance by one to
guarantee progress.

Each index is passed by the pointer a bounded number of times: O(n).

**Strictness.** Plateaus break mountains on both sides: `[1, 2, 2, 1]` contains none. Use `<` and `>`
everywhere.

**Related.** 852 (peak index of a single mountain: binary search), 941 (is the whole array a mountain), 1095
(find a value in a mountain with few probes), 1671 (minimum removals to make a mountain: LIS from both sides).

## Approaches

### 1. From each possible start walk up, then down; a mountain needs both parts

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: one_pass_walk -->

### 2. Lengths of the rising run ending at each index and of the falling run starting there; combine at peaks

**Complexity.** O(n) time, O(n) space.

**Choose it when** the two-pass formulation is clearer.

<!-- code: up_and_down_arrays -->

## The general form

*Combine a run ending at i (from the left) with a run starting at i (from the right):*

- 845 Longest Mountain in Array.
- 941 Valid Mountain Array, 852 Peak Index in a Mountain Array.
- 1671 Minimum Number of Removals to Make Mountain Array (subsequences: LIS on both sides).
- 135 Candy, 42 Trapping Rain Water.
- 2100 Find Good Days to Rob the Bank (non-increasing before, non-decreasing after).

## Edge cases

- Only rising or only falling (no mountain).
- Plateaus at the peak or on a slope.
- Two mountains sharing a foot.
- Arrays shorter than 3.

## Related problems

- 941 Valid Mountain Array, 852 Peak Index in a Mountain Array, 1671, 135 Candy.
