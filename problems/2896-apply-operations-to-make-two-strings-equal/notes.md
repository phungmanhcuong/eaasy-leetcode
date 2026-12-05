## The task

You may flip two bits of `s1`: any two positions for cost `x`, or two neighbouring positions for cost 1. Return the cheapest way
to make `s1` equal to `s2`, or −1.

## Background

**Only the mismatched positions matter.** Every operation flips two bits, so mismatches are fixed in pairs. An odd number of
mismatches is impossible.

**Two ways to fix a pair** of mismatches at positions `a < b`:

- One "any two" flip: cost `x`.
- A chain of neighbour flips from `a` to `b`: cost `b − a`. This is only worth it for mismatches that are next to each other
  in the sorted list.

**DP over the list of mismatches.** Count a far pairing as `x / 2` per position, so it can be decided one position at a time.
To avoid halves, double all costs and halve the answer at the end:

- `best[i] = best[i − 1] + x` (pair position `i` with some far partner),
- or `best[i − 2] + 2 · (distance)` (pair it with the previous mismatch by a chain).

## Approaches

### 1. List the positions where the strings differ (an odd count is impossible); each must be fixed in pairs: a far pair costs x, two neighbours in the list cost their distance; dp over the list, counting x as x/2 per position (doubled to stay whole)

**Complexity.** O(n).

<!-- code: pair_mismatches -->

## The general form

*Fix mismatches in pairs with two kinds of cost: DP over the sorted mismatch positions.*

- 2896 Apply Operations to Make Two Strings Equal.
- 1888 Minimum Number of Flips to Make the Binary String Alternating.

## Edge cases

- An odd number of mismatches (−1).
- No mismatches (0).

## Related problems

- 1888.
