## The task

A *lucky* integer appears in the array exactly as many times as its value. Return the largest lucky integer,
or −1.

## Background

**Count, then compare.** Count each value; keep those whose count equals the value; return the largest.

## Approaches

### 1. Count each value; a lucky number appears exactly as many times as its value; return the largest

**Complexity.** O(n) time and space.

<!-- code: count_and_match -->

## The general form

*Questions about how often each value occurs: count first.*

- 1394 Find Lucky Integer in an Array.
- 1207 Unique Number of Occurrences.

## Edge cases

- No lucky number (−1).
- Several lucky numbers (the largest).

## Related problems

- 1207.
