## The task

Each letter is worth its place in the alphabet (`a` = 1, …, `z` = 26). Can `s` be cut into two non-empty parts with equal total worth?

## Background

**Running sum.** Walk from the left adding worths; a cut works when the left part holds exactly half the total.

## Approaches

### 1. Compute the total score; walk through the string adding letter scores, and check whether the left part ever holds exactly half

**Complexity.** O(n).

<!-- code: running_score -->

## The general form

*Equal-sum cuts: a running sum compared with half the total.*

- 3707 Equal Score Substrings.
- 1013 Partition Array Into Three Parts With Equal Sum.

## Edge cases

- One letter (no cut possible).

## Related problems

- 3546.
