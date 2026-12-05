## The task

For an array `nums` of length `n`, let `arr_k` be the array rotated to the right by `k` positions and

```text
F(k) = 0·arr_k[0] + 1·arr_k[1] + … + (n−1)·arr_k[n−1]
```

Return the maximum of `F(0), F(1), …, F(n−1)`.

## Background

Computing each `F(k)` from scratch costs O(n), O(n²) in total: too slow for n = 10⁵. Consecutive rotations are
almost the same array, so their values must be related: **find the difference `F(k) − F(k−1)`**.

**What one rotation does.** Rotating right by one position moves every element one index up, except the last
element, which jumps from index `n − 1` to index 0:

```text
F(k−1):   0·a   1·b   2·c   3·d
F(k)  :   0·d   1·a   2·b   3·c
```

- every element except `d` gains one copy of itself: `+ (sum − d)`;
- `d` loses `(n − 1)` copies: `− (n − 1)·d`.

```text
F(k) = F(k−1) + sum − n · d            d = the element that was last before the rotation = nums[n − k]
```

One pass for `sum` and `F(0)`, then each further value in O(1).

**The technique**: *when asked for the best over a family of closely related configurations, compute the first
one fully and update incrementally.* It is the same economy as a sliding window (update the window's value when
it shifts by one) and as rolling hashes (187, 28): express the new value through the old one plus what entered
and what left.

Sizes: the answer is guaranteed to fit in 32 bits.

## Approaches

### 1. F(k) = F(k-1) + sum - n * (the element that moves to the front)

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: recurrence -->

### 2. Compute every F(k) from its definition

**Complexity.** O(n²): correct, too slow for the full limits (marked slow); the reference for the tests.

<!-- code: brute_force -->

## The general form

*Evaluate a function on all rotations or shifts by an O(1) update:*

- 396 Rotate Function (weighted sum).
- 798 Smallest Rotation with Highest Score (difference array over rotations).
- 1423 Maximum Points You Can Obtain from Cards, 643 Maximum Average Subarray I (sliding window sums).
- 187 Repeated DNA Sequences, 1392 (rolling hash).
- 2134 Minimum Swaps to Group All 1's Together II (window on a circular array).

## Edge cases

- One element (the only value is 0).
- Negative numbers (the maximum may be negative: do not start the best at 0).
- All elements equal (every rotation gives the same value).

## Related problems

- 189 Rotate Array, 798 Smallest Rotation with Highest Score, 643, 187 Repeated DNA Sequences.
