## The task

Pick as many substrings as possible that do not overlap, where each has at least 4 letters and starts and ends with the same letter.

## Background

**End each piece as early as possible.** Like scheduling meetings: the piece that ends first leaves the most room for the rest. Scan from the
left. For each letter, remember its first position since the last chosen piece (the first one gives the longest possible piece). The moment the
current letter appeared at least 3 places earlier, a piece fits: count it and forget everything before.

## Approaches

### 1. Scan left to right, remembering the first position of each letter since the last chosen piece; as soon as the current letter appeared at least 3 places earlier, close a piece here and start over (ending pieces as early as possible leaves the most room)

**Complexity.** O(n).

<!-- code: end_as_early_as_possible -->

## The general form

*Most non-overlapping pieces: greedily take the piece that ends first.*

- 3557 Find Maximum Number of Non Intersecting Substrings.
- 435 Non-overlapping Intervals.

## Edge cases

- A string shorter than 4 (0).

## Related problems

- 435.
