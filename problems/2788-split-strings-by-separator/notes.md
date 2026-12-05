## The task

Split every word at a separator character, and return all non-empty pieces in order.

## Background

**Split and drop empty pieces.** Separators at the start, at the end, or next to each other create empty pieces; skip them.
The Java version splits by hand, so special characters like `.` or `|` need no escaping.

## Approaches

### 1. Split each word at the separator character and keep the non-empty pieces, in order

**Complexity.** O(total length).

<!-- code: split_each -->

## The general form

*Split strings: watch out for empty pieces.*

- 2788 Split Strings by Separator.
- 1592 Rearrange Spaces Between Words.

## Edge cases

- Only separators (empty result).

## Related problems

- 1592.
