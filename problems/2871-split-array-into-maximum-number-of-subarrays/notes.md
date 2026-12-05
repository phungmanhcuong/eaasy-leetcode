## The task

Split the array into pieces. A piece's score is the AND of its numbers. First make the **total** score as small as possible;
among those splits, return the **most** pieces.

## Background

**The smallest total.** AND only removes bits, so a piece's score is at least the AND of the whole array. If the whole
array ANDs to something above 0, any split has a total of at least 2 × that, so one piece is best.

**If the whole array ANDs to 0,** the best total is 0, so every piece must score 0. Cut greedily: as soon as the running AND
of the current piece hits 0, close it. Leftover numbers at the end can join the last piece (its AND stays 0).

## Approaches

### 1. The smallest possible total is the AND of the whole array; if that is above 0, one piece is best; otherwise cut a new piece each time the running AND reaches 0

**Complexity.** O(n).

<!-- code: cut_at_zero -->

## The general form

*Most pieces that each reach a target: cut greedily as soon as the target is reached.*

- 2871 Split Array Into Maximum Number of Subarrays.
- 769 Max Chunks To Make Sorted.

## Edge cases

- No piece can reach 0 (answer 1).

## Related problems

- 769.
