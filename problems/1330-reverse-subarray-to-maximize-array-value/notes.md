## The task

The *value* of an array is the sum of `|nums[i] − nums[i+1]|` over all neighbours. You may reverse **one**
subarray (or nothing). Return the largest value you can get.

## Background

**Reversing a piece changes only its two edges.** Inside the reversed piece, the same neighbours stay next to
each other (in the opposite order), so their differences do not change. Only the pair just before the piece
and the pair just after it change. So the question is: how much can those two pairs gain?

**Case 1: the piece touches an end of the array.** Then only one pair changes. Try every position: O(n).

**Case 2: the piece is in the middle.** Pairs `(a, b)` before and `(c, d)` after become `(a, c)` and
`(b, d)`. A careful look at the four numbers on a number line shows the best possible gain is

```text
2 × (largest "smaller number" of any pair  −  smallest "larger number" of any pair)
```

when that is positive: picture two pairs as two intervals; if they do not overlap, reversing between them
adds twice the gap between the intervals. So keep the largest pair minimum and the smallest pair maximum.

**A slower check.** Trying every piece and computing its two edge changes is O(n²): too slow for 3 · 10⁴
elements, but a good way to test the fast version.

## Approaches

### 1. Reversing a middle part only changes the two pairs at its ends; check reversals touching an end of the array, and for the middle use 2 * (largest pair minimum - smallest pair maximum)

**Complexity.** O(n) time, O(1) space.

<!-- code: boundary_gain -->

### 2. Try every subarray to reverse and compute the gain from its two boundary pairs

**Complexity.** O(n²) (marked slow).

<!-- code: try_every_reversal -->

## The general form

*One change to an array: find which parts of the score it can affect, and maximise only those.*

- 1330 Reverse Subarray To Maximize Array Value.
- 1131 Maximum of Absolute Value Expression.
- 1186 Maximum Subarray Sum with One Deletion.

## Edge cases

- One or two elements.
- Reversing a prefix or a suffix is best.
- All values equal (0).

## Related problems

- 1131, 1186.
