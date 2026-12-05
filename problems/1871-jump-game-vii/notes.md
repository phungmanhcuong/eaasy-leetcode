## The task

Start at index 0 of a binary string. From `i` you can jump to any `j` with `minJump ≤ j − i ≤ maxJump` and
`s[j] == '0'`. Can you reach the last index?

## Background

**Index `i` is reachable if some reachable index lies in the window `[i − maxJump, i − minJump]`** (and `s[i]` is
`'0'`). Instead of checking the whole window each time, keep a **count** of reachable indexes inside it: as `i`
moves right, one index enters the window and one leaves.

## Approaches

### 1. Index i (a '0') is reachable if some reachable index lies in [i - maxJump, i - minJump]; keep a running count of reachable indexes inside that window

**Complexity.** O(n) time and space.

<!-- code: window_count -->

## The general form

*Reachability where each step jumps a range: a sliding-window count (or a prefix sum) of reachable spots.*

- 1871 Jump Game VII.
- 1696 Jump Game VI.
- 55 Jump Game.

## Edge cases

- The last character is `'1'` (false).

## Related problems

- 1696, 55.
