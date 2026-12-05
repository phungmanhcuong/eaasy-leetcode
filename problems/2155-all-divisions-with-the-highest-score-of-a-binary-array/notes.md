## The task

Split a 0/1 array at index `i` (from 0 to `n`). The score is the number of 0s on the left plus the number of 1s on the
right. Return every split with the highest score (any order).

## Background

**Update the score as the split moves.** At split 0 the score is the number of 1s. Moving the split one place right
moves one number to the left part: a 0 adds 1 to the score, a 1 takes 1 away.

## Approaches

### 1. Start with the split at 0 (score = number of 1s); moving the split right past a 0 adds 1, past a 1 subtracts 1; keep the splits with the best score

**Complexity.** O(n).

<!-- code: running_score -->

## The general form

See [problem 1422](../1422-maximum-score-after-splitting-a-string/README.md): score every split point with a running
count.

- 2155 All Divisions With the Highest Score of a Binary Array.
- 1422 Maximum Score After Splitting a String.

## Edge cases

- Splits at the very ends.

## Related problems

- 1422.
