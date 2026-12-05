## The task

Balloons in a row have colours. Remove some so that no two neighbours share a colour; removing balloon `i`
takes `neededTime[i]`. Return the least total time.

## Background

**Each run of one colour must shrink to a single balloon.** Runs of different colours do not affect each
other. In a run, keep the balloon that is most expensive to remove and remove all the others. That costs
`run total − run maximum`.

## Approaches

### 1. In each run of the same colour, keep the balloon that takes longest to remove and remove the others: add (run total - run maximum)

**Complexity.** O(n) time, O(1) space.

<!-- code: run_sum_minus_max -->

## The general form

*Make neighbours different by deleting: handle each run on its own; keep the best item of the run.*

- 1578 Minimum Time to Make Rope Colorful.
- 1047 Remove All Adjacent Duplicates In String.

## Edge cases

- No equal neighbours (0).
- One long run.

## Related problems

- 1047.
