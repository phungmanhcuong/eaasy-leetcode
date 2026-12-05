## The task

Count the places to split the array into a non-empty left and right part where the left sum is at least the right sum.

## Background

**A running sum gives both sides.** The right sum is the total minus the left sum. Sums can pass 32 bits.

## Approaches

### 1. Keep the sum of the left part as you go; the right part is the total minus it; count the split points where left is at least right

**Complexity.** O(n).

<!-- code: running_sum -->

## The general form

*Compare the parts of every split: one running sum and the total.*

- 2270 Number of Ways to Split Array.
- 724 Find Pivot Index.

## Edge cases

- Negative numbers.

## Related problems

- 724.
