## The task

You may remove letters of `source` at the indexes in `targetIndices`, as long as `pattern` stays a subsequence. Return the most removals.

## Background

**Think about which letters keep the pattern.** Some letters of `source` are used to match `pattern`; all other target indexes can be removed.

**DP.** `best[j]` = most removals so far while the first `j` letters of `pattern` are matched. Each source letter is either:

- used for the next pattern letter (if it matches), or
- not used: it can be removed if it is a target index (+1).

## Approaches

### 1. best[j] = most removable indexes used while matching the first j letters of pattern; for each source letter, either it is used for the pattern (when it matches) or it is free to remove (score 1 if it is a target index)

**Complexity.** O(n · m).

<!-- code: keep_pattern_dp -->

## The general form

*"Keep a subsequence while removing the most": DP over (position, how much of the subsequence is matched).*

- 3316 Find Maximum Removals From Source String.
- 1898 Maximum Number of Removable Characters.

## Edge cases

- Every letter is needed (0).

## Related problems

- 1898.
