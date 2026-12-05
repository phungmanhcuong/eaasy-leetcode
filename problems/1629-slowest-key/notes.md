## The task

Keys are pressed one after another; key `i` is released at `releaseTimes[i]` and was pressed when the
previous key was released (the first key at time 0). Return the key with the longest press, choosing the
larger letter on a tie.

## Background

**Press time = this release minus the previous release.** Track the longest one; on a tie, keep the larger
letter.

## Approaches

### 1. Each key's press time is the difference with the previous release time; keep the longest, the larger letter on ties

**Complexity.** O(n).

<!-- code: longest_press -->

## The general form

*Find the best item with a tie-break: compare (main value, tie-break value) together.*

- 1629 Slowest Key.
- 1854 Maximum Population Year.

## Edge cases

- One key.
- Ties.

## Related problems

- 1854.
