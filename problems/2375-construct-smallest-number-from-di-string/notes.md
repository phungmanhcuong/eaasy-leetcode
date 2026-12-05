## The task

`pattern` has `I` (increase) and `D` (decrease). Build the smallest number of `n + 1` different digits from 1 to 9 that
follows it.

## Background

**Start from the smallest order** `1, 2, 3, …`. Where the pattern says `D` several times in a row, those numbers must go
down, so reverse just that stretch (the run of `D`s plus the number after it). Reversing only what is needed keeps the
number as small as possible.

**A stack does the reversing.** Push each number; at an `I` (or the end), pop everything.

## Approaches

### 1. Start from 1, 2, ..., n + 1 (the smallest order); every run of D's needs its numbers in reverse, so reverse each stretch covering a run of D's and the number after it

**Complexity.** O(n).

<!-- code: reverse_runs -->

## The general form

See [problem 484](../0484-find-permutation/README.md): smallest permutation following an I/D pattern: reverse the D runs.

- 2375 Construct Smallest Number From DI String.
- 942 DI String Match.

## Edge cases

- Only `D`s.
- Only `I`s.

## Related problems

- 942.
