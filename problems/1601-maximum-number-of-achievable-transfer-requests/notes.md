## The task

Each request asks to move one person from building `from` to building `to`. Every building is full, so a set
of requests can only be granted if, for every building, as many people leave as arrive. Return the largest
number of requests that can be granted together.

## Background

**There are at most 16 requests**, so there are at most 2¹⁶ = 65,536 subsets. Try them all.

**Checking a subset is easy.** For each building, add 1 for every person arriving and subtract 1 for every
person leaving. The subset works when every building ends at 0.

**A quick skip.** If a subset is not bigger than the best one found, there is no need to check it.

## Approaches

### 1. Try every subset of requests (at most 2^16); a subset works when every building's moves in and out balance; keep the largest

**Complexity.** O(2ʳ · (r + n)) time, O(n) space.

<!-- code: all_subsets -->

## The general form

*Very few items: try every subset with a bitmask.*

- 1601 Maximum Number of Achievable Transfer Requests.
- 78 Subsets.
- 1255 Maximum Score Words Formed by Letters.

## Edge cases

- A request from a building to itself (always allowed).
- Nothing balances (0).

## Related problems

- 78, 1255.
