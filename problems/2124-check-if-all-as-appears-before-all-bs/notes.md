## The task

A string has only `a` and `b`. Does every `a` come before every `b`?

## Background

**Look for `ba`.** If some `b` comes before some `a`, then somewhere a `b` is directly followed by an `a`. So the order
is right exactly when `ba` never appears.

## Approaches

### 1. All a's come before all b's exactly when 'ba' never appears

**Complexity.** O(n).

<!-- code: no_ba -->

## The general form

*"Sorted" for two kinds of items: no neighbouring pair in the wrong order.*

- 2124 Check if All A's Appears Before All B's.
- 1784 Check if Binary String Has at Most One Segment of Ones.

## Edge cases

- Only one letter.

## Related problems

- 1784.
