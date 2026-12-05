## The task

A row of `n` bits starts as all 0s. At step `i` the bit at position `arr[i]` becomes 1. Return the last step
at which there is a block of **exactly** `m` ones (bounded by zeros or the ends), or −1 if there never is one.

## Background

**Track the blocks of ones as they merge.** When a bit turns on, it joins the block on its left (if any) and
the block on its right (if any) into one bigger block.

**Store each block's length at its two ends.** Only the ends matter, because a new bit can only touch a
block at an end. So the new block's length is `left + 1 + right`, and we write it at the new left end and the
new right end.

**Count the blocks of length `m`.** Before merging, the left and right blocks disappear (subtract them if
they had length `m`); the merged block appears (add it if its length is `m`). Whenever the count is above 0,
remember the step.

**Alternative:** process the steps backwards, as zeros splitting blocks, with a sorted set of zero positions.

## Approaches

### 1. When a bit turns on, join it with the runs on either side; store each run's length at its two ends and keep a count of runs with length m

**Complexity.** O(n) time and space.

<!-- code: lengths_at_ends -->

## The general form

*Blocks that merge over time: store each block's size at its ends (or use union-find with sizes).*

- 1562 Find Latest Group of Size M.
- 128 Longest Consecutive Sequence.
- 2382 Maximum Segment Sum After Removals.

## Edge cases

- `m = n` (only at the last step).
- No block of size `m` ever (−1).

## Related problems

- 128, 2382.
