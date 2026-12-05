## The task

Delete as few numbers as possible so that no two neighbours are equal (their XOR is not 0).

## Background

**XOR is 0 only for equal numbers.** So we need no two equal neighbours. Inside a run of equal numbers, at most one can stay. Keeping one from each run
works, since neighbouring runs hold different numbers. So the answer is `n − (number of runs)`.

## Approaches

### 1. A non-zero XOR just means two different numbers; the longest result keeps one number from each run of equal neighbours, so the answer is n minus the number of runs

**Complexity.** O(n).

<!-- code: one_per_run -->

## The general form

*"No equal neighbours" after deletions: keep one item per run.*

- 4083 Minimum Deletions to Make Array Sharp.
- 1910 Remove All Occurrences of a Substring.

## Edge cases

- Already sharp (0).

## Related problems

- 2216.
