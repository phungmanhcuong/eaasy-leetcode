## The task

For each query `[first, second]`, find the shortest substring of the binary string `s` whose value `val` satisfies
`val XOR first = second` (the leftmost one on ties). Return its `[start, end]`, or `[−1, −1]`.

## Background

**The wanted value is fixed.** `val XOR first = second` means `val = first XOR second`, which is below 2³⁰.

**Precompute every short substring.** The shortest way to write a value has no leading zeros (except `"0"` itself), so it
starts at a `1` and is at most 30 characters long. For each start, walk up to 30 characters and record each value the
first time it appears. Going through starts from left to right, the first time a value appears is the leftmost, and each
value has exactly one length without leading zeros. Then each query is a single lookup.

## Approaches

### 1. The wanted value is first XOR second, at most 30 bits long; record, for every start, the value of each substring up to 30 characters long (no leading zeros except '0' itself), keeping the leftmost; each query is a lookup

**Complexity.** O(30 · n + q).

<!-- code: map_values -->

## The general form

*Many queries for short patterns: precompute every short substring's value once.*

- 2564 Substring XOR Queries.
- 1461 Check If a String Contains All Binary Codes of Size K.

## Edge cases

- The value 0 (the substring "0").
- A value that does not appear.

## Related problems

- 1461.
