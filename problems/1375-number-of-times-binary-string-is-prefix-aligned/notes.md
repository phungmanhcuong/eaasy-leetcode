## The task

A row of `n` bits starts as all 0s. At step `i` the bit at position `flips[i]` turns to 1 (every position
appears once). Count the steps after which the ones form exactly the **first** part of the row (positions
1 … i are all 1, nothing else).

## Background

**A simple test.** After `i` steps, exactly `i` different positions are 1. They are exactly positions
`1 … i` when **none of them is beyond `i`**, that is, when the largest position flipped so far is `i`.

So keep the running maximum and count the steps where it equals the step number. No array of bits needed.

**Related "prefix is complete" tests:** 769 (max chunks to make sorted: running max equals index), 1375,
2348.

## Approaches

### 1. After step i, the first i bits are all ones exactly when the largest position flipped so far equals i

**Complexity.** O(n) time, O(1) space.

<!-- code: max_equals_step -->

## The general form

*"Is the prefix complete?": compare the running maximum with the count.*

- 1375 Number of Times Binary String Is Prefix-Aligned.
- 769 Max Chunks To Make Sorted.

## Edge cases

- Flips in order (every step counts).
- Flips in reverse order (only the last step).

## Related problems

- 769.
