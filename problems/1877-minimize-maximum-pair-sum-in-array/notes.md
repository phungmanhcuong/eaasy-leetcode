## The task

Split an even number of numbers into pairs so that the largest pair sum is as small as possible. Return that
largest pair sum.

## Background

**Pair the smallest with the largest.** The largest number must be paired with someone; giving it the smallest
partner keeps its sum lowest. Then repeat with what is left. (Swapping partners in any other pairing never helps.)

## Approaches

### 1. Sort; pair the smallest with the largest, the second smallest with the second largest, and so on; the answer is the largest pair sum

**Complexity.** O(n log n).

<!-- code: pair_smallest_with_largest -->

## The general form

*Balance pair sums: sort and pair opposite ends.*

- 1877 Minimize Maximum Pair Sum in Array.
- 881 Boats to Save People.

## Edge cases

- Two numbers.

## Related problems

- 881.
