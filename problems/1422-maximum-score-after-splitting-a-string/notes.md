## The task

Split a binary string into two non-empty parts. The score is (zeros in the left part) + (ones in the right
part). Return the best score.

## Background

**Move the split one step at a time.** Start with everything on the right (count its ones). Each character
that moves to the left adds 1 if it is a `0`, or removes 1 from the right side's ones if it is a `1`. Try every
split where both parts are non-empty.

## Approaches

### 1. Move the split from left to right, keeping zeros on the left and ones on the right

**Complexity.** O(n) time, O(1) space.

<!-- code: running_counts -->

## The general form

*Best split point: update both sides' counts as the split moves.*

- 1422 Maximum Score After Splitting a String.
- 926 Flip String to Monotone Increasing.
- 2483 Minimum Penalty for a Shop.

## Edge cases

- Length 2 (one split only).
- All ones or all zeros.

## Related problems

- 926, 2483.
