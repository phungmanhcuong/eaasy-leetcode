## The task

Index `i` is *beautiful* if `a` starts at `i` and `b` starts at some `j` with `|i − j| ≤ k`. Return all beautiful indexes in order.

## Background

**Two lists, two pointers.** Find every start of `a` and every start of `b` (both come out sorted). For each start of `a`, move the
pointer in `b`'s list past the starts that are too far left; then check if the next one is close enough. The strings here are short,
so a simple search works. For long strings, see
[problem 3008](../3008-find-beautiful-indices-in-the-given-array-ii/README.md).

## Approaches

### 1. List where a starts and where b starts; walk both sorted lists together and keep each start of a that has a start of b within k

**Complexity.** O(n · (|a| + |b|)).

<!-- code: positions_pointers -->

## The general form

*"Is there a partner within distance k?": two sorted lists and a moving pointer.*

- 3006 Find Beautiful Indices in the Given Array I.
- 3008 Find Beautiful Indices in the Given Array II.

## Edge cases

- `a` equals `b` (an index can pair with itself).

## Related problems

- 3008.
