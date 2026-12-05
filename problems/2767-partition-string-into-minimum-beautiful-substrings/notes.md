## The task

Cut a binary string into the fewest pieces such that every piece has no leading zero and is a power of 5 in binary. Return
the count, or −1.

## Background

**DP over prefixes.** The best for the first `i` characters is 1 + the best for the first `j`, over every `j` where
`s[j..i−1]` is a good piece. The string has at most 15 characters, so all checks are cheap. A piece starting with `0` is never
good (that also rules out `"0"`).

## Approaches

### 1. best[i] = fewest pieces for the first i characters; a piece is good if it has no leading zero and its value is a power of 5; try every last piece

**Complexity.** O(n²).

<!-- code: prefix_dp -->

## The general form

*Fewest pieces of a given kind: DP over prefixes.*

- 2767 Partition String Into Minimum Beautiful Substrings.
- 2707 Extra Characters in a String.

## Edge cases

- `"0"` (−1).
- The whole string is one power.

## Related problems

- 2707.
