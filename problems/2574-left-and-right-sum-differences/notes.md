## The task

For each index, return `|sum of the numbers to its left − sum of the numbers to its right|`.

## Background

**One running sum.** The left sum grows as you go; the right sum is the total minus the left sum minus the current number.

## Approaches

### 1. Keep the sum to the left as you go; the sum to the right is the total minus the left sum minus the current number

**Complexity.** O(n).

<!-- code: running_sums -->

## The general form

See [problem 724](../0724-find-pivot-index/README.md): left and right sums from one running total.

- 2574 Left and Right Sum Differences.
- 724 Find Pivot Index.

## Edge cases

- One number (0).

## Related problems

- 724.
