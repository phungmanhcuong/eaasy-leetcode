## The task

Return the largest `k` such that `word` repeated `k` times appears in `sequence` as a substring.

## Background

**Try `k = 1, 2, 3, …`** and stop at the first that does not appear. The strings are at most 100 letters, so
this is fast.

**Careful: do not just count non-overlapping copies.** The best run of repeats can start anywhere, even in
the middle of an earlier partial match (the last test). Searching for the whole repeated string handles that.

## Approaches

### 1. Keep adding one more copy of word while the repeated string still appears in sequence

**Complexity.** O(n² / |word|).

<!-- code: grow_k -->

## The general form

*Largest k for which a pattern still appears: grow k until it fails.*

- 1668 Maximum Repeating Substring.
- 686 Repeated String Match.

## Edge cases

- The word does not appear (0).
- Overlapping candidate runs.

## Related problems

- 686.
