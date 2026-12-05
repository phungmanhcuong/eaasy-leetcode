## The task

From index `i` you may jump right to a smaller number, or left to a bigger number. For each index, return the largest number you can reach (in any
number of jumps).

## Background

**Within the left part.** From `i` you can always reach the largest number at or before `i` (jump left to it, perhaps through others).

**Crossing a cut.** The parts left and right of a cut between `i` and `i + 1` are joined exactly when some number on the left is bigger than some
number on the right, that is, when `prefixMax[i] > suffixMin[i + 1]`. Then everything reachable from `i + 1` is reachable from `i`.

**Fill from the right.** `ans[i] = ans[i + 1]` if the cut can be crossed, otherwise `prefixMax[i]`.

## Approaches

### 1. From i you can reach the largest value before it, and you can cross to the right side exactly when that prefix maximum is bigger than the smallest value after i; so going from the right, ans[i] = ans[i + 1] if prefixMax[i] > suffixMin[i + 1], else prefixMax[i]

**Complexity.** O(n).

<!-- code: blocks_from_the_right -->

## The general form

*Reachability that splits the array into blocks: a cut is crossable when the prefix max beats the suffix min.*

- 3660 Jump Game IX.
- 769 Max Chunks To Make Sorted.

## Edge cases

- A sorted array (every number only reaches itself).

## Related problems

- 769.
