## The task

The cost of a binary string is the sum of the indices holding a 1. List every string of length `n` with no two 1s next to each other and cost at most
`k`.

## Background

**Build and prune.** Fill positions left to right. A 0 is always allowed; a 1 only if the previous character is 0 and the cost stays within `k`. Every
finished string is valid, so nothing is wasted.

## Approaches

### 1. Build the string one position at a time; put a 1 only if the previous character is 0 and the cost so far plus this index stays within k

**Complexity.** O(number of answers · n).

<!-- code: build_left_to_right -->

## The general form

*List all strings with rules on neighbours and a budget: backtracking that only adds allowed characters.*

- 3955 Valid Binary Strings With Cost Limit.
- 2397 Generate Binary Strings Without Adjacent Zeros.

## Edge cases

- `k = 0` (a 1 can only go at index 0).

## Related problems

- 2397.
