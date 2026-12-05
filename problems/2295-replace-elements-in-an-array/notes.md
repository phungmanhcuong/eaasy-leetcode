## The task

The numbers are distinct. Each operation `[old, new]` replaces the number `old` with `new` (which is not in the array).
Return the final array.

## Background

**Searching for `old` every time is too slow** (up to 10⁵ numbers and operations). Keep a map from value to index; each
operation is then O(1).

## Approaches

### 1. Keep a map from each value to its index; each operation looks up the old value's index, writes the new value there, and moves the map entry

**Complexity.** O(n + m).

<!-- code: index_map -->

## The general form

*Find-by-value many times: a value-to-index map.*

- 2295 Replace Elements in an Array.
- 1. Two Sum.

## Edge cases

- A value replaced, then replaced again.

## Related problems

- 1.
