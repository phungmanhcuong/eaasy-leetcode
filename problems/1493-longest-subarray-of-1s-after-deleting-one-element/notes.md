## The task

Delete exactly one element from a binary array. Return the length of the longest block of 1s you can get.

## Background

**Look for the longest stretch with at most one 0.** Deleting that 0 joins the 1s on both sides. Use a
sliding window: grow it on the right, and shrink it from the left while it has more than one 0.

**One element must be deleted, always.** So the answer is the window length **minus 1**. This also covers an
all-ones array: you still have to delete one 1.

**This is [problem 1004](../1004-max-consecutive-ones-iii/README.md) with `k = 1`**, minus the deleted
element.

## Approaches

### 1. Keep the longest window with at most one zero; the answer is its length minus 1 (one element must be deleted)

**Complexity.** O(n) time, O(1) space.

<!-- code: window_one_zero -->

## The general form

See [problem 1004](../1004-max-consecutive-ones-iii/README.md): the longest window with at most k bad items.

- 1493 Longest Subarray of 1's After Deleting One Element.
- 1004 Max Consecutive Ones III.
- 487 Max Consecutive Ones II.

## Edge cases

- All ones (length − 1).
- All zeros (0).

## Related problems

- 1004, 487.
