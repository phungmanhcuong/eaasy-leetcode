## The task

Cut the string from the left: grow the current piece one letter at a time until it is a piece that has not appeared before, then record it and start
a new piece. A last piece that never becomes new is not recorded. Return the recorded pieces in order.

## Background

**Follow the rule with a set** of the pieces seen so far. Every recorded piece is different, so the pieces stay short (their lengths grow like
`√n`), which keeps the string work small.

## Approaches

### 1. Grow the current piece one letter at a time; as soon as it is a piece not seen before, record it and start a new piece; a last piece that is not new is dropped

**Complexity.** O(n · √n).

<!-- code: grow_until_new -->

## The general form

*Greedy cutting with "not seen before": a set of seen pieces.*

- 3597 Partition String.
- 2405 Optimal Partition of String.

## Edge cases

- A leftover piece at the end that was already seen.

## Related problems

- 2405.
