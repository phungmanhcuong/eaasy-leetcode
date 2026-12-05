## The task

One operation picks a value `h` such that all numbers above `h` are equal, and sets them to `h`. Return the fewest operations to make every
number equal to `k`, or −1.

## Background

**Numbers only go down.** If any number is below `k`, it is impossible. Otherwise, each operation can bring the largest value down to the next
smaller value. So the answer is the number of different values above `k`.

## Approaches

### 1. Each operation can bring all copies of the largest value down to the next value; so if nothing is below k, the answer is the number of different values above k

**Complexity.** O(n).

<!-- code: distinct_above -->

## The general form

*Step-down operations: one step per distinct level.*

- 3375 Minimum Operations to Make Array Values Equal to K.
- 1887 Reduction Operations to Make the Array Elements Equal.

## Edge cases

- Everything already equals `k` (0).

## Related problems

- 1887.
