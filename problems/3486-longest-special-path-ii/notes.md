## The task

Same as [problem 3425](../3425-longest-special-path/README.md), but now the downward path may contain **one** value twice; every other value at
most once. Return the longest length and the fewest nodes among the longest paths.

## Background

**The same sliding window on the root path,** with one extra number: where the earlier copy of the allowed repeat sits (`rep`).

When the new node's value already sits in the window at position `p`:

- no repeat yet: allow it, `rep = p`;
- a repeat already exists: now there would be two. Move the window start just past the earlier of `p` and `rep`. The later one stays as the single
  repeat.

**Fewest nodes.** As in 3425, edges may have length 0, so binary search the distances to find the latest start with the same length.

## Approaches

### 1. DFS with a sliding window on the root path, as in Longest Special Path, but the window may hold one value twice: remember where that repeat starts; a second repeat moves the window start past the earlier of the two; a binary search on the distances gives the fewest nodes

**Complexity.** O(n log n).

<!-- code: window_with_one_repeat -->

## The general form

*Sliding window that allows one exception: remember where the exception is, and cut when a second one appears.*

- 3486 Longest Special Path II.
- 3425 Longest Special Path.

## Edge cases

- A value three times in a row.

## Related problems

- 3425.
