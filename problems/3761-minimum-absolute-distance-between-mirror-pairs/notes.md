## The task

A *mirror pair* is `i < j` where reversing the digits of `nums[i]` gives `nums[j]` (leading zeros dropped, so 120 reversed is 21). Return the
smallest `j − i` over all mirror pairs, or −1.

## Background

**Look back with a map.** Walk from the left. For each earlier index, store its reversed value with the latest index (latest is closest). At `j`, look up
`nums[j]`.

## Approaches

### 1. Walk left to right remembering, for each reversed value, the latest index that produces it; for each j, the closest earlier i whose reverse equals nums[j] is in that map

**Complexity.** O(n · digits).

<!-- code: last_reversed -->

## The general form

*"Closest earlier partner": a map from the partner value to its latest index.*

- 3761 Minimum Absolute Distance Between Mirror Pairs.
- 2442 Count Number of Distinct Integers After Reverse Operations.

## Edge cases

- Order matters: the reversed one must come first.

## Related problems

- 2442.
