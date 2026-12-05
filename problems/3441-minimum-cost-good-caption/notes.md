## The task

A caption is *good* if every letter appears in runs of at least 3 in a row. One operation changes a letter to the next or the previous letter of
the alphabet. Return the good caption with the fewest operations; on a tie, the smallest in dictionary order. Return an empty string if it is
impossible (fewer than 3 letters).

## Background

**Cost of a letter.** Changing letter `s` into `c` takes `|s − c|` operations.

**DP from the end.** `best[i][c][l]` is the least cost for positions `i` onwards, when position `i` gets letter `c` and its run so far has length
`l` (1, 2, or "3 or more"). The next position either continues the run (same letter) or, only if the run is already 3+, starts a new letter. The
string must end on a run of 3+. Keeping the two cheapest "start a new letter" values makes each step O(1).

**Smallest string among the cheapest.** Since `best` holds the exact least cost of the rest, build the answer from the left: at each position pick
the smallest letter that still reaches the least total cost.

## Approaches

### 1. best[i][c][l] = least cost for positions i.. when position i gets letter c and its run so far has length l (1, 2, or 3+); a new letter may start only after a run of 3+; then build the answer from the left, always taking the smallest letter that keeps the least cost

**Complexity.** O(n · 26 · 3).

<!-- code: runs_dp -->

## The general form

*Cheapest and then smallest string: a DP over the rest of the string, then a greedy pass that follows the DP.*

- 3441 Minimum Cost Good Caption.
- 1531 String Compression II.

## Edge cases

- Fewer than 3 letters (empty string).
- Ties between letters (the smaller one wins).

## Related problems

- 1531.
