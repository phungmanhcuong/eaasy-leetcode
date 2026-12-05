## The task

Every second, remove the first `k` letters of `word` and add any `k` letters at the end. Return the fewest seconds (at least 1) until
the word is back to how it started.

## Background

**The end is free, the start is not.** After `t` seconds, the letters `word[t·k:]` from the original are now at the front. The word can
match again exactly when those letters are the start of the original word. Once `t·k ≥ n`, every original letter is gone and we can
rebuild the word freely.

So try `t = 1, 2, …` and stop at the first one that works. For long words, see
[problem 3031](../3031-minimum-time-to-revert-word-to-initial-state-ii/README.md).

## Approaches

### 1. After t seconds the first t*k letters are gone and the end can be anything; so the word can be back once word[t*k:] is a prefix of word, or once everything has been removed; try t = 1, 2, ...

**Complexity.** O(n² / k).

<!-- code: check_suffixes -->

## The general form

*"Is this suffix also a prefix?": check directly (small), or use the Z-function (large).*

- 3029 Minimum Time to Revert Word to Initial State I.
- 3031 Minimum Time to Revert Word to Initial State II.

## Edge cases

- `k` at least the length (1 second).

## Related problems

- 3031.
