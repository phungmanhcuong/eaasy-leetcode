## The task

Insert letters (`a`, `b` or `c`) anywhere to turn `word` into `"abc"` repeated some number of times. Return the fewest
letters to insert.

## Background

**Count the blocks.** Inside one `"abc"` the letters strictly increase. So a new block must start every time a letter is
not bigger than the one before it. Each block ends up with 3 letters; the missing ones must be inserted:
`3 · blocks − length`.

## Approaches

### 1. The finished string is some number of 'abc' blocks; a new block must start whenever a letter is not bigger than the one before; blocks * 3 minus the current length is what must be added

**Complexity.** O(n).

<!-- code: count_abc_groups -->

## The general form

*Fill a string into repeats of a pattern: count where a new copy must begin.*

- 2645 Minimum Additions to Make Valid String.
- 1541 Minimum Insertions to Balance a Parentheses String.

## Edge cases

- Already valid (0).

## Related problems

- 1541.
