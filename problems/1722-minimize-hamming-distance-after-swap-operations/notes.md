## The task

You may swap `source[a]` and `source[b]` for any listed pair, as often as you like. Return the fewest positions
where `source` and `target` still differ.

## Background

**Swaps chain together.** If you can swap positions 0–1 and 1–2, you can put the values of positions 0, 1, 2
in **any** order. So positions linked (directly or through others) by allowed swaps form a group whose values
can be freely rearranged. Union-find builds the groups.

**Within a group, match as many values as possible.** Count the source values in the group; for each target
position in the group, use a matching value if one is left. Every target position without a match is a
difference.

## Approaches

### 1. Positions linked by swaps form groups whose values can be put in any order; in each group count source values and match them with target values

**Complexity.** O((n + swaps) · α(n)) time, O(n) space.

<!-- code: groups_then_match -->

## The general form

*Swaps that can be repeated: connected positions can be rearranged freely (union-find).*

- 1722 Minimize Hamming Distance After Swap Operations.
- 1202 Smallest String With Swaps.

## Edge cases

- No swaps allowed.
- Repeated values in a group.

## Related problems

- 1202.
