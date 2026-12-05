## The task

Pick three different positions `a`, `b`, `c` and return the largest possible `nums[a] + nums[b] − nums[c]`.

## Background

**Big plus, small minus.** Use the two largest numbers for the plus signs and the smallest for the minus.

## Approaches

### 1. a + b - c is largest with the two largest numbers as a and b and the smallest as c; sort and read them off

**Complexity.** O(n log n).

<!-- code: two_big_one_small -->

## The general form

*Maximise a signed sum of a few picks: largest values on plus, smallest on minus.*

- 3745 Maximize Expression of Three Elements.
- 1913 Maximum Product Difference Between Two Pairs.

## Edge cases

- Negative numbers.

## Related problems

- 1913.
