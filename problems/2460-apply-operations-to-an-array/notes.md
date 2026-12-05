## The task

For `i` from 0 to `n − 2` in order: if `nums[i] == nums[i + 1]`, double `nums[i]` and set `nums[i + 1]` to 0. Then move
all zeros to the end, keeping the order of the other numbers.

## Background

**Follow the steps exactly,** in order (a step can change the number the next step looks at). Then compact the non-zero
numbers to the front, as in [problem 283](../0283-move-zeroes/README.md).

## Approaches

### 1. Go left to right: when two neighbours are equal, double the first and zero the second; then move every non-zero number to the front, keeping their order

**Complexity.** O(n).

<!-- code: merge_then_shift -->

## The general form

See [problem 283](../0283-move-zeroes/README.md): compact the wanted items to the front with a write pointer.

- 2460 Apply Operations to an Array.
- 283 Move Zeroes.

## Edge cases

- Runs of equal numbers.

## Related problems

- 283.
