## The task

Rotating the array by `k` moves `nums[k]` to the front (`nums[k], nums[k+1], …, nums[k−1]`). After the
rotation, every element that is **≤ its index** scores one point. Return the rotation `k` with the highest
score (the smallest such `k`).

## Background

Scoring each of the `n` rotations takes O(n): O(n²) in total, too slow for n = 10⁵. The efficient solution
flips the viewpoint: *for each element, which rotations give it a point?*

**One element's view.** After rotating by `k`, the element originally at index `i` sits at index
`(i − k) mod n`. It scores iff `nums[i] ≤ (i − k) mod n`.

As `k` increases from 0, the element's index goes down by one per step: `i, i − 1, …, 0`, then **wraps to
`n − 1`** and continues down. So over one full cycle of `k`:

- every time the element wraps from index 0 to index `n − 1` it certainly scores (values are ≤ `n − 1`);
- it **stops** scoring at the moment its index falls below its value: at
  `k = (i − nums[i] + 1) mod n`.

**Difference array over `k`.** Record these events instead of scores:

```text
change[(i − nums[i] + 1) mod n] −= 1        the element loses its point here
+1 at every step k ≥ 1                      exactly one element wraps to the end per step and gains a point
```

A prefix sum of `change` gives `score(k) − score(0)` for every `k` (up to a common constant): pick the first
maximum. **O(n)**.

**The pattern: sum of interval contributions.** *Each item contributes +1 on an interval of the parameter;
the best parameter is where the most intervals overlap.* Mark interval starts and ends in a difference array
and take prefix sums (370 range addition, 1109 flight bookings, 253 meeting rooms, 2381). Here the parameter
is circular, so intervals may wrap: handled by the modulo and by the uniform +1 per step.

## Approaches

### 1. Each element loses its point on one interval of rotations; mark the interval starts in a difference array

**Complexity.** O(n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: difference_array -->

### 2. Compute the score of every rotation directly

**Complexity.** O(n²) time (marked slow); the reference.

<!-- code: score_every_rotation -->

## The general form

*Find the parameter value covered by the most intervals: difference array + prefix sum.*

- 798 Smallest Rotation with Highest Score (rotations; circular).
- 370 Range Addition, 1109 Corporate Flight Bookings.
- 1094 Car Pooling, 253 Meeting Rooms II (maximum overlap).
- 2381 Shifting Letters II.
- 1674 Minimum Moves to Make Array Complementary (events on the value of the target sum).

## Edge cases

- Several rotations with the best score (the smallest `k`).
- Elements equal to 0 (they always score) and equal to `n − 1` (they score only at the last index).
- A single element.

## Related problems

- 370 Range Addition, 1109 Corporate Flight Bookings, 189 Rotate Array, 1094.
