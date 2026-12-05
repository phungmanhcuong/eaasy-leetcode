## The task

A string `x` *breaks* `y` (same length) if `x[i] ≥ y[i]` at every position. You may rearrange both strings.
Can some arrangement of one break some arrangement of the other?

## Background

**Sort both.** Pairing the smallest letter of one with the smallest of the other, the second smallest with
the second smallest, and so on, is the best possible matching: if sorted `s1` is not at least sorted `s2`
everywhere, no other arrangement can fix it. (Swapping any two pairs that are "crossed" never helps.)

So: sort both and check whether one is at least the other at every position.

**Faster:** with only 26 letters, counting sort makes it O(n).

**Related:** 870 (advantage shuffle), 455 (assign cookies).

## Approaches

### 1. Sort both strings; one can break the other iff it is at least as large at every position

**Complexity.** O(n log n).

<!-- code: sort_and_compare -->

## The general form

*Match two groups element by element: sort both and pair them in order.*

- 1433 Check If a String Can Break Another String.
- 870 Advantage Shuffle.
- 455 Assign Cookies.

## Edge cases

- Equal multisets (both break each other).
- One letter.

## Related problems

- 870, 455.
