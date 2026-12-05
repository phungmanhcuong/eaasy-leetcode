## The task

For each query `[from, to]`, is the subarray `nums[from..to]` special (every two neighbours have different parity)?

## Background

**Prefix count of bad pairs.** A bad pair is two neighbours with the same parity. Count them up to each position. A range is special when
it has no bad pair inside: `bad[to] − bad[from] = 0`.

## Approaches

### 1. Count, for each position, how many bad neighbour pairs (same parity) come before it; a range is special when it contains no bad pair, which is one subtraction

**Complexity.** O(n + q).

<!-- code: bad_pair_prefix -->

## The general form

*"Does this range contain a bad spot?": prefix counts of bad spots.*

- 3152 Special Array II.
- 3151 Special Array I.

## Edge cases

- A range of one number (always special).

## Related problems

- 3151.
