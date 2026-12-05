## The task

One operation removes the first two numbers; its score is their sum. All operations must have the same score. Return the most operations.

## Background

**No choices here.** The first pair sets the score. Keep removing pairs from the front while they match it.

## Approaches

### 1. The first operation fixes the score; keep removing the next two numbers while they add up to the same score

**Complexity.** O(n).

<!-- code: same_score_pairs -->

## The general form

*Forced moves: just simulate.*

- 3038 Maximum Number of Operations With the Same Score I.
- 3040 Maximum Number of Operations With the Same Score II.

## Edge cases

- Odd length (the last number stays).

## Related problems

- 3040.
