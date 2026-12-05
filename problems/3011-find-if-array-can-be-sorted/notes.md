## The task

You may swap two neighbours if they have the same number of 1 bits. Can you sort the array?

## Background

**Runs stay where they are.** Neighbours with the same bit count form a run. Inside a run, swaps can produce any order. But a number
can never move past a neighbour with a different bit count, so runs never mix.

**So sort each run in your head** and check that the runs line up: each run's smallest number must not be below the previous run's
largest.

## Approaches

### 1. Only neighbours with the same number of 1 bits can swap, so each run of such neighbours can be sorted on its own but never mixes with others; the array can be sorted when every run's smallest number is above the previous run's largest

**Complexity.** O(n).

<!-- code: group_bounds -->

## The general form

*Swaps allowed only inside groups: sort each group, then check the groups line up.*

- 3011 Find if Array Can Be Sorted.
- 2948 Make Lexicographically Smallest Array by Swapping Elements.

## Edge cases

- One run (always sortable).

## Related problems

- 2948.
