## The task

A binary string starts with `1`. Does it have at most one block of consecutive 1s?

## Background

**A second block needs a 1 right after a 0.** Since the string starts with 1, the first block starts at the
front. Another block can only start after a 0, so look for `"01"`.

## Approaches

### 1. The string starts with '1'; there is a second block of ones exactly when '01' appears somewhere

**Complexity.** O(n).

<!-- code: no_zero_then_one -->

## The general form

*Questions about blocks: look at where blocks start.*

- 1784 Check if Binary String Has at Most One Segment of Ones.
- 1446 Consecutive Characters.

## Edge cases

- All ones.

## Related problems

- 1446.
