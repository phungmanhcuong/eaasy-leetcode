## The task

Pick one subarray and either multiply all its numbers by `k` or divide them by `k` (rounding toward zero). Then return the largest sum of any
(possibly different) non-empty subarray.

## Background

**How the two subarrays meet.** Inside the summed subarray, the changed numbers form one block (possibly empty). So the summed subarray looks like:
plain part, changed part, plain part.

**Kadane with three states.** Walk once, keeping the best summed subarray ending here that is:

- *before* the changed block (plain numbers so far),
- *inside* the changed block,
- *after* it.

Do this once for multiplying and once for dividing.

**The changed block outside the sum.** The operation is required, but if the summed subarray is not the whole array, the change can go somewhere else.
So also allow any plain subarray that skips the first or the last number.

## Approaches

### 1. For each operation (multiply or divide), run Kadane with three states: the summed subarray has not reached the changed part yet, is inside it, or has passed it; also allow the changed part to sit outside the summed subarray when the summed one is not the whole array

**Complexity.** O(n).

<!-- code: three_state_kadane -->

## The general form

*Maximum subarray with one special segment: Kadane with before / inside / after states.*

- 3976 Maximum Subarray Sum After Multiplier.
- 1746 Maximum Subarray Sum After One Operation (paid; not in this repo).

## Edge cases

- One number (the change must hit it).
- Negative numbers when dividing (round toward zero, so −9 / 4 = −2).

## Related problems

- 53, 918.
