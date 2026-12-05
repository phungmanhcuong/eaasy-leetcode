## The task

Same as [problem 2976](../2976-minimum-cost-to-convert-string-i/README.md), but the rules change whole **strings**: `original[i]`
becomes `changed[i]` for `cost[i]`. Operations on the same piece can be chained, but two operations may not partly overlap. Return the
cheapest way to turn `source` into `target`, or −1.

## Background

**Step 1: cheapest conversion between rule strings.** Give each distinct rule string a number. Run Floyd-Warshall, so chains like
`"abc" → "abd" → "xbd"` are found. (Only strings of the same length can be linked.)

**Step 2: cut `source` into pieces.** `best[i]` is the cheapest cost for the first `i` letters. From position `i`:

- if `source[i] == target[i]`, move one letter on for free;
- or convert a piece of some rule length `L`: if `source[i..i+L−1]` and `target[i..i+L−1]` are both rule strings with a path between
  them, add that cost.

There are at most 200 rule strings, so Floyd-Warshall is fast enough.

## Approaches

### 1. Give each distinct rule string a number and run Floyd-Warshall on them (only strings of the same length can turn into each other); then best[i] = cheapest cost for the first i letters: either the letters match, or a piece of some rule length ending at i is converted

**Complexity.** O(S³ + n · L · lengths) for `S` rule strings.

<!-- code: floyd_then_dp -->

## The general form

*Rewrite rules on pieces: shortest paths between the rule strings, then DP over where the pieces start.*

- 2977 Minimum Cost to Convert String II.
- 2976 Minimum Cost to Convert String I.

## Edge cases

- `source` already equals `target` (0).
- No way (−1).

## Related problems

- 2976.
