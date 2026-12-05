## The task

One operation removes the first two numbers, the last two, or the first and the last; its score is their sum. All operations must have the
same score. Return the most operations.

## Background

**Only three possible scores.** The first operation decides the score, and it has just three options.

**For each score, a DP on what is left.** What remains is always a block `nums[l..r]`. `most[l][r]` is the most operations on that block:
try each of the three moves whose sum equals the score, and add 1 to the best result for the smaller block. Fill blocks from short to
long.

## Approaches

### 1. The first operation can only give 3 scores; for each, best[l][r] = most operations on nums[l..r]: remove the first two, the last two, or the first and last, if their sum is the score

**Complexity.** O(n²).

<!-- code: interval_dp -->

## The general form

*Remove items from either end: DP over the remaining block `[l, r]`.*

- 3040 Maximum Number of Operations With the Same Score II.
- 1690 Stone Game VII.

## Edge cases

- Two numbers (1 operation).

## Related problems

- 3038, 1690.
