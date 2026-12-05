## The task

Is `s` equal to the first `k` words joined together, for some `k`?

## Background

**Join words until the text is at least as long as `s`**, then compare. It must match exactly (ending in the
middle of a word does not count).

## Approaches

### 1. Join the words one by one; as soon as the joined text is as long as s, compare

**Complexity.** O(len(s)).

<!-- code: join_until_long_enough -->

## The general form

*Compare with a growing concatenation: stop as soon as the length is reached.*

- 1961 Check If String Is a Prefix of Array.
- 1662 Check If Two String Arrays are Equivalent.

## Edge cases

- The words overshoot `s`.

## Related problems

- 1662.
