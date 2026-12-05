## The task

One operation replaces a subarray by its largest number. Make the array non-decreasing and keep it as long as possible. Return that length.

## Background

**Think in blocks.** The final array splits the original into blocks, each replaced by its maximum, and the maximums must not go down.

**Greedy.** A number at least as big as everything before it can start its own block. A smaller number must join the block before it (that does
not change the block's maximum). So count the numbers that are at least the running maximum.

## Approaches

### 1. Walk left to right with the running maximum; every number at least that maximum can stay as its own element, and every smaller one is merged into the block before it

**Complexity.** O(n).

<!-- code: running_max -->

## The general form

*"Merge into blocks so the result is sorted": count the new running maximums.*

- 3523 Make Array Non-decreasing.
- 2289 Steps to Make Array Non-decreasing.

## Edge cases

- A decreasing array (one element left).

## Related problems

- 2289.
