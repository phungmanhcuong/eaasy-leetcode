## The task

One operation replaces two neighbours with their AND. Using at most `k` operations, make the OR of the final array as small as possible.

## Background

**The final array is groups.** Each final number is the AND of a group of neighbours. A group of size `s` costs `s − 1` operations.

**Decide bits from the top.** A higher bit matters more than all lower bits together. So go from bit 29 down and ask: can this bit be 0
in every group, while keeping the bits we already made 0?

**Checking one goal.** Let `mask` be the bits we want to be 0. Walk the array, growing a group until its AND (on the mask) is 0, then
start a new group. Each number added to an unfinished group costs one merge. (Numbers left at the end are merged into the last group.)
If the merges fit in `k`, the bit can be 0; otherwise it stays 1 and we drop it from the goal.

## Approaches

### 1. Decide the answer's bits from the highest; try to make bit b 0 (together with the bits already forced to 0): count the merges needed when every group must AND to 0 on those bits; if that needs more than k merges, bit b has to stay 1

**Complexity.** O(30 n).

<!-- code: bit_greedy -->

## The general form

*Minimise an OR (or maximise an AND): decide bits from the top, testing each with a greedy check.*

- 3022 Minimize OR of Remaining Elements Using Operations.
- 2401 Longest Nice Subarray.

## Edge cases

- `k = 0` (no merges: the OR of everything).

## Related problems

- 2401.
